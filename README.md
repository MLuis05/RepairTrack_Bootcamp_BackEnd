# RepairTrack API (Backend)

## Overview

Backend to manage vehicles, repair orders, and repair logs. It includes REST endpoints, a data model with JPA/Hibernate, an aggregated read view (@Subselect), error handling, CORS, and OpenAPI/Swagger documentation.

- Language/runtime: Java 21
- Framework: Spring Boot 3.x (Web, Validation, Data JPA)
- Local DB: In-memory H2 (profile `h2`); MySQL supported
- Documentation: Springdoc OpenAPI + Swagger UI
- Build: Maven Wrapper (mvnw)

Local links (defaults):
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- H2 Console: http://localhost:8080/h2-console (JDBC: `jdbc:h2:mem:vehiclerepair`, user: `SA`, empty password)

---

## Architecture and components

- Layered REST API: Controller → Service → Repository → Entity (JPA)
- Core domain model:
  - Vehicle with PK `vin`
  - Order linked to Vehicle, with a unique short `orderCode`
  - RepairLog linked to Order (1:N), with `stepId` enum and `accepted` boolean
  - User (employee), optionally linked to RepairLog as `performedBy`
  - RepairOrderView (@Subselect, read-only): enriched projection Order + Vehicle + first/last log summaries
- Validations: Bean Validation (Jakarta)
- Error handling: global `@ControllerAdvice` returning JSON (400/404/500)
- CORS: enabled for `http://localhost:5173` on controllers

---

## Run locally (Windows PowerShell)

Prerequisites: JDK 21 installed.

- Start in dev mode (H2 profile):

```powershell
# Run with Spring Boot
.\mvnw.cmd -DskipTests spring-boot:run

# (Optional) Build the jar
.\mvnw.cmd -DskipTests clean package
```

Notes:
- The active `h2` profile spins up an in-memory DB and exposes H2 console.
- Default port is 8080.

---

## Data model

Entities (tables):

- Vehicle (`vehicle`)
  - vin (PK), brand, model, vehicle_year, license_plate, owner
- Order (`orders`)
  - id_order (PK), vin (FK → Vehicle), order_code (unique), step_name (latest accepted step)
- RepairLog (`repair_logs`)
  - id_log (PK), order_id (FK → Order), step_id (RepairStep enum), accepted (bool), details, performed_by (FK → User, optional), created_at (OffsetDateTime)
- User (`employee`)
  - id_user (PK), user_name (unique), name, pass (plain text), role (Role enum)
- RepairOrderView (read-only @Subselect projection)
  - id_order, order_code, step_name, vin, brand, model, vehicle_year, license_plate, owner, created_at (first log), creator_id (first log), last_accepted_details (latest accepted log)

Enums:
- RepairStep: RECEIVED, DIAGNOSTIC, QUOTATION, REPAIR, TEST, DELIVERY
- Role: ADMIN, CUSTOMER, MECHANIC

Business rules:
- Creating a Vehicle automatically creates an initial Order and an initial RepairLog:
  - stepId = RECEIVED, accepted = true, informative details
  - performedBy = `createdBy` (if provided in vehicle creation)
- `orderCode` is a generated short unique identifier.
- `Order.stepName` is synced to the latest accepted `RepairLog` step.

---

## DTOs and contracts

- VehicleCreateDto
  - vin, brand, model, year, licensePlate, owner, createdBy (optional)
- VehicleDto
  - vin, brand, model, year, licensePlate, ownerName
- RepairLogDto
  - idLog, idOrder, stepId (RepairStep), accepted (bool), details, performedBy (Long), createdAt (ISO-8601)
- RepairOrderViewDto
  - idOrder, orderCode, stepName, vin, brand, model, vehicleYear, licensePlate, owner, createdAt, creatorId, lastAcceptedDetails
- UserDto
  - idUser, userName, name, role (no password)
- LoginRequestDto
  - userName (aliases: `usuario`/`username`), password

---

## REST endpoints

Base path: `/api/v1`

| Method | Path | Description |
|---|---|---|
| POST | `/vehicles` | Create a vehicle; also creates an initial Order and RepairLog |
| POST | `/repair-logs` | Create a RepairLog for an Order |
| GET | `/repair-logs/order/{idOrder}` | List RepairLogs by idOrder (ascending by date) |
| GET | `/repair-logs/order/{orderCode}/logs` | List RepairLogs by orderCode (ascending by date) |
| GET | `/repair-orders/{id}` | Get order read view by id |
| GET | `/repair-orders/code/{orderCode}` | Get read view by orderCode |
| GET | `/repair-orders/vin/{vin}` | List read views by VIN |
| GET | `/repair-orders` | List all read views |
| GET | `/users/{id}` | Get user by id |
| GET | `/users/all` | List users |
| POST | `/users` | Create user |
| POST | `/users/login` | Basic login (validates userName/password) |

Swagger/OpenAPI:
- UI: `/swagger-ui/index.html`
- Spec: `/v3/api-docs`

H2 Console: `/h2-console`

---

## Usage examples

1) Create vehicle (and initial Order/RepairLog)

Request (POST `/api/v1/vehicles`):
```json
{
  "vin": "1HGBH41JXMN109186",
  "brand": "Toyota",
  "model": "Corolla",
  "year": 2020,
  "licensePlate": "ABC-123",
  "owner": "John Smith",
  "createdBy": 1
}
```
Response 201 (VehicleDto):
```json
{
  "vin": "1HGBH41JXMN109186",
  "brand": "Toyota",
  "model": "Corolla",
  "year": 2020,
  "licensePlate": "ABC-123",
  "ownerName": "John Smith"
}
```

2) Create RepairLog

Request (POST `/api/v1/repair-logs`):
```json
{
  "idOrder": 5,
  "stepId": "DIAGNOSTIC",
  "accepted": true,
  "details": "Engine diagnosis completed",
  "performedBy": 2
}
```
Response 201 (RepairLogDto):
```json
{
  "idLog": 12,
  "idOrder": 5,
  "stepId": "DIAGNOSTIC",
  "accepted": true,
  "details": "Engine diagnosis completed",
  "performedBy": 2,
  "createdAt": "2025-08-18T21:15:30.123Z"
}
```

3) Login

Request (POST `/api/v1/users/login`):
```json
{
  "userName": "admin",
  "password": "admin"
}
```
Response 200 (UserDto):
```json
{
  "idUser": 1,
  "userName": "admin",
  "name": "Administrator",
  "role": "ADMIN"
}
```
Response 401 if credentials are invalid.

---

## Errors and validation

- 400 (validation):
```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "fields": {
    "vin": "must not be blank",
    "year": "must be greater than or equal to 1900"
  }
}
```
- 404 (not found):
```json
{
  "status": 404,
  "error": "Not Found",
  "message": "Order 999 not found"
}
```
- 500 (generic):
```json
{
  "status": 500,
  "error": "Internal Server Error",
  "message": "<details>"
}
```

---

## CORS

- Controllers annotated with `@CrossOrigin(origins = {"http://localhost:5173"})`.
- Adjust allowed origins according to your frontend (React/Vite/Angular) in dev.

---

## Security and authentication

- Basic login endpoint: `POST /api/v1/users/login`
- Plain-text password comparison (demo only). For production:
  - Store password hashes (BCrypt/Argon2)
  - Issue JWT or another session/identity mechanism
  - Protect endpoints with roles (Spring Security)

---

## Swagger/OpenAPI

- Dependency: `org.springdoc:springdoc-openapi-starter-webmvc-ui`
- UI: `/swagger-ui/index.html`
- If `/v3/api-docs` returns 500, check version compatibility:
  - Spring Boot 3.4.x works with springdoc 2.6.x
  - For Boot 3.5.x, use the springdoc version recommended in their compatibility table

---

## Postman collection

- Import `postman/RepairTrack.postman_collection.json`

---

## Design notes and decisions

- Prevent JSON recursion in bidirectional relationships with Jackson (@JsonManagedReference/@JsonBackReference)
- Avoid reserved names: table `orders` (not `order`); column `vehicle_year` (not `year`)
- Timestamps as `OffsetDateTime` (ISO-8601) to preserve timezones
- Read Model `RepairOrderView` with `@Subselect` and `@Immutable` for enriched queries without materializing a DB view

## Versioning and branches

- Current branch: `v1.0.0`
- Suggested strategy: `main` (stable), `develop` (integration), `feat/*` (features)

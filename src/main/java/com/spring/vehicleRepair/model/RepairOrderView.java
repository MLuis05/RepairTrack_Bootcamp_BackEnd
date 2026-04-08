package com.spring.vehicleRepair.model;

import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Subselect;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
@Immutable
@Subselect(
    "select o.id_order as id_order, o.order_code as order_code, o.step_name as step_name, " +
    "v.vin as vin, v.brand as brand, v.model as model, v.vehicle_year as vehicle_year, " +
    "v.license_plate as license_plate, v.owner as owner, " +
    "(select rl.created_at from repair_logs rl where rl.order_id = o.id_order order by rl.created_at asc limit 1) as created_at, " +
    "(select rl.performed_by from repair_logs rl where rl.order_id = o.id_order order by rl.created_at asc limit 1) as creator_id, " +
    "(select rl.details from repair_logs rl where rl.order_id = o.id_order and rl.accepted = true order by rl.created_at desc limit 1) as last_accepted_details " +
    "from orders o join vehicle v on v.vin = o.vin"
)
public class RepairOrderView {
    @Id
    private Long idOrder;

    private String orderCode;
    private String stepName;

    private String vin;
    private String brand;
    private String model;
    private Integer vehicleYear;
    private String licensePlate;
    private String owner;

    private java.time.OffsetDateTime createdAt;
    private Long creatorId;
    private String lastAcceptedDetails;

    public Long getIdOrder() { return idOrder; }
    public String getOrderCode() { return orderCode; }
    public String getStepName() { return stepName; }
    public String getVin() { return vin; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public Integer getVehicleYear() { return vehicleYear; }
    public String getLicensePlate() { return licensePlate; }
    public String getOwner() { return owner; }
    public java.time.OffsetDateTime getCreatedAt() { return createdAt; }
    public Long getCreatorId() { return creatorId; }
    public String getLastAcceptedDetails() { return lastAcceptedDetails; }
}

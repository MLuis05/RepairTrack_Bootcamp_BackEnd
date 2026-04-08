package com.spring.vehicleRepair.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.vehicleRepair.dto.VehicleCreateDto;
import com.spring.vehicleRepair.dto.VehicleDto;
import com.spring.vehicleRepair.service.VehicleService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/vehicles")
@CrossOrigin(origins = {"http://localhost:5173"})
public class VehicleController {
    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @PostMapping
    public ResponseEntity<VehicleDto> create(@Valid @RequestBody VehicleCreateDto dto) {
        VehicleDto saved = vehicleService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}

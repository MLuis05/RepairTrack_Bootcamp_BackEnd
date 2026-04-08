package com.spring.vehicleRepair.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.vehicleRepair.dto.RepairOrderViewDto;
import com.spring.vehicleRepair.service.RepairOrderViewService;


@RestController
@RequestMapping("/api/v1/repair-orders")
@CrossOrigin(origins = {"http://localhost:5173"})
public class RepairOrderViewController {
    private final RepairOrderViewService service;

    public RepairOrderViewController(RepairOrderViewService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<RepairOrderViewDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/code/{orderCode}")
    public ResponseEntity<RepairOrderViewDto> getByOrderCode(@PathVariable String orderCode) {
        return ResponseEntity.ok(service.getByOrderCode(orderCode));
    }

    @GetMapping("/vin/{vin}")
    public ResponseEntity<List<RepairOrderViewDto>> getByVin(@PathVariable String vin) {
        return ResponseEntity.ok(service.getByVin(vin));
    }

    @GetMapping
    public ResponseEntity<List<RepairOrderViewDto>> getAllRepairOrders() {
        return ResponseEntity.ok(service.getAll());
    }
    
}

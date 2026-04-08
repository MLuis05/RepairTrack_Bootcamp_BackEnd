package com.spring.vehicleRepair.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.vehicleRepair.dto.RepairLogDto;
import com.spring.vehicleRepair.service.RepairLogService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/repair-logs")
@CrossOrigin(origins = {"http://localhost:5173"})
public class RepairLogController {
    private final RepairLogService repairLogService;

    public RepairLogController(RepairLogService repairLogService) {
        this.repairLogService = repairLogService;
    }

    @PostMapping
    public ResponseEntity<RepairLogDto> create(@Valid @RequestBody RepairLogDto dto) {
        RepairLogDto saved = repairLogService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/order/{idOrder}")
    public ResponseEntity<java.util.List<RepairLogDto>> getByOrder(@PathVariable Long idOrder) {
        return ResponseEntity.ok(repairLogService.getByOrderId(idOrder));
    }

    @GetMapping("/order/{orderCode}/logs")
    public ResponseEntity<java.util.List<RepairLogDto>> getByOrderCode(@PathVariable String orderCode) {
        return ResponseEntity.ok(repairLogService.getByOrderCode(orderCode));
    }
}

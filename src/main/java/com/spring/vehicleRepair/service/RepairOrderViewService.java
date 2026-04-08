package com.spring.vehicleRepair.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.spring.vehicleRepair.dto.RepairOrderViewDto;
import com.spring.vehicleRepair.model.RepairOrderView;
import com.spring.vehicleRepair.repository.RepairOrderViewRepository;

@Service
public class RepairOrderViewService {
    private final RepairOrderViewRepository repo;

    public RepairOrderViewService(RepairOrderViewRepository repo) {
        this.repo = repo;
    }

    private RepairOrderViewDto toDto(RepairOrderView v) {
        return new RepairOrderViewDto(
            v.getIdOrder(), v.getOrderCode(), v.getStepName(),
            v.getVin(), v.getBrand(), v.getModel(), v.getVehicleYear(), v.getLicensePlate(), v.getOwner(),
            v.getCreatedAt() != null ? v.getCreatedAt().toString() : null,
            v.getCreatorId(),
            v.getLastAcceptedDetails()
        );
    }

    public RepairOrderViewDto getById(Long id) {
        RepairOrderView v = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Repair order not found: " + id));
        return toDto(v);
    }

    public RepairOrderViewDto getByOrderCode(String orderCode) {
        RepairOrderView v = repo.findByOrderCode(orderCode);
        if (v == null) {
            throw new IllegalArgumentException("Repair order not found with code: " + orderCode);
        }
        return toDto(v);
    }

    public List<RepairOrderViewDto> getByVin(String vin) {
        return repo.findByVin(vin).stream().map(this::toDto).toList();
    }

    public List<RepairOrderViewDto> getAll() {
        return repo.findAll().stream().map(this::toDto).toList();
    }
}

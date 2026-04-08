package com.spring.vehicleRepair.service;

import org.springframework.stereotype.Service;

import com.spring.vehicleRepair.dto.OrderDto;
import com.spring.vehicleRepair.dto.VehicleCreateDto;
import com.spring.vehicleRepair.dto.VehicleDto;
import com.spring.vehicleRepair.model.Vehicle;
import com.spring.vehicleRepair.repository.VehicleRepository;

import jakarta.transaction.Transactional;

@Service
public class VehicleService {
    private final VehicleRepository vehicleRepository;
    private final OrderService orderService;

    public VehicleService(VehicleRepository vehicleRepository, OrderService orderService) {
        this.vehicleRepository = vehicleRepository;
        this.orderService = orderService;
    }

    @Transactional
    public VehicleDto create(VehicleCreateDto dto) {
        // Persist vehicle
        Vehicle v = new Vehicle(dto.getVin(), dto.getBrand(), dto.getModel(), dto.getYear(), dto.getLicensePlate(), dto.getOwner());
        Vehicle saved = vehicleRepository.save(v);

        // Create initial order for this vehicle
        OrderDto orderDto = new OrderDto(null, saved.getVin(), "RECEIVED", null, dto.getCreatedBy());
        orderService.createOrder(orderDto, saved);

        // Return the created vehicle DTO
        return new VehicleDto(saved.getVin(), saved.getBrand(), saved.getModel(), saved.getYear(), saved.getLicensePlate(), saved.getOwner());
    }
}

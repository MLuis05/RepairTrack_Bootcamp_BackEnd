package com.spring.vehicleRepair.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.vehicleRepair.service.OrderService;

@RestController
@RequestMapping("/api/v1/repair-orders")
public class RepairOrderController {
    private final OrderService repairOrderService;

    public RepairOrderController(OrderService repairOrderService) {
        this.repairOrderService = repairOrderService;
    }

}

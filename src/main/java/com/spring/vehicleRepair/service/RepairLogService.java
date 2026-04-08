package com.spring.vehicleRepair.service;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;
import java.util.List;

import com.spring.vehicleRepair.dto.RepairLogDto;
import com.spring.vehicleRepair.model.Order;
import com.spring.vehicleRepair.model.RepairLog;
import com.spring.vehicleRepair.repository.OrderRepository;
import com.spring.vehicleRepair.repository.UserRepository;
import com.spring.vehicleRepair.repository.RepairLogRepository;

import jakarta.transaction.Transactional;

@Service
public class RepairLogService {
    private final RepairLogRepository repairLogRepository;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public RepairLogService(RepairLogRepository repairLogRepository, OrderRepository orderRepository, UserRepository userRepository) {
        this.repairLogRepository = repairLogRepository;
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    private RepairLogDto toDto(RepairLog entity) {
        return new RepairLogDto(
            entity.getIdLog(),
            entity.getOrderId() != null ? entity.getOrderId().getIdOrder() : null,
            entity.getStepId(),
            entity.isAccepted(),
            entity.getDetails(),
            entity.getPerformedBy() != null ? entity.getPerformedBy().getIdUser() : null,
            entity.getCreatedAt() != null ? entity.getCreatedAt().format(DateTimeFormatter.ISO_OFFSET_DATE_TIME) : null
        );
    }

    @Transactional
    public RepairLogDto create(RepairLogDto dto) {
        Order order = orderRepository.findById(dto.getIdOrder())
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + dto.getIdOrder()));

        RepairLog entity = new RepairLog();
        entity.setOrderId(order);
        entity.setStepId(dto.getStepId());
        entity.setAccepted(dto.isAccepted());
        entity.setDetails(dto.getDetails());
        if (dto.getPerformedBy() != null) {
            var user = userRepository.findById(dto.getPerformedBy())
                    .orElseThrow(() -> new IllegalArgumentException("User not found: " + dto.getPerformedBy()));
            entity.setPerformedBy(user);
        } else {
            entity.setPerformedBy(null);
        }
        entity.setCreatedAt(OffsetDateTime.now());

        RepairLog saved = repairLogRepository.save(entity);
       // sync Order.stepName with the latest accepted step
        updateOrderStepName(order);
        return toDto(saved);
    }

    @Transactional
    public List<RepairLogDto> getByOrderId(Long idOrder) {
        if (!orderRepository.existsById(idOrder)) {
            throw new IllegalArgumentException("Order not found: " + idOrder);
        }
        return repairLogRepository.findByOrderId_IdOrderOrderByCreatedAtAsc(idOrder)
                .stream()
                .map(this::toDto)
                .toList();
    }
    
    @Transactional
    public List<RepairLogDto> getByOrderCode(String orderCode) {
        if (!orderRepository.existsByOrderCode(orderCode)) {
            throw new IllegalArgumentException("Order not found with code: " + orderCode);
        }
        return repairLogRepository.findByOrderId_OrderCodeOrderByCreatedAtAsc(orderCode)
                .stream()
                .map(this::toDto)
                .toList();
    }

    private void updateOrderStepName(Order order) {
        var lastAccepted = repairLogRepository.findTop1ByOrderId_IdOrderAndAcceptedTrueOrderByCreatedAtDesc(order.getIdOrder());
        if (lastAccepted != null && !lastAccepted.isEmpty()) {
            var step = lastAccepted.get(0).getStepId();
            if (step != null) {
                order.setStepName(step.name());
                orderRepository.save(order);
            }
        }
    }

    
}

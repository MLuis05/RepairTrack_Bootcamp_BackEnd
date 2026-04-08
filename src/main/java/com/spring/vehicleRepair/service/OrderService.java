package com.spring.vehicleRepair.service;

import java.util.List;

import com.spring.vehicleRepair.dto.OrderDto;
import com.spring.vehicleRepair.dto.RepairLogDto;
import com.spring.vehicleRepair.enums.RepairStep;
import com.spring.vehicleRepair.model.Order;
import com.spring.vehicleRepair.model.Vehicle;
import com.spring.vehicleRepair.repository.OrderRepository;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final RepairLogService repairLogService;

    public OrderService(OrderRepository orderRepository, RepairLogService repairLogService) {
        this.orderRepository = orderRepository;
        this.repairLogService = repairLogService;
    }

    private OrderDto toDTO(Order order) {
        String vinVehicle=(order.getVehicle()!=null)?order.getVehicle().getVin():null;
        return new OrderDto(order.getIdOrder(), vinVehicle, order.getStepName(), order.getOrderCode(), null);
    }

    @Transactional
    public List<OrderDto> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
    return orders.stream().map(this::toDTO).toList();
    }
    @Transactional
    public OrderDto getOrdersByVin(String vin) {
        Order order = orderRepository.findByVin(vin);
        return toDTO(order);
    }
    @Transactional
    public OrderDto createOrder(OrderDto orderDto, Vehicle vehicle) {
        Order order = new Order(orderDto.getVin(), orderDto.getStepName());
        String code = generateUniqueOrderCode(orderDto.getVin());
        order.setOrderCode(code);
        order.setVehicle(vehicle);
        Order saved = orderRepository.save(order);

        // Create an initial RepairLog entry for the new Order
        RepairLogDto log = new RepairLogDto();
        log.setIdOrder(saved.getIdOrder());
        log.setStepId(RepairStep.RECEIVED); // default step for creation
        log.setAccepted(true);
        log.setDetails("Order created (" + saved.getOrderCode() + ") with step  '" + saved.getStepName() + "'");
        log.setPerformedBy(orderDto.getCreatedBy()); // puede ser null (acción de sistema)
        repairLogService.create(log);

        return toDTO(saved);
    }

    /**
     * Generates a unique order code based on the VIN and random characters.
     * @param vin. The vehicle identification number.
     * @return A unique order code string.
     */
    private String generateUniqueOrderCode(String vin) {
        // Prefijo + 6 caracteres aleatorios + últimos 4 del VIN (si hay VIN)
        String suffix = (vin != null && vin.length() >= 4) ? vin.substring(vin.length() - 4).toUpperCase() : "0000";
        String code;
        int attempts = 0;
        do {
            String rand = randomAlphaNum(6);
            code = "ORD-" + rand + "-" + suffix;
            attempts++;
            if (attempts > 10) {
                // fallback sin sufijo si hay demasiadas colisiones
                code = "ORD-" + rand;
            }
        } while (orderRepository.existsByOrderCode(code));
        return code;
    }

    /**
     * Generates a random alphanumeric string of given length.
     * @param len. Length of the random string.
     * @return A random alphanumeric string.
     */
    private String randomAlphaNum(int len) {
        String symbols = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
            int idx = ThreadLocalRandom.current().nextInt(symbols.length());
            sb.append(symbols.charAt(idx));
        }
        return sb.toString();
    }

    @Transactional
    public OrderDto updateOrder(Long id, OrderDto orderDto) {
        Order order = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStepName(orderDto.getStepName());
        Order updated = orderRepository.save(order);
        return toDTO(updated);
    }
    @Transactional
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }

}

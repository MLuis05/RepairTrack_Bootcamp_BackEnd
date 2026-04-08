package com.spring.vehicleRepair.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.spring.vehicleRepair.model.Order;


@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    public Order findByVin(String vin);
    boolean existsByOrderCode(String orderCode);
}

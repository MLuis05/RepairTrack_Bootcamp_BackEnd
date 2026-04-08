package com.spring.vehicleRepair.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.vehicleRepair.model.RepairOrderView;

@Repository
public interface RepairOrderViewRepository extends JpaRepository<RepairOrderView, Long> {
    List<RepairOrderView> findByVin(String vin);
    RepairOrderView findByOrderCode(String orderCode);
}

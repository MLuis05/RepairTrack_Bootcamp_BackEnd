package com.spring.vehicleRepair.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.spring.vehicleRepair.model.RepairLog;
import java.util.List;

@Repository
public interface RepairLogRepository extends JpaRepository<RepairLog, Long> {
	List<RepairLog> findByOrderId_IdOrderOrderByCreatedAtAsc(Long idOrder);
	List<RepairLog> findByOrderId_OrderCodeOrderByCreatedAtAsc(String orderCode);
	List<RepairLog> findTop1ByOrderId_IdOrderAndAcceptedTrueOrderByCreatedAtDesc(Long idOrder);
}

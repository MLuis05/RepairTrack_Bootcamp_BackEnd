package com.spring.vehicleRepair.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.spring.vehicleRepair.enums.RepairStep;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "repair_logs")
public class RepairLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLog;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", referencedColumnName = "idOrder", nullable = false)
    private Order orderId;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "step_id", nullable = false, length = 50)
    private RepairStep stepId;

    @Column(name = "accepted", nullable = false)
    private boolean accepted;

    private String details;
    
    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "performed_by", referencedColumnName = "idUser", nullable = true)
    private User performedBy;
    
    private java.time.OffsetDateTime createdAt;
}
package com.spring.vehicleRepair.dto;

import com.spring.vehicleRepair.enums.RepairStep;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RepairLogDto {
    private Long idLog;

    @NotNull
    private Long idOrder;   // FK hacia Order.idOrder

    @NotNull
    private RepairStep stepId;

    // true si el paso fue aceptado
    private boolean accepted;

    @NotBlank
    @Size(max = 1000)
    private String details;

    @NotNull
    private Long performedBy;

    private String createdAt; // ISO-8601
}

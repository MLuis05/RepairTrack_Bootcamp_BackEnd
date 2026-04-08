package com.spring.vehicleRepair.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RepairOrderViewDto {
    private Long idOrder;
    private String orderCode;
    private String stepName;
    private String vin;
    private String brand;
    private String model;
    private Integer vehicleYear;
    private String licensePlate;
    private String owner;
    private String createdAt;
    private Long creatorId;
    private String lastAcceptedDetails;
}

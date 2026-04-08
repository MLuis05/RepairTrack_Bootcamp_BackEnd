package com.spring.vehicleRepair.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class OrderDto {
    private Long idOrder;
    private String vin;
    private String stepName;
    private String orderCode;
    private Long createdBy;
}

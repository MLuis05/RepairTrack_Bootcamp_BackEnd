package com.spring.vehicleRepair.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class VehicleDto {
    private String vin;
    private String brand;
    private String model;
    private int year;
    private String licensePlate;
    private String ownerName;
}

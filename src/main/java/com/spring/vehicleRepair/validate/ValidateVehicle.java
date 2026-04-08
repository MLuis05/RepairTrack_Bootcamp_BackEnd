package com.spring.vehicleRepair.validate;

import com.spring.vehicleRepair.model.Vehicle;

public class ValidateVehicle {
    private Vehicle vehicle;

    public ValidateVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public String validateVin() {
        return vehicle.getVin();
    }

    public String validateLicensePlate() {
        return vehicle.getLicensePlate();
    }

    public String validateBrand() {
        return vehicle.getBrand();
    }

    public String validateModel() {
        return vehicle.getModel();
    }

    public int validateYear() {
        return vehicle.getYear();
    }

    public String validateOwner() {
        return vehicle.getOwner();
    }   
}

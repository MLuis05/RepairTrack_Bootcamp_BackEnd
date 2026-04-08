package com.spring.vehicleRepair.validate;
import com.spring.vehicleRepair.model.Order;
import com.spring.vehicleRepair.model.Vehicle;

public class ValidateOrder {

    private Order order;

    public ValidateOrder(Order order) {
        this.order = order;
    }

    public Order validate (){
        return order;
    }

    public Long validateId(){
        if (order == null) {
            return null;
        } else if (order.getIdOrder() == null) {
            return null;
        }
        return order.getIdOrder();
    }

    public String validateVIN(){
        if (order == null) {
            return null;
        } else if (order.getVin() == null) {
            return null;
        }
        return order.getVin();
    }

    public String validateStep(){
        if (order == null) {
            return null;
        } else if (order.getStepName() == null) {
            return null;
        }
        return order.getStepName();
    }

    public Vehicle validateVehicle(){
        if (order == null) {
            return null;
        } else if (order.getVehicle() == null) {
            return null;
        }
        return order.getVehicle();
    }

    public String validateOrderCode(){
        if (order == null) {
            return null;
        } else if (order.getOrderCode() == null) {
            return null;
        }
        return order.getOrderCode();
    }
}

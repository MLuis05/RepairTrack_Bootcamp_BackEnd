package com.spring.vehicleRepair.validate;

import com.spring.vehicleRepair.enums.Role;
import com.spring.vehicleRepair.model.Order;
import com.spring.vehicleRepair.model.User;
import com.spring.vehicleRepair.model.Vehicle;

public class ValidateUser {
    
    private User user;

    public ValidateUser(User user) {
        this.user = user;
    }

    public User validate (){
        return user;
    }

    public Long validateIdUser(){
        return user.getIdUser();
    }

    public String validateName(){
        return user.getName();
    }

    public String validatePassword(){
        return user.getPass();
    }

    public Role validateRole(){
        return user.getRole();
    }

    public String validateUserName(){
        return user.getUserName();
    }
}

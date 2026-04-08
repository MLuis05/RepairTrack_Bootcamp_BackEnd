package com.spring.vehicleRepair.dto;

import com.spring.vehicleRepair.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private Long idUser;
    private String name;
    private Role role;
    private String pass;
    private String userName;
}

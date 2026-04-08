package com.spring.vehicleRepair.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.spring.vehicleRepair.dto.UserDto;
import com.spring.vehicleRepair.model.User;
import com.spring.vehicleRepair.repository.UserRepository;
import jakarta.transaction.Transactional;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public UserDto convertToDto(User user) {
        if (user == null) {
            return null;
        }
        UserDto dto = new UserDto();
        dto.setIdUser(user.getIdUser());
        dto.setName(user.getName());
        dto.setPass(user.getPass());
        dto.setRole(user.getRole());
        dto.setUserName(user.getUserName());
        return dto;
    }
    @Transactional
    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return convertToDto(user);
    }
    @Transactional
    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    @Transactional
    public UserDto createUser(UserDto userDto) {
        User user = new User();
        user.setName(userDto.getName());
        user.setPass(userDto.getPass());
        user.setRole(userDto.getRole());
        user.setUserName(userDto.getUserName());
        userRepository.save(user);
        return convertToDto(user);
    }

    public UserDto login(String userName, String password) {
        var user = userRepository.findByUserName(userName);
        if (user != null && user.getPass().equals(password)) {
            return new UserDto(user.getIdUser(), user.getName(), user.getRole(), null, user.getUserName());
        }
        return null;
    }
}
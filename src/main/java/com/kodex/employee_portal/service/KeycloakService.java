package com.kodex.employee_portal.service;

import com.kodex.employee_portal.dto.UpdateUserDto;
import com.kodex.employee_portal.dto.UserRegistrationDto;
import jakarta.ws.rs.core.Response;

public interface KeycloakService {
    Response registerUser(UserRegistrationDto userDto);

    void deleteUser(String userId);

    void updateUser(String userId, UpdateUserDto userDto);

    void assignRole(String userId, String roleName);
}
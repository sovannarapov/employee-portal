package com.kodex.employee_portal.auth.service;

import com.kodex.employee_portal.auth.dto.RegisterUserRequest;
import jakarta.ws.rs.core.Response;

public interface RegisterService {
    Response registerUser(RegisterUserRequest request);

    void assignRole(String userId, String roleName);
}
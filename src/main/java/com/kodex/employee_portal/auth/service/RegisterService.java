package com.kodex.employee_portal.auth.service;

import com.kodex.employee_portal.auth.dto.RegisterUserRequest;
import com.kodex.employee_portal.auth.dto.RegisterUserResponse;

public interface RegisterService {
    RegisterUserResponse register(RegisterUserRequest request);
}
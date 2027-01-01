package com.kodex.employee_portal.auth.service.impl;

import com.kodex.employee_portal.auth.dto.RegisterUserRequest;
import com.kodex.employee_portal.auth.dto.RegisterUserResponse;
import com.kodex.employee_portal.auth.service.RegisterService;
import com.kodex.employee_portal.integration.keycloak.KeycloakUserClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterServiceImpl implements RegisterService {

    private final KeycloakUserClient keycloakUserClient;

    @Override
    public RegisterUserResponse register(RegisterUserRequest request) {
        RegisterUserResponse user = keycloakUserClient.createUser(request);

        keycloakUserClient.assignRole(user.id(), "employee");

        return user;
    }
}
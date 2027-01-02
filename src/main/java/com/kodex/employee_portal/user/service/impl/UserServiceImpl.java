package com.kodex.employee_portal.user.service.impl;

import com.kodex.employee_portal.integration.keycloak.KeycloakUserClient;
import com.kodex.employee_portal.user.dto.*;
import com.kodex.employee_portal.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final KeycloakUserClient keycloakUserClient;

    @Override
    public UserProfileResponse getProfile(String userId) {
        return keycloakUserClient.getProfile(userId);
    }

    @Override
    public void updateUser(
            String userId,
            UpdateUserRequest request) {

        keycloakUserClient.updateUser(userId, request);
    }

    @Override
    public List<GetUserResponse> getUsers(int first, int max) {
        return keycloakUserClient.getUsers(first, max);
    }

    @Override
    public void deleteUsers(DeleteUsersRequest request) {

        for (var userId : request.ids()) {
            keycloakUserClient.deleteUser(userId.toString());
        }
    }
}
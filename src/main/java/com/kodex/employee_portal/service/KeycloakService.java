package com.kodex.employee_portal.service;

import com.kodex.employee_portal.dto.DeleteUsersRequest;
import com.kodex.employee_portal.dto.GetUserResponse;
import com.kodex.employee_portal.dto.UpdateUserRequest;
import com.kodex.employee_portal.dto.RegisterUserRequest;
import jakarta.ws.rs.core.Response;

import java.util.List;

public interface KeycloakService {
    Response registerUser(RegisterUserRequest request);

    void deleteUser(DeleteUsersRequest request);

    void updateUser(String userId, UpdateUserRequest request);

    void assignRole(String userId, String roleName);

    List<GetUserResponse> getUsers();
}
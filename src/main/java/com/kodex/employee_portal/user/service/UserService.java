package com.kodex.employee_portal.user.service;

import com.kodex.employee_portal.user.dto.*;

import java.util.List;

public interface UserService {
    UserProfileResponse getProfile(String userId);

    void updateUser(String userId, UpdateUserRequest request);

    List<GetUserResponse> getUsers(int first, int max);

    void deleteUsers(DeleteUsersRequest request);
}
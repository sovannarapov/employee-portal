package com.kodex.employee_portal.user.dto;

public record UserProfileResponse(
        String id,
        String username,
        String email,
        String firstName,
        String lastName
) {}
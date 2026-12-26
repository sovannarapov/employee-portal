package com.kodex.employee_portal.user.dto;

public record UpdateUserRequest(
    String username,
    String email,
    String password,
    String firstName,
    String lastName
) {} 
package com.kodex.employee_portal.dto;

public record UpdateUserRequest(
    String username,
    String email,
    String password,
    String firstName,
    String lastName
) {} 
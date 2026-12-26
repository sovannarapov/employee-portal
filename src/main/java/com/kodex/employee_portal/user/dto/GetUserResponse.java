package com.kodex.employee_portal.user.dto;

public record GetUserResponse(
    String id,
    String username,
    String email,
    String firstName,
    String lastName
) {
}
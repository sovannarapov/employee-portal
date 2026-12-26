package com.kodex.employee_portal.dto;

public record GetUserResponse(
    String id,
    String username,
    String email,
    String firstName,
    String lastName
) {
}
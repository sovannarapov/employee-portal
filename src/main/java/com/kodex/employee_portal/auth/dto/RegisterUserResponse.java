package com.kodex.employee_portal.auth.dto;

public record RegisterUserResponse(String id, String username, String email, String firstName, String lastName) {
}
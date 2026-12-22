package com.kodex.employee_portal.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateUserDto(
    String username,
    String email,
    String password,
    String firstName,
    String lastName
) {} 
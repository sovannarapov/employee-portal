package com.kodex.employee_portal.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record UpdateUserRequest(
        @Size(max = 100)
        String username,

        @Email
        String email,

        @Size(max = 100)
        String firstName,

        @Size(max = 100)
        String lastName
) {} 
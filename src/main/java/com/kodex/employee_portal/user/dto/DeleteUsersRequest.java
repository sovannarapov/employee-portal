package com.kodex.employee_portal.user.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;
import java.util.UUID;

public record DeleteUsersRequest(
        @NotEmpty
        List<@NotNull UUID> ids
) {}
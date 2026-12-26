package com.kodex.employee_portal.user.dto;

import java.util.List;

public record DeleteUsersRequest(List<String> ids) {}
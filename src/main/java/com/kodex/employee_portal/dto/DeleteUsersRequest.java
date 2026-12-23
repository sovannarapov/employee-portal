package com.kodex.employee_portal.dto;

import java.util.List;

public record DeleteUsersRequest(List<String> ids) {}
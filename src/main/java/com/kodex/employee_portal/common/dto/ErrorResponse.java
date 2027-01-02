package com.kodex.employee_portal.common.dto;

public record ErrorResponse(int statusCode, String message) {
    public static ErrorResponse of(int statusCode, String message) {
        return new ErrorResponse(statusCode, message);
    }
}
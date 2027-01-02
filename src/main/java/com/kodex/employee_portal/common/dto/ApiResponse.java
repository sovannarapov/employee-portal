package com.kodex.employee_portal.common.dto;

public record ApiResponse<T>(
        int statusCode,
        String message,
        T data
) {
    public static <T> ApiResponse<T> of(int statusCode, String message, T data) {
        return new ApiResponse<>(statusCode, message, data);
    }

    public static ApiResponse<Void> of(int statusCode, String message) {
        return new ApiResponse<>(statusCode, message, null);
    }
}
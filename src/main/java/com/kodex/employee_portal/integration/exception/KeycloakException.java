package com.kodex.employee_portal.integration.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class KeycloakException extends RuntimeException {

    private final HttpStatus status;

    public KeycloakException(String message) {
        this(message, HttpStatus.BAD_GATEWAY, null);
    }

    public KeycloakException(String message, Throwable cause) {
        this(message, HttpStatus.BAD_GATEWAY, cause);
    }

    public KeycloakException(String message, HttpStatus status) {
        this(message, status, null);
    }

    public KeycloakException(
            String message,
            HttpStatus status,
            Throwable cause) {

        super(message, cause);
        this.status = status;
    }
}
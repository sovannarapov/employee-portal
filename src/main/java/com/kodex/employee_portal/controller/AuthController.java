package com.kodex.employee_portal.controller;

import jakarta.ws.rs.core.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kodex.employee_portal.dto.UserRegistrationDto;
import com.kodex.employee_portal.service.KeycloakService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/v1/auth")
public class AuthController {

    private final KeycloakService userService;

    public AuthController(KeycloakService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@Valid @RequestBody UserRegistrationDto userDto) {
        try(Response response = userService.registerUser(userDto)) {
            if (response.getStatus() == 201) {
                return ResponseEntity.ok("User registered successfully");
            } else {
                String errorMessage = response.readEntity(String.class);
                return ResponseEntity.badRequest().body("Failed to register user: " + errorMessage);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Failed to register user: " + e.getMessage());
        }
    }
}
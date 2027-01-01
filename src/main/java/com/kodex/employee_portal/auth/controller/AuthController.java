package com.kodex.employee_portal.auth.controller;

import com.kodex.employee_portal.auth.dto.RegisterUserResponse;
import com.kodex.employee_portal.auth.service.RegisterService;
import com.kodex.employee_portal.common.constant.ResponseMessages;
import com.kodex.employee_portal.common.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kodex.employee_portal.auth.dto.RegisterUserRequest;
import jakarta.validation.Valid;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/auth")
public class AuthController {

    private final RegisterService registerService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<RegisterUserResponse>> register(@Valid @RequestBody RegisterUserRequest request) {
        RegisterUserResponse user = registerService.register(request);
        ApiResponse<RegisterUserResponse> result = ApiResponse.of(HttpStatus.CREATED.value(), ResponseMessages.USER_CREATED, user);

        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }
}
package com.kodex.employee_portal.user.controller;

import com.kodex.employee_portal.common.dto.ApiResponse;
import com.kodex.employee_portal.user.dto.*;
import com.kodex.employee_portal.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/users")
@PreAuthorize("hasAnyRole('EMPLOYEE', 'HR')")
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<UserProfileResponse>> getProfile(
            @AuthenticationPrincipal Jwt jwt) {

        UserProfileResponse profile =
                userService.getProfile(jwt.getSubject());

        return ResponseEntity.ok(
                ApiResponse.of(HttpStatus.OK.value(), "Profile retrieved successfully", profile)
        );
    }

    @PatchMapping("/me")
    public ResponseEntity<ApiResponse<Void>> updateMe(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody UpdateProfileRequest request) {
        UpdateUserRequest updateRequest = new UpdateUserRequest(
                null,
                null,
                request.firstName(),
                request.lastName()
        );

        userService.updateUser(jwt.getSubject(), updateRequest);

        return ResponseEntity.ok(
                ApiResponse.of(HttpStatus.OK.value(), "Profile updated successfully")
        );
    }
} 
package com.kodex.employee_portal.user.controller;

import java.util.List;

import com.kodex.employee_portal.common.dto.ApiResponse;
import com.kodex.employee_portal.user.dto.DeleteUsersRequest;
import com.kodex.employee_portal.user.dto.GetUserResponse;
import com.kodex.employee_portal.user.dto.UpdateUserRequest;
import com.kodex.employee_portal.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/admin/users")
@PreAuthorize("hasRole('HR')")
public class AdminUserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<GetUserResponse>>> getUsers(
            @RequestParam(defaultValue = "0") int first,
            @RequestParam(defaultValue = "20") int max) {

        List<GetUserResponse> users =
                userService.getUsers(first, max);

        return ResponseEntity.ok(
                ApiResponse.of(HttpStatus.OK.value(), "Users retrieved successfully", users)
        );
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> updateUser(
            @PathVariable String id,
            @Valid @RequestBody UpdateUserRequest request) {

        userService.updateUser(id, request);

        return ResponseEntity.ok(
                ApiResponse.of(HttpStatus.OK.value(), "User updated successfully")
        );
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> deleteUsers(
            @Valid @RequestBody DeleteUsersRequest request) {

        userService.deleteUsers(request);

        return ResponseEntity.ok(
                ApiResponse.of(HttpStatus.OK.value(), "Users deleted successfully")
        );
    }
}
package com.kodex.employee_portal.user.controller;

import com.kodex.employee_portal.user.dto.DeleteUsersRequest;
import com.kodex.employee_portal.user.dto.GetUserResponse;
import com.kodex.employee_portal.user.dto.UpdateUserRequest;
import com.kodex.employee_portal.service.KeycloakService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/v1/users")
@PreAuthorize("hasAnyRole('EMPLOYEE', 'HR')")
public class UserController {

    private final KeycloakService userService;

    public UserController(KeycloakService userService) {
        this.userService = userService;
    }

    @GetMapping("/profile")
    public ResponseEntity<Map<String, Object>> getProfile(@AuthenticationPrincipal Jwt jwt) {
        Map<String, Object> profile = Map.of(
            "subject", jwt.getSubject(),
            "email", jwt.getClaimAsString("email"),
            "name", jwt.getClaimAsString("name"),
            "preferred_username", jwt.getClaimAsString("preferred_username")
        );
        return ResponseEntity.ok(profile);
    }

    @GetMapping
    public ResponseEntity<List<GetUserResponse>> getUsers() {
        List<GetUserResponse> users = userService.getUsers();
        return ResponseEntity.ok(users);
    }

    @PatchMapping("/me")
    public ResponseEntity<String> updateMe(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody UpdateUserRequest request) {
        userService.updateUser(jwt.getSubject(), request); // ID comes from the token
        return ResponseEntity.ok("User profile updated successfully");
    }

    @PatchMapping("/{id}")
    public ResponseEntity<String> updateUser(@PathVariable String id, @Valid @RequestBody UpdateUserRequest request) {
        userService.updateUser(id, request);
        return ResponseEntity.ok("User profile updated successfully");
    }

    @DeleteMapping
    public ResponseEntity<String> deleteUser(@RequestBody DeleteUsersRequest request) {
        userService.deleteUser(request);
        return ResponseEntity.ok("Deleted " + request.ids().size() + " users successfully");
    }

} 
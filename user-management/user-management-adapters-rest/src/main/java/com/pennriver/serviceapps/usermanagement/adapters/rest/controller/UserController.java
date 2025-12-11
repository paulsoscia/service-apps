package com.pennriver.serviceapps.usermanagement.adapters.rest.controller;

import com.pennriver.serviceapps.usermanagement.application.dto.CreateUserRequest;
import com.pennriver.serviceapps.usermanagement.application.dto.UpdateUserRequest;
import com.pennriver.serviceapps.usermanagement.application.dto.UserResponse;
import com.pennriver.serviceapps.usermanagement.application.service.*;
import com.pennriver.serviceapps.usermanagement.domain.model.UserId;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for user management operations.
 */
@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final CreateUserService createUserService;
    private final UpdateUserService updateUserService;
    private final DeactivateUserService deactivateUserService;
    private final GetUserService getUserService;
    private final ListUsersService listUsersService;
    private final AssignRoleToUserService assignRoleToUserService;
    private final RemoveRoleFromUserService removeRoleFromUserService;

    public UserController(
        CreateUserService createUserService,
        UpdateUserService updateUserService,
        DeactivateUserService deactivateUserService,
        GetUserService getUserService,
        ListUsersService listUsersService,
        AssignRoleToUserService assignRoleToUserService,
        RemoveRoleFromUserService removeRoleFromUserService
    ) {
        this.createUserService = createUserService;
        this.updateUserService = updateUserService;
        this.deactivateUserService = deactivateUserService;
        this.getUserService = getUserService;
        this.listUsersService = listUsersService;
        this.assignRoleToUserService = assignRoleToUserService;
        this.removeRoleFromUserService = removeRoleFromUserService;
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@Valid @RequestBody CreateUserRequest request) {
        UserResponse response = createUserService.execute(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable String id) {
        UserResponse response = getUserService.execute(UserId.fromString(id));
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> listUsers(
        @RequestParam(required = false) String email,
        @RequestParam(required = false) String status,
        @RequestParam(required = false) String roleId
    ) {
        List<UserResponse> users = listUsersService.execute(email, status, roleId);
        return ResponseEntity.ok(users);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(
        @PathVariable String id,
        @Valid @RequestBody UpdateUserRequest request
    ) {
        UserResponse response = updateUserService.execute(UserId.fromString(id), request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deactivateUser(@PathVariable String id) {
        deactivateUserService.execute(UserId.fromString(id));
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/roles/{roleId}")
    public ResponseEntity<UserResponse> assignRole(
        @PathVariable String id,
        @PathVariable String roleId
    ) {
        UserResponse response = assignRoleToUserService.execute(UserId.fromString(id), roleId);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}/roles/{roleId}")
    public ResponseEntity<UserResponse> removeRole(
        @PathVariable String id,
        @PathVariable String roleId
    ) {
        UserResponse response = removeRoleFromUserService.execute(UserId.fromString(id), roleId);
        return ResponseEntity.ok(response);
    }
}






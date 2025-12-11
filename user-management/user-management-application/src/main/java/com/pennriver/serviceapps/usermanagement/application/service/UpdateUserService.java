package com.pennriver.serviceapps.usermanagement.application.service;

import com.pennriver.serviceapps.usermanagement.application.dto.UpdateUserRequest;
import com.pennriver.serviceapps.usermanagement.application.dto.UserResponse;
import com.pennriver.serviceapps.usermanagement.application.mapper.UserMapper;
import com.pennriver.serviceapps.usermanagement.domain.model.EmailAddress;
import com.pennriver.serviceapps.usermanagement.domain.model.User;
import com.pennriver.serviceapps.usermanagement.domain.model.UserId;
import com.pennriver.serviceapps.usermanagement.domain.port.UserRepository;

import java.time.Instant;

/**
 * Use case service for updating an existing user.
 */
public class UpdateUserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UpdateUserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserResponse execute(UserId userId, UpdateUserRequest request) {
        User existingUser = userRepository.findById(userId)
            .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));

        User.Builder builder = User.builder()
            .id(existingUser.getId())
            .name(request.name() != null ? request.name() : existingUser.getName())
            .email(request.email() != null ? EmailAddress.of(request.email()) : existingUser.getEmail())
            .status(existingUser.getStatus())
            .roleIds(existingUser.getRoleIds())
            .metadata(request.metadata() != null ? request.metadata() : existingUser.getMetadata())
            .createdAt(existingUser.getCreatedAt())
            .updatedAt(Instant.now());

        // Check for duplicate email if email is being changed
        if (request.email() != null && !request.email().equals(existingUser.getEmail().getValue())) {
            if (userRepository.existsByEmail(request.email())) {
                throw new IllegalArgumentException("User with email " + request.email() + " already exists");
            }
        }

        User updatedUser = userRepository.save(builder.build());
        return userMapper.toResponse(updatedUser);
    }
}


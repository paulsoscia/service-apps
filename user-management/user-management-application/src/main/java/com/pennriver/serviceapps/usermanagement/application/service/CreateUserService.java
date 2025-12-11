package com.pennriver.serviceapps.usermanagement.application.service;

import com.pennriver.serviceapps.usermanagement.application.dto.CreateUserRequest;
import com.pennriver.serviceapps.usermanagement.application.dto.UserResponse;
import com.pennriver.serviceapps.usermanagement.application.mapper.UserMapper;
import com.pennriver.serviceapps.usermanagement.domain.model.EmailAddress;
import com.pennriver.serviceapps.usermanagement.domain.model.User;
import com.pennriver.serviceapps.usermanagement.domain.model.UserId;
import com.pennriver.serviceapps.usermanagement.domain.model.UserStatus;
import com.pennriver.serviceapps.usermanagement.domain.port.UserRepository;

import java.time.Instant;

/**
 * Use case service for creating a new user.
 */
public class CreateUserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public CreateUserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserResponse execute(CreateUserRequest request) {
        EmailAddress email = EmailAddress.of(request.email());

        // Check for duplicate email
        if (userRepository.existsByEmail(email.getValue())) {
            throw new IllegalArgumentException("User with email " + email.getValue() + " already exists");
        }

        User user = User.builder()
            .id(UserId.generate())
            .name(request.name())
            .email(email)
            .status(UserStatus.ACTIVE)
            .metadata(request.metadata())
            .createdAt(Instant.now())
            .updatedAt(Instant.now())
            .build();

        User savedUser = userRepository.save(user);
        return userMapper.toResponse(savedUser);
    }
}






package com.pennriver.serviceapps.usermanagement.application.service;

import com.pennriver.serviceapps.usermanagement.application.dto.UserResponse;
import com.pennriver.serviceapps.usermanagement.application.mapper.UserMapper;
import com.pennriver.serviceapps.usermanagement.domain.model.UserId;
import com.pennriver.serviceapps.usermanagement.domain.port.UserRepository;

/**
 * Use case service for retrieving a single user by ID.
 */
public class GetUserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public GetUserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserResponse execute(UserId userId) {
        return userRepository.findById(userId)
            .map(userMapper::toResponse)
            .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));
    }
}






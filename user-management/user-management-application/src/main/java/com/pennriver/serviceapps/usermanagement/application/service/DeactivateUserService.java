package com.pennriver.serviceapps.usermanagement.application.service;

import com.pennriver.serviceapps.usermanagement.application.dto.UserResponse;
import com.pennriver.serviceapps.usermanagement.application.mapper.UserMapper;
import com.pennriver.serviceapps.usermanagement.domain.model.User;
import com.pennriver.serviceapps.usermanagement.domain.model.UserId;
import com.pennriver.serviceapps.usermanagement.domain.model.UserStatus;
import com.pennriver.serviceapps.usermanagement.domain.port.UserRepository;

/**
 * Use case service for deactivating a user.
 */
public class DeactivateUserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public DeactivateUserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserResponse execute(UserId userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));

        if (user.getStatus() == UserStatus.INACTIVE) {
            throw new IllegalStateException("User is already inactive: " + userId);
        }

        User deactivatedUser = user.withStatus(UserStatus.INACTIVE);
        User savedUser = userRepository.save(deactivatedUser);
        return userMapper.toResponse(savedUser);
    }
}






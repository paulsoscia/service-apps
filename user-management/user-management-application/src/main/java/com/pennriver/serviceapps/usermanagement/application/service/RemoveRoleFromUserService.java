package com.pennriver.serviceapps.usermanagement.application.service;

import com.pennriver.serviceapps.usermanagement.application.dto.UserResponse;
import com.pennriver.serviceapps.usermanagement.application.mapper.UserMapper;
import com.pennriver.serviceapps.usermanagement.domain.model.User;
import com.pennriver.serviceapps.usermanagement.domain.model.UserId;
import com.pennriver.serviceapps.usermanagement.domain.port.UserRepository;

/**
 * Use case service for removing a role from a user.
 */
public class RemoveRoleFromUserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public RemoveRoleFromUserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public UserResponse execute(UserId userId, String roleId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));

        if (!user.hasRole(roleId)) {
            throw new IllegalStateException("User does not have role: " + roleId);
        }

        User updatedUser = user.withoutRole(roleId);
        User savedUser = userRepository.save(updatedUser);
        return userMapper.toResponse(savedUser);
    }
}






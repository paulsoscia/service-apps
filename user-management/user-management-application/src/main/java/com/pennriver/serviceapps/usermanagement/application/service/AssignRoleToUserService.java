package com.pennriver.serviceapps.usermanagement.application.service;

import com.pennriver.serviceapps.usermanagement.application.dto.UserResponse;
import com.pennriver.serviceapps.usermanagement.application.mapper.UserMapper;
import com.pennriver.serviceapps.usermanagement.domain.model.User;
import com.pennriver.serviceapps.usermanagement.domain.model.UserId;
import com.pennriver.serviceapps.usermanagement.domain.port.RoleRepository;
import com.pennriver.serviceapps.usermanagement.domain.port.UserRepository;

/**
 * Use case service for assigning a role to a user.
 */
public class AssignRoleToUserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;

    public AssignRoleToUserService(
        UserRepository userRepository,
        RoleRepository roleRepository,
        UserMapper userMapper
    ) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.userMapper = userMapper;
    }

    public UserResponse execute(UserId userId, String roleId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));

        if (!roleRepository.existsById(roleId)) {
            throw new IllegalArgumentException("Role not found: " + roleId);
        }

        if (user.hasRole(roleId)) {
            throw new IllegalStateException("User already has role: " + roleId);
        }

        User updatedUser = user.withRole(roleId);
        User savedUser = userRepository.save(updatedUser);
        return userMapper.toResponse(savedUser);
    }
}






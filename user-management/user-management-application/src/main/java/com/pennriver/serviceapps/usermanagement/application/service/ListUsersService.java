package com.pennriver.serviceapps.usermanagement.application.service;

import com.pennriver.serviceapps.usermanagement.application.dto.UserResponse;
import com.pennriver.serviceapps.usermanagement.application.mapper.UserMapper;
import com.pennriver.serviceapps.usermanagement.domain.model.User;
import com.pennriver.serviceapps.usermanagement.domain.model.UserStatus;
import com.pennriver.serviceapps.usermanagement.domain.port.UserQueryService;
import com.pennriver.serviceapps.usermanagement.domain.port.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Use case service for listing users with optional filters.
 */
public class ListUsersService {
    private final UserRepository userRepository;
    private final UserQueryService userQueryService;
    private final UserMapper userMapper;

    public ListUsersService(
        UserRepository userRepository,
        UserQueryService userQueryService,
        UserMapper userMapper
    ) {
        this.userRepository = userRepository;
        this.userQueryService = userQueryService;
        this.userMapper = userMapper;
    }

    public List<UserResponse> execute(String email, String status, String roleId) {
        List<User> users;

        if (email != null || status != null || roleId != null) {
            UserStatus userStatus = status != null ? UserStatus.valueOf(status.toUpperCase()) : null;
            users = userQueryService.findUsers(email, userStatus, roleId);
        } else {
            // For now, return all users. In production, this should be paginated.
            users = userRepository.findAll();
        }

        return users.stream()
            .map(userMapper::toResponse)
            .collect(Collectors.toList());
    }
}






package com.pennriver.serviceapps.usermanagement.application.mapper;

import com.pennriver.serviceapps.usermanagement.application.dto.UserResponse;
import com.pennriver.serviceapps.usermanagement.domain.model.User;

/**
 * Mapper for converting between domain entities and DTOs.
 */
public class UserMapper {
    public UserResponse toResponse(User user) {
        return new UserResponse(
            user.getId().toString(),
            user.getName(),
            user.getEmail().getValue(),
            user.getStatus(),
            user.getRoleIds(),
            user.getMetadata(),
            user.getCreatedAt(),
            user.getUpdatedAt()
        );
    }
}






package com.pennriver.serviceapps.usermanagement.adapters.persistence.mapper;

import com.pennriver.serviceapps.usermanagement.adapters.persistence.entity.UserEntity;
import com.pennriver.serviceapps.usermanagement.adapters.persistence.entity.UserStatusEntity;
import com.pennriver.serviceapps.usermanagement.domain.model.EmailAddress;
import com.pennriver.serviceapps.usermanagement.domain.model.User;
import com.pennriver.serviceapps.usermanagement.domain.model.UserId;
import com.pennriver.serviceapps.usermanagement.domain.model.UserStatus;
import org.springframework.stereotype.Component;

/**
 * Mapper between domain User and persistence UserEntity.
 */
@Component
public class UserEntityMapper {
    public UserEntity toEntity(User user) {
        return new UserEntity(
            user.getId().toString(),
            user.getName(),
            user.getEmail().getValue(),
            toEntityStatus(user.getStatus()),
            user.getRoleIds(),
            user.getMetadata(),
            user.getCreatedAt(),
            user.getUpdatedAt()
        );
    }

    public User toDomain(UserEntity entity) {
        return User.builder()
            .id(UserId.fromString(entity.getId()))
            .name(entity.getName())
            .email(EmailAddress.of(entity.getEmail()))
            .status(toDomainStatus(entity.getStatus()))
            .roleIds(entity.getRoleIds())
            .metadata(entity.getMetadata())
            .createdAt(entity.getCreatedAt())
            .updatedAt(entity.getUpdatedAt())
            .build();
    }

    private UserStatusEntity toEntityStatus(UserStatus status) {
        return switch (status) {
            case ACTIVE -> UserStatusEntity.ACTIVE;
            case INACTIVE -> UserStatusEntity.INACTIVE;
            case SUSPENDED -> UserStatusEntity.SUSPENDED;
            case PENDING_VERIFICATION -> UserStatusEntity.PENDING_VERIFICATION;
        };
    }

    private UserStatus toDomainStatus(UserStatusEntity status) {
        return switch (status) {
            case ACTIVE -> UserStatus.ACTIVE;
            case INACTIVE -> UserStatus.INACTIVE;
            case SUSPENDED -> UserStatus.SUSPENDED;
            case PENDING_VERIFICATION -> UserStatus.PENDING_VERIFICATION;
        };
    }
}






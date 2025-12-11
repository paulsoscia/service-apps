package com.pennriver.serviceapps.usermanagement.adapters.persistence.adapter;

import com.pennriver.serviceapps.usermanagement.adapters.persistence.entity.UserEntity;
import com.pennriver.serviceapps.usermanagement.adapters.persistence.entity.UserStatusEntity;
import com.pennriver.serviceapps.usermanagement.adapters.persistence.mapper.UserEntityMapper;
import com.pennriver.serviceapps.usermanagement.adapters.persistence.repository.JpaUserRepository;
import com.pennriver.serviceapps.usermanagement.domain.model.User;
import com.pennriver.serviceapps.usermanagement.domain.model.UserStatus;
import com.pennriver.serviceapps.usermanagement.domain.port.UserQueryService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Adapter implementing the UserQueryService port using JPA.
 */
@Component
public class UserQueryServiceAdapter implements UserQueryService {
    private final JpaUserRepository jpaUserRepository;
    private final UserEntityMapper mapper;

    public UserQueryServiceAdapter(JpaUserRepository jpaUserRepository, UserEntityMapper mapper) {
        this.jpaUserRepository = jpaUserRepository;
        this.mapper = mapper;
    }

    @Override
    public List<User> findByEmail(String emailPattern) {
        // Simple implementation - in production, use proper pattern matching
        return jpaUserRepository.findAll().stream()
            .filter(entity -> entity.getEmail().contains(emailPattern))
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public List<User> findByStatus(UserStatus status) {
        UserStatusEntity entityStatus = toEntityStatus(status);
        return jpaUserRepository.findAll().stream()
            .filter(entity -> entity.getStatus() == entityStatus)
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public List<User> findByRole(String roleId) {
        return jpaUserRepository.findAll().stream()
            .filter(entity -> entity.getRoleIds().contains(roleId))
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public List<User> findUsers(String emailPattern, UserStatus status, String roleId) {
        return jpaUserRepository.findAll().stream()
            .filter(entity -> {
                boolean matches = true;
                if (emailPattern != null) {
                    matches = matches && entity.getEmail().contains(emailPattern);
                }
                if (status != null) {
                    matches = matches && entity.getStatus() == toEntityStatus(status);
                }
                if (roleId != null) {
                    matches = matches && entity.getRoleIds().contains(roleId);
                }
                return matches;
            })
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }

    private UserStatusEntity toEntityStatus(UserStatus status) {
        return switch (status) {
            case ACTIVE -> UserStatusEntity.ACTIVE;
            case INACTIVE -> UserStatusEntity.INACTIVE;
            case SUSPENDED -> UserStatusEntity.SUSPENDED;
            case PENDING_VERIFICATION -> UserStatusEntity.PENDING_VERIFICATION;
        };
    }
}






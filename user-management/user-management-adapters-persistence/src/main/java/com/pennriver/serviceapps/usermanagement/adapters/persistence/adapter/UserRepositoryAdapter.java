package com.pennriver.serviceapps.usermanagement.adapters.persistence.adapter;

import com.pennriver.serviceapps.usermanagement.adapters.persistence.entity.UserEntity;
import com.pennriver.serviceapps.usermanagement.adapters.persistence.entity.UserStatusEntity;
import com.pennriver.serviceapps.usermanagement.adapters.persistence.mapper.UserEntityMapper;
import com.pennriver.serviceapps.usermanagement.adapters.persistence.repository.JpaUserRepository;
import com.pennriver.serviceapps.usermanagement.domain.model.User;
import com.pennriver.serviceapps.usermanagement.domain.model.UserId;
import com.pennriver.serviceapps.usermanagement.domain.port.UserRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adapter implementing the UserRepository port using JPA.
 */
@Component
public class UserRepositoryAdapter implements UserRepository {
    private final JpaUserRepository jpaUserRepository;
    private final UserEntityMapper mapper;

    public UserRepositoryAdapter(JpaUserRepository jpaUserRepository, UserEntityMapper mapper) {
        this.jpaUserRepository = jpaUserRepository;
        this.mapper = mapper;
    }

    @Override
    public User save(User user) {
        UserEntity entity = mapper.toEntity(user);
        UserEntity saved = jpaUserRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<User> findById(UserId id) {
        return jpaUserRepository.findById(id.toString())
            .map(mapper::toDomain);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaUserRepository.findByEmail(email)
            .map(mapper::toDomain);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaUserRepository.existsByEmail(email);
    }

    @Override
    public List<User> findAll() {
        return jpaUserRepository.findAll().stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }

    @Override
    public void deleteById(UserId id) {
        jpaUserRepository.deleteById(id.toString());
    }
}






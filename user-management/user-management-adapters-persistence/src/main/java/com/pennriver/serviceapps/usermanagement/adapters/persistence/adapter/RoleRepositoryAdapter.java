package com.pennriver.serviceapps.usermanagement.adapters.persistence.adapter;

import com.pennriver.serviceapps.usermanagement.domain.model.Role;
import com.pennriver.serviceapps.usermanagement.domain.port.RoleRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Adapter implementing the RoleRepository port.
 * This is a simple in-memory implementation for now.
 * In production, this would use JPA similar to UserRepositoryAdapter.
 */
@Component
public class RoleRepositoryAdapter implements RoleRepository {
    // TODO: Replace with JPA implementation
    private final List<Role> roles = new ArrayList<>();

    public RoleRepositoryAdapter() {
        // Initialize with some default roles
        roles.add(new Role("admin", "Administrator", "Full system access", Set.of("*")));
        roles.add(new Role("user", "User", "Standard user access", Set.of("read:own", "write:own")));
        roles.add(new Role("viewer", "Viewer", "Read-only access", Set.of("read:all")));
    }

    @Override
    public Optional<Role> findById(String roleId) {
        return roles.stream()
            .filter(role -> role.getId().equals(roleId))
            .findFirst();
    }

    @Override
    public List<Role> findAll() {
        return new ArrayList<>(roles);
    }

    @Override
    public List<Role> findByIds(Set<String> roleIds) {
        return roles.stream()
            .filter(role -> roleIds.contains(role.getId()))
            .toList();
    }

    @Override
    public boolean existsById(String roleId) {
        return roles.stream()
            .anyMatch(role -> role.getId().equals(roleId));
    }
}






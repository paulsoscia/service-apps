package com.pennriver.serviceapps.usermanagement.domain.port;

import com.pennriver.serviceapps.usermanagement.domain.model.Role;

import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Port interface for retrieving Role entities.
 * This is a domain port that will be implemented by infrastructure adapters.
 */
public interface RoleRepository {
    /**
     * Find a role by ID.
     */
    Optional<Role> findById(String roleId);

    /**
     * Find all roles.
     */
    List<Role> findAll();

    /**
     * Find roles by their IDs.
     */
    List<Role> findByIds(Set<String> roleIds);

    /**
     * Check if a role exists with the given ID.
     */
    boolean existsById(String roleId);
}






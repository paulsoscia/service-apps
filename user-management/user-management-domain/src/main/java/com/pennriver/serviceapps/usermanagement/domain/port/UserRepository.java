package com.pennriver.serviceapps.usermanagement.domain.port;

import com.pennriver.serviceapps.usermanagement.domain.model.User;
import com.pennriver.serviceapps.usermanagement.domain.model.UserId;

import java.util.List;
import java.util.Optional;

/**
 * Port interface for persisting and retrieving User entities.
 * This is a domain port that will be implemented by infrastructure adapters.
 */
public interface UserRepository {
    /**
     * Save a user (create or update).
     */
    User save(User user);

    /**
     * Find a user by ID.
     */
    Optional<User> findById(UserId id);

    /**
     * Find a user by email address.
     */
    Optional<User> findByEmail(String email);

    /**
     * Check if a user exists with the given email.
     */
    boolean existsByEmail(String email);

    /**
     * Find all users.
     */
    List<User> findAll();

    /**
     * Delete a user by ID.
     */
    void deleteById(UserId id);
}

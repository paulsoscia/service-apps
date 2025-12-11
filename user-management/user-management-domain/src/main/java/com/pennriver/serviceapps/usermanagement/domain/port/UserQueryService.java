package com.pennriver.serviceapps.usermanagement.domain.port;

import com.pennriver.serviceapps.usermanagement.domain.model.User;
import com.pennriver.serviceapps.usermanagement.domain.model.UserStatus;

import java.util.List;

/**
 * Port interface for querying users with various filters.
 * This separates read operations that may require different optimization strategies.
 */
public interface UserQueryService {
    /**
     * Find users by email (supports partial matching).
     */
    List<User> findByEmail(String emailPattern);

    /**
     * Find users by status.
     */
    List<User> findByStatus(UserStatus status);

    /**
     * Find users that have a specific role.
     */
    List<User> findByRole(String roleId);

    /**
     * Find users matching multiple criteria.
     */
    List<User> findUsers(String emailPattern, UserStatus status, String roleId);
}






package com.pennriver.serviceapps.usermanagement.application.dto;

import com.pennriver.serviceapps.usermanagement.domain.model.UserStatus;
import java.time.Instant;
import java.util.Map;
import java.util.Set;

/**
 * DTO for user response data.
 */
public record UserResponse(
    String id,
    String name,
    String email,
    UserStatus status,
    Set<String> roleIds,
    Map<String, String> metadata,
    Instant createdAt,
    Instant updatedAt
) {}






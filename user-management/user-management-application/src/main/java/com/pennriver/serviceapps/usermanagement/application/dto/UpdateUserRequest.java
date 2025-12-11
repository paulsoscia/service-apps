package com.pennriver.serviceapps.usermanagement.application.dto;

import jakarta.validation.constraints.Email;
import java.util.Map;

/**
 * DTO for updating an existing user.
 */
public record UpdateUserRequest(
    String name,

    @Email(message = "Email must be valid")
    String email,

    Map<String, String> metadata
) {}






package com.pennriver.serviceapps.usermanagement.domain.model;

import java.util.Objects;
import java.util.Set;

/**
 * Domain entity representing a role with associated permissions.
 */
public final class Role {
    private final String id;
    private final String name;
    private final String description;
    private final Set<String> permissions;

    public Role(String id, String name, String description, Set<String> permissions) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Role id cannot be null or blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Role name cannot be null or blank");
        }
        this.id = id;
        this.name = name;
        this.description = description;
        this.permissions = permissions != null ? Set.copyOf(permissions) : Set.of();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Set<String> getPermissions() {
        return permissions;
    }

    public boolean hasPermission(String permission) {
        return permissions.contains(permission);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Role role = (Role) o;
        return Objects.equals(id, role.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}






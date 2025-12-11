package com.pennriver.serviceapps.usermanagement.domain.model;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Domain entity representing a user in the system.
 */
public final class User {
    private final UserId id;
    private final String name;
    private final EmailAddress email;
    private final UserStatus status;
    private final Set<String> roleIds;
    private final Map<String, String> metadata;
    private final Instant createdAt;
    private final Instant updatedAt;

    private User(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.email = builder.email;
        this.status = builder.status;
        this.roleIds = builder.roleIds != null ? Set.copyOf(builder.roleIds) : Set.of();
        this.metadata = builder.metadata != null ? Map.copyOf(builder.metadata) : Map.of();
        this.createdAt = builder.createdAt;
        this.updatedAt = builder.updatedAt;
    }

    public UserId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public EmailAddress getEmail() {
        return email;
    }

    public UserStatus getStatus() {
        return status;
    }

    public Set<String> getRoleIds() {
        return roleIds;
    }

    public Map<String, String> getMetadata() {
        return metadata;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public boolean hasRole(String roleId) {
        return roleIds.contains(roleId);
    }

    public User withStatus(UserStatus newStatus) {
        return new Builder(this)
            .status(newStatus)
            .updatedAt(Instant.now())
            .build();
    }

    public User withRole(String roleId) {
        Set<String> newRoles = new java.util.HashSet<>(roleIds);
        newRoles.add(roleId);
        return new Builder(this)
            .roleIds(newRoles)
            .updatedAt(Instant.now())
            .build();
    }

    public User withoutRole(String roleId) {
        Set<String> newRoles = new java.util.HashSet<>(roleIds);
        newRoles.remove(roleId);
        return new Builder(this)
            .roleIds(newRoles)
            .updatedAt(Instant.now())
            .build();
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private UserId id;
        private String name;
        private EmailAddress email;
        private UserStatus status = UserStatus.ACTIVE;
        private Set<String> roleIds;
        private Map<String, String> metadata;
        private Instant createdAt;
        private Instant updatedAt;

        private Builder() {}

        private Builder(User user) {
            this.id = user.id;
            this.name = user.name;
            this.email = user.email;
            this.status = user.status;
            this.roleIds = user.roleIds;
            this.metadata = user.metadata;
            this.createdAt = user.createdAt;
            this.updatedAt = user.updatedAt;
        }

        public Builder id(UserId id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder email(EmailAddress email) {
            this.email = email;
            return this;
        }

        public Builder status(UserStatus status) {
            this.status = status;
            return this;
        }

        public Builder roleIds(Set<String> roleIds) {
            this.roleIds = roleIds;
            return this;
        }

        public Builder metadata(Map<String, String> metadata) {
            this.metadata = metadata;
            return this;
        }

        public Builder createdAt(Instant createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder updatedAt(Instant updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public User build() {
            if (id == null) {
                throw new IllegalStateException("User id is required");
            }
            if (name == null || name.isBlank()) {
                throw new IllegalStateException("User name is required");
            }
            if (email == null) {
                throw new IllegalStateException("User email is required");
            }
            if (createdAt == null) {
                createdAt = Instant.now();
            }
            if (updatedAt == null) {
                updatedAt = createdAt;
            }
            return new User(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}






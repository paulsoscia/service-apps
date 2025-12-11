package com.pennriver.serviceapps.usermanagement.config;

import com.pennriver.serviceapps.usermanagement.application.mapper.UserMapper;
import com.pennriver.serviceapps.usermanagement.application.service.*;
import com.pennriver.serviceapps.usermanagement.domain.port.RoleRepository;
import com.pennriver.serviceapps.usermanagement.domain.port.UserQueryService;
import com.pennriver.serviceapps.usermanagement.domain.port.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Spring configuration for application services.
 * This wires up the use case services with their dependencies.
 */
@Configuration
public class ApplicationConfig {
    @Bean
    public UserMapper userMapper() {
        return new UserMapper();
    }

    @Bean
    public CreateUserService createUserService(UserRepository userRepository, UserMapper userMapper) {
        return new CreateUserService(userRepository, userMapper);
    }

    @Bean
    public GetUserService getUserService(UserRepository userRepository, UserMapper userMapper) {
        return new GetUserService(userRepository, userMapper);
    }

    @Bean
    public ListUsersService listUsersService(
        UserRepository userRepository,
        UserQueryService userQueryService,
        UserMapper userMapper
    ) {
        return new ListUsersService(userRepository, userQueryService, userMapper);
    }

    @Bean
    public UpdateUserService updateUserService(UserRepository userRepository, UserMapper userMapper) {
        return new UpdateUserService(userRepository, userMapper);
    }

    @Bean
    public DeactivateUserService deactivateUserService(UserRepository userRepository, UserMapper userMapper) {
        return new DeactivateUserService(userRepository, userMapper);
    }

    @Bean
    public AssignRoleToUserService assignRoleToUserService(
        UserRepository userRepository,
        RoleRepository roleRepository,
        UserMapper userMapper
    ) {
        return new AssignRoleToUserService(userRepository, roleRepository, userMapper);
    }

    @Bean
    public RemoveRoleFromUserService removeRoleFromUserService(
        UserRepository userRepository,
        UserMapper userMapper
    ) {
        return new RemoveRoleFromUserService(userRepository, userMapper);
    }
}






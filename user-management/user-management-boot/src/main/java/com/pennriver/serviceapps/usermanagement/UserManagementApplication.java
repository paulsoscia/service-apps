package com.pennriver.serviceapps.usermanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Main Spring Boot application class for the User Management ServiceApp.
 */
@SpringBootApplication(scanBasePackages = "com.pennriver.serviceapps.usermanagement")
@EnableJpaRepositories(basePackages = "com.pennriver.serviceapps.usermanagement.adapters.persistence.repository")
@EntityScan(basePackages = "com.pennriver.serviceapps.usermanagement.adapters.persistence.entity")
public class UserManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserManagementApplication.class, args);
    }
}






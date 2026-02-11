package com.security.sample.sample_application.config;

import com.security.sample.sample_application.entity.User;
import com.security.sample.sample_application.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@example.com");
            admin.setRole("ROLE_ADMIN");

            User regularUser = new User();
            regularUser.setUsername("user");
            regularUser.setPassword(passwordEncoder.encode("user123"));
            regularUser.setEmail("user@example.com");
            regularUser.setRole("ROLE_USER");

            userRepository.save(admin);
            userRepository.save(regularUser);

            log.info("===========================================");
            log.info("Database initialized with test users:");
            log.info("  Admin -> username: admin, password: admin123");
            log.info("  User  -> username: user,  password: user123");
            log.info("===========================================");
        }
    }
}
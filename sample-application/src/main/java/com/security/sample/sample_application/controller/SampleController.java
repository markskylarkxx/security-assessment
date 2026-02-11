package com.security.sample.sample_application.controller;

import com.security.sample.sample_application.entity.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api")
public class SampleController {

    // Public endpoint
    @GetMapping("/public/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Service is healthy");
    }

    // Requires authentication
    @GetMapping("/user/me")
    public ResponseEntity<String> getCurrentUser(Principal principal) {
        String username = principal != null ? principal.getName() : "anonymous";
        return ResponseEntity.ok("Hello, " + username + "! This is your profile.");
    }

    @GetMapping("/user/details")
    public ResponseEntity<UserDetails> getUserDetails(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(userDetails);
    }

    // Requires ADMIN role
    @GetMapping("/admin/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<User>> getAllUsers() {
        // Mock data - in real app would come from database
        List<User> users = List.of(
                new User(1L, "admin", "********", "admin@example.com", "ROLE_ADMIN"),
                new User(2L, "user", "********", "user@example.com", "ROLE_USER"),
                new User(3L, "john", "********", "john@example.com", "ROLE_USER")
        );

        log.info("Admin accessed users list");
        return ResponseEntity.ok(users);
    }

    // Requires ADMIN role - method level security
    @PostMapping("/admin/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        log.info("Admin created new user: {}", user.getUsername());
        return ResponseEntity.ok(user);
    }
}
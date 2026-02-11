package com.security.core.controller;

import com.security.core.dto.LoginRequest;
import com.security.core.dto.LoginResponse;
import com.security.core.security.jwt.JwtTokenProvider;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        log.info("Login attempt for user: {}", loginRequest.getUsername());
        System.out.println("=== LOGIN START ===");
        System.out.println("Username: " + loginRequest.getUsername());

        try {
            System.out.println("Attempting authentication...");

            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );

            System.out.println("Authentication successful!");

            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = jwtTokenProvider.generateToken(authentication);

            System.out.println("JWT generated successfully");
            log.info("User {} logged in successfully", loginRequest.getUsername());

            return ResponseEntity.ok(
                    LoginResponse.builder()
                            .token(jwt)
                            .username(loginRequest.getUsername())
                            .message("Login successful")
                            .build()
            );

        } catch (BadCredentialsException e) {
            System.out.println("BAD CREDENTIALS: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(LoginResponse.builder()
                            .message("Invalid username or password")
                            .build());

        } catch (Exception e) {
            System.out.println("ERROR: " + e.getClass().getName() + " - " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(LoginResponse.builder()
                            .message("Authentication failed: " + e.getMessage())
                            .build());
        }
    }



}
package com.security.core.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Data
@Component
@ConfigurationProperties(prefix = "security")
public class SecurityProperties {

    private JwtConfig jwt = new JwtConfig();
    private List<String> publicEndpoints = new ArrayList<>(List.of(
            "/api/auth/**",
            "/api/public/**",
            "/swagger-ui/**",
            "/v3/api-docs/**",
            "/actuator/health",
            "/error"
    ));

    @Data
    public static class JwtConfig {
        private String secret = "default-jwt-secret-key-change-in-production";
        private Long expiration = 86400000L; // 24 hours in milliseconds
        private Long refreshExpiration = 604800000L; // 7 days
        private String tokenPrefix = "Bearer ";
        private String tokenHeader = "Authorization";
    }

    // Convenience methods
    public String getJwtSecret() {
        return jwt.getSecret();
    }

    public Long getJwtExpirationMs() {
        return jwt.getExpiration();
    }

    public Long getJwtRefreshExpirationMs() {
        return jwt.getRefreshExpiration();
    }

    public String getTokenPrefix() {
        return jwt.getTokenPrefix();
    }

    public String getTokenHeader() {
        return jwt.getTokenHeader();
    }
}
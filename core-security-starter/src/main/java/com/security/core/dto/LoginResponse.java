package com.security.core.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponse {
    private String token;

    @Builder.Default  // Add this annotation
    private String type = "Bearer";

    private String username;
    private Long expiresIn;

    private String message;
}
package com.security.core.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.security.core.controller")
public class CoreWebAutoConfiguration {
    public CoreWebAutoConfiguration() {
        System.out.println("=== CoreWebAutoConfiguration INITIALIZED ===");
    }
}

package com.security.core.config;

import com.security.core.security.jwt.JwtAuthenticationFilter;
import com.security.core.security.jwt.JwtTokenProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
@EnableConfigurationProperties(SecurityProperties.class)
public class CoreSecurityAutoConfiguration {

    public CoreSecurityAutoConfiguration() {
        System.out.println("=== CoreSecurityAutoConfiguration INITIALIZED ===");
    }

    @Bean
    @ConditionalOnMissingBean
    public JwtTokenProvider jwtTokenProvider(SecurityProperties securityProperties) {
        System.out.println("=== CREATING JwtTokenProvider ===");
        System.out.println("JWT Secret: " + securityProperties.getJwtSecret().substring(0, 10) + "...");
        System.out.println("JWT Expiration: " + securityProperties.getJwtExpirationMs());
        System.out.println("Public Endpoints: " + securityProperties.getPublicEndpoints());
        return new JwtTokenProvider(securityProperties);
    }

    @Bean
    @ConditionalOnMissingBean
    public JwtAuthenticationFilter jwtAuthenticationFilter(
            JwtTokenProvider jwtTokenProvider,
            UserDetailsService userDetailsService,
            SecurityProperties securityProperties) {
        System.out.println("=== CREATING JwtAuthenticationFilter ===");
        System.out.println("Public Endpoints in Filter: " + securityProperties.getPublicEndpoints());
        return new JwtAuthenticationFilter(jwtTokenProvider, userDetailsService, securityProperties);
    }

    @Bean
    @ConditionalOnMissingBean
    public PasswordEncoder passwordEncoder() {
        System.out.println("=== CREATING PasswordEncoder ===");
        return new BCryptPasswordEncoder();
    }

    @Bean
    @ConditionalOnMissingBean(UserDetailsService.class)
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        System.out.println("=== CREATING DEFAULT IN-MEMORY USER DETAILS SERVICE ===");

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("admin123"))
                .roles("ADMIN")
                .build();

        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder.encode("user123"))
                .roles("USER")
                .build();

        System.out.println("Default users created: admin/admin123, user/user123");

        return new InMemoryUserDetailsManager(admin, user);
    }
}
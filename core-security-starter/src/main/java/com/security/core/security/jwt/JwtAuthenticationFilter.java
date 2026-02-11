package com.security.core.security.jwt;

import com.security.core.config.SecurityProperties;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenProvider jwtTokenProvider;
    private final UserDetailsService userDetailsService;
    private final SecurityProperties securityProperties;
    private final AntPathMatcher pathMatcher = new AntPathMatcher();

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String requestPath = request.getRequestURI();
        String method = request.getMethod();

        log.debug("=== JWT Filter: {} {} ===", method, requestPath);
        System.out.println("=== JWT Filter: " + method + " " + requestPath + " ===");

        // Skip JWT validation for public endpoints
        if (isPublicEndpoint(requestPath)) {
            log.debug("Public endpoint detected, skipping JWT validation: {}", requestPath);
            System.out.println("PUBLIC ENDPOINT - Skipping JWT: " + requestPath);
            filterChain.doFilter(request, response);
            return;
        }

        System.out.println("PROTECTED ENDPOINT - Checking JWT: " + requestPath);

        try {
            String jwt = getJwtFromRequest(request);

            if (StringUtils.hasText(jwt)) {
                System.out.println("JWT token found in request");
                if (jwtTokenProvider.validateToken(jwt)) {
                    String username = jwtTokenProvider.getUsernameFromToken(jwt);
                    log.debug("Valid JWT token for user: {}", username);

                    UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                    UsernamePasswordAuthenticationToken authentication =
                            new UsernamePasswordAuthenticationToken(
                                    userDetails,
                                    null,
                                    userDetails.getAuthorities()
                            );
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    log.debug("Set authentication in SecurityContext for user: {}", username);
                } else {
                    System.out.println("JWT token validation failed");
                }
            } else {
                System.out.println("No JWT token found in Authorization header");
            }
        } catch (Exception ex) {
            log.error("Could not set user authentication in security context", ex);
            System.out.println("ERROR in JWT filter: " + ex.getMessage());
        }

        filterChain.doFilter(request, response);
    }

    private boolean isPublicEndpoint(String requestPath) {
        boolean isPublic = securityProperties.getPublicEndpoints().stream()
                .anyMatch(pattern -> {
                    boolean matches = pathMatcher.match(pattern, requestPath);
                    if (matches) {
                        System.out.println("  Pattern '" + pattern + "' matches '" + requestPath + "'");
                    }
                    return matches;
                });

        if (!isPublic) {
            System.out.println("  No public pattern matches '" + requestPath + "'");
        }

        return isPublic;
    }
    private String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
}
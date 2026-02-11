package com.security.core.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.UUID;

@Slf4j
@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String requestId = UUID.randomUUID().toString().substring(0, 8);
        MDC.put("requestId", requestId);

        long startTime = System.currentTimeMillis();

        try {
            // Log initial request (before authentication)
            log.info("Incoming request: method={}, path={}, remoteAddr={}, query={}",
                    request.getMethod(),
                    request.getRequestURI(),
                    request.getRemoteAddr(),
                    request.getQueryString());

            filterChain.doFilter(request, response);

        } finally {
            // Get user info AFTER authentication (JWT filter has run)
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String username = authentication != null && authentication.isAuthenticated()
                    ? authentication.getName()
                    : "anonymous";

            long duration = System.currentTimeMillis() - startTime;

            log.info("Request completed: path={}, status={}, duration={}ms, user={}",
                    request.getRequestURI(),
                    response.getStatus(),
                    duration,
                    username);

            MDC.clear();
        }
    }
}
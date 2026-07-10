package com.isro.urbanheat.security;

public final class SecurityConstants {

    private SecurityConstants() {

    }
    public static final String[] PUBLIC_ENDPOINTS = {
            "/api/auth/**",
            "/swagger-ui/**",
            "/api-docs/**",
            "/v3/api-docs/**",
            "/actuator/health"
    };
}
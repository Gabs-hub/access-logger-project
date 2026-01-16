package com.example.accesslog.security;

import jakarta.servlet.http.HttpServletRequest;

import java.util.Set;

public class HoneypotDetector {

    private static final Set<String> HONEYPOT_PATHS = Set.of(
            "/admin",
            "/login",
            "/wp-admin",
            "/phpmyadmin",
            "/api/login",
            "/config",
            "/.env",
            "/.git",
            "/teste"
    );

    public static boolean isHoneypot(HttpServletRequest request) {
        return HONEYPOT_PATHS.contains(request.getRequestURI());
    }
}
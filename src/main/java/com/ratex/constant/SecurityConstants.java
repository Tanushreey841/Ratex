package com.ratex.constant;

/**
 * Security related constants used throughout the RATE-X application.
 *
 * Centralizes JWT, authentication, authorization,
 * CORS and security configuration constants.
 *
 * @author RATE-X
 * @version 1.0
 */
public final class SecurityConstants {

    private SecurityConstants() {
        throw new IllegalStateException("Utility class");
    }

    /* ==========================================================
     * JWT
     * ========================================================== */

    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String HEADER_STRING = "Authorization";

    public static final String JWT_CLAIM_ROLE = "role";
    public static final String JWT_CLAIM_USERNAME = "username";
    public static final String JWT_CLAIM_EMAIL = "email";

    /**
     * Token validity
     * 24 Hours
     */
    public static final long JWT_EXPIRATION = 1000L * 60 * 60 * 24;

    /**
     * Refresh Token
     * 7 Days
     */
    public static final long REFRESH_TOKEN_EXPIRATION =
            1000L * 60 * 60 * 24 * 7;

    /* ==========================================================
     * Authentication URLs
     * ========================================================== */

    public static final String AUTH_BASE = "/api/auth/**";

    /* ==========================================================
     * Public URLs
     * ========================================================== */

    public static final String[] PUBLIC_URLS = {

            "/api/auth/**",

            "/swagger-ui/**",
            "/swagger-ui.html",

            "/v3/api-docs/**",

            "/actuator/health",

            "/error"
    };

    /* ==========================================================
     * Roles
     * ========================================================== */

    public static final String ROLE_ADMIN = "ROLE_ADMIN";
    public static final String ROLE_USER = "ROLE_USER";

    /* ==========================================================
     * Password
     * ========================================================== */

    public static final int BCRYPT_STRENGTH = 12;

    /* ==========================================================
     * CORS
     * ========================================================== */

    public static final String[] ALLOWED_ORIGINS = {
            "http://localhost:3000",
            "http://localhost:5173"
    };

    public static final String[] ALLOWED_METHODS = {
            "GET",
            "POST",
            "PUT",
            "DELETE",
            "PATCH",
            "OPTIONS"
    };

    public static final String[] ALLOWED_HEADERS = {
            "*"
    };

    public static final boolean ALLOW_CREDENTIALS = true;

    /* ==========================================================
     * Authentication Messages
     * ========================================================== */

    public static final String INVALID_TOKEN =
            "Invalid JWT token.";

    public static final String TOKEN_EXPIRED =
            "JWT token has expired.";

    public static final String TOKEN_MISSING =
            "Authorization token is missing.";

    public static final String ACCESS_DENIED =
            "Access Denied.";

    public static final String AUTHENTICATION_REQUIRED =
            "Authentication Required.";

    /* ==========================================================
     * User Details
     * ========================================================== */

    public static final String ANONYMOUS_USER = "anonymousUser";

    /* ==========================================================
     * Headers
     * ========================================================== */

    public static final String CONTENT_TYPE_JSON =
            "application/json";

    public static final String UTF_8 = "UTF-8";
}
package com.ratex.constant;

/**
 * Contains REST API endpoint constants used across the application.
 */
public final class ApiConstants {

    private ApiConstants() {
        throw new IllegalStateException("Utility class");
    }

    // Base API
    public static final String API_BASE = "/api";

    // Authentication
    public static final String AUTH = API_BASE + "/auth";
    public static final String LOGIN = "/login";
    public static final String REGISTER = "/register";
    public static final String REFRESH = "/refresh";
    public static final String LOGOUT = "/logout";

    // User
    public static final String USERS = API_BASE + "/users";

    // Dashboard
    public static final String DASHBOARD = API_BASE + "/dashboard";

    // Metrics
    public static final String METRICS = API_BASE + "/metrics";

    // Performance
    public static final String PERFORMANCE = API_BASE + "/performance";

    // Algorithm
    public static final String ALGORITHMS = API_BASE + "/algorithms";

    // Simulation
    public static final String SIMULATIONS = API_BASE + "/simulations";

    // Reports
    public static final String REPORTS = API_BASE + "/reports";

    // Alerts
    public static final String ALERTS = API_BASE + "/alerts";

    // Research
    public static final String RESEARCH = API_BASE + "/research";

    // Logs
    public static final String LOGS = API_BASE + "/logs";

    // Settings
    public static final String SETTINGS = API_BASE + "/settings";

    // Health
    public static final String HEALTH = API_BASE + "/health";
}
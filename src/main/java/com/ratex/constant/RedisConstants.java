package com.ratex.constant;

/**
 * Redis related constants used throughout the RATE-X platform.
 *
 * @author RATE-X
 * @version 1.0
 */
public final class RedisConstants {

    private RedisConstants() {
        throw new IllegalStateException("Utility class");
    }

    /* ==========================================================
     * Redis Key Prefixes
     * ========================================================== */

    public static final String RATE_LIMIT_PREFIX = "rate_limit:";
    public static final String TOKEN_BUCKET_PREFIX = "token_bucket:";
    public static final String SLIDING_WINDOW_PREFIX = "sliding_window:";
    public static final String FIXED_WINDOW_PREFIX = "fixed_window:";
    public static final String LEAKY_BUCKET_PREFIX = "leaky_bucket:";

    public static final String USER_PREFIX = "user:";
    public static final String SESSION_PREFIX = "session:";
    public static final String REQUEST_PREFIX = "request:";
    public static final String METRICS_PREFIX = "metrics:";
    public static final String ALERT_PREFIX = "alert:";
    public static final String REPORT_PREFIX = "report:";
    public static final String CACHE_PREFIX = "cache:";
    public static final String SIMULATION_PREFIX = "simulation:";
    public static final String EXPERIMENT_PREFIX = "experiment:";
    public static final String SYSTEM_HEALTH_PREFIX = "system_health:";

    /* ==========================================================
     * Default Expiration Time (Seconds)
     * ========================================================== */

    public static final long DEFAULT_TTL = 300L;
    public static final long SESSION_TTL = 3600L;
    public static final long RATE_LIMIT_TTL = 60L;
    public static final long METRICS_TTL = 120L;
    public static final long CACHE_TTL = 600L;
    public static final long REPORT_TTL = 1800L;

    /* ==========================================================
     * Redis Hash Names
     * ========================================================== */

    public static final String RATE_LIMIT_HASH = "RATE_LIMIT_HASH";
    public static final String METRICS_HASH = "METRICS_HASH";
    public static final String DASHBOARD_HASH = "DASHBOARD_HASH";
    public static final String USER_HASH = "USER_HASH";

    /* ==========================================================
     * Redis Channels (Pub/Sub)
     * ========================================================== */

    public static final String METRICS_CHANNEL = "metrics-channel";
    public static final String ALERT_CHANNEL = "alert-channel";
    public static final String DASHBOARD_CHANNEL = "dashboard-channel";
    public static final String NOTIFICATION_CHANNEL = "notification-channel";

    /* ==========================================================
     * Cache Names
     * ========================================================== */

    public static final String USERS_CACHE = "users";
    public static final String METRICS_CACHE = "metrics";
    public static final String REPORT_CACHE = "reports";
    public static final String ALGORITHM_CACHE = "algorithms";
    public static final String SIMULATION_CACHE = "simulations";

    /* ==========================================================
     * Lock Keys
     * ========================================================== */

    public static final String DISTRIBUTED_LOCK_PREFIX = "lock:";
    public static final String EXPERIMENT_LOCK = "lock:experiment";
    public static final String SIMULATION_LOCK = "lock:simulation";

}
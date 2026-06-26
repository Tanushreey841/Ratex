package com.ratex.constant;

/**
 * Application-wide constants.
 */
public final class ApplicationConstants {

    private ApplicationConstants() {
        throw new IllegalStateException("Utility class");
    }

    /* ==========================
       Application Information
       ========================== */

    public static final String APPLICATION_NAME = "RATE-X";
    public static final String APPLICATION_VERSION = "1.0.0";
    public static final String APPLICATION_DESCRIPTION =
            "Adaptive Intelligent API Rate Limiting and Performance Analytics Platform";

    /* ==========================
       Default Pagination
       ========================== */

    public static final int DEFAULT_PAGE_NUMBER = 0;
    public static final int DEFAULT_PAGE_SIZE = 10;
    public static final int MAX_PAGE_SIZE = 100;

    /* ==========================
       Rate Limiting
       ========================== */

    public static final int DEFAULT_RATE_LIMIT = 100;
    public static final int DEFAULT_TIME_WINDOW_SECONDS = 60;
    public static final int DEFAULT_BURST_CAPACITY = 200;
    public static final int DEFAULT_TOKEN_REFILL_RATE = 10;

    /* ==========================
       Adaptive Engine
       ========================== */

    public static final double LOW_CPU_THRESHOLD = 30.0;
    public static final double MEDIUM_CPU_THRESHOLD = 60.0;
    public static final double HIGH_CPU_THRESHOLD = 85.0;

    public static final double LOW_MEMORY_THRESHOLD = 40.0;
    public static final double MEDIUM_MEMORY_THRESHOLD = 70.0;
    public static final double HIGH_MEMORY_THRESHOLD = 90.0;

    public static final long METRIC_COLLECTION_INTERVAL = 5000L;

    /* ==========================
       Dashboard Refresh
       ========================== */

    public static final long DASHBOARD_REFRESH_INTERVAL = 3000L;

    /* ==========================
       Simulation
       ========================== */

    public static final int DEFAULT_SIMULATION_DURATION = 60;
    public static final int DEFAULT_REQUESTS_PER_SECOND = 100;

    /* ==========================
       Reports
       ========================== */

    public static final String REPORT_DIRECTORY = "reports/";
    public static final String REPORT_DATE_FORMAT = "yyyy-MM-dd_HH-mm-ss";

    /* ==========================
       Date Formats
       ========================== */

    public static final String DATE_FORMAT = "yyyy-MM-dd";
    public static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    /* ==========================
       Cache
       ========================== */

    public static final long DEFAULT_CACHE_TTL = 300L;

    /* ==========================
       Miscellaneous
       ========================== */

    public static final String SYSTEM_USER = "SYSTEM";
    public static final String UNKNOWN = "UNKNOWN";
    public static final String SUCCESS = "SUCCESS";
    public static final String FAILED = "FAILED";
}
package com.ratex.enums;

/**
 * Severity level for system alerts.
 */
public enum AlertLevel {

    INFO("Information"),
    WARNING("Warning"),
    CRITICAL("Critical");

    private final String description;

    AlertLevel(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public boolean isCritical() {
        return this == CRITICAL;
    }
}
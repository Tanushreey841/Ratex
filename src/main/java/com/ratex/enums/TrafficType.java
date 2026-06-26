package com.ratex.enums;

/**
 * Supported traffic generation patterns.
 */
public enum TrafficType {

    CONSTANT("Constant Traffic"),
    BURST("Burst Traffic"),
    RANDOM("Random Traffic"),
    DDOS("DDoS Simulation");

    private final String description;

    TrafficType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}

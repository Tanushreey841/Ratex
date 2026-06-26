package com.ratex.enums;

/**
 * Supported Rate Limiting Algorithms.
 */
public enum AlgorithmType {

    FIXED_WINDOW("Fixed Window"),
    SLIDING_WINDOW("Sliding Window"),
    SLIDING_COUNTER("Sliding Window Counter"),
    TOKEN_BUCKET("Token Bucket"),
    LEAKY_BUCKET("Leaky Bucket"),
    ADAPTIVE("Adaptive Intelligent");

    private final String displayName;

    AlgorithmType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static AlgorithmType fromString(String value) {
        for (AlgorithmType type : values()) {
            if (type.name().equalsIgnoreCase(value)
                    || type.displayName.equalsIgnoreCase(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Invalid Algorithm Type : " + value);
    }
}
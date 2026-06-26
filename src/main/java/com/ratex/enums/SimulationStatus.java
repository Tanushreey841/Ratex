package com.ratex.enums;

/**
 * Status of traffic simulation.
 */
public enum SimulationStatus {

    CREATED,
    RUNNING,
    PAUSED,
    COMPLETED,
    FAILED,
    CANCELLED;

    public boolean isFinished() {
        return this == COMPLETED
                || this == FAILED
                || this == CANCELLED;
    }
}
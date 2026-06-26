package com.ratex.enums;

/**
 * Status of incoming API requests.
 */
public enum RequestStatus {

    ALLOWED,
    BLOCKED,
    REJECTED,
    THROTTLED,
    FAILED;
}
package com.ratex.enums;

/**
 * User roles for authentication and authorization.
 */
public enum UserRole {

    ADMIN,
    DATA_ENGINEER,
    ANALYST,
    RESEARCHER,
    VIEWER;

    public String getAuthority() {
        return "ROLE_" + this.name();
    }

    public boolean isAdmin() {
        return this == ADMIN;
    }
}
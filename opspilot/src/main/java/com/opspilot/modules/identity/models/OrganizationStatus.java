package com.opspilot.modules.identity.models;

import lombok.Getter;

@Getter
public enum OrganizationStatus {
    ACTIVE("ACTIVE"),
    SUSPENDED("SUSPENDED"),
    DELETED("DELETED");

    private final String status;

    OrganizationStatus(String status) {
        this.status = status;
    }
}

package com.opspilot.modules.identity.models;

import com.opspilot.core.StringTransform;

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

    public static OrganizationStatus of(String value) {
        return StringTransform.tranformClassStatus(OrganizationStatus.class, value,
                "Organization invalid valud"
        );
    }
}

package com.opspilot.modules.identity.models;

import java.util.Objects;
import java.util.UUID;

import com.opspilot.core.UuidParser;

public record OrganizationId(UUID value) {
    public OrganizationId {
        Objects.requireNonNull(value, "Organization ID cannot be null");
    }

    public static OrganizationId generate() {
        return new OrganizationId(UUID.randomUUID());
    }

    public static OrganizationId of(UUID value) {
        return new OrganizationId(value);
    }

    public static OrganizationId of(String value) {
        return of(UuidParser.parse(value, "Organization ID"));
    }
}

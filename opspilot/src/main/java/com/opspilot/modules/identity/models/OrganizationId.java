package com.opspilot.modules.identity.models;

import java.util.Objects;
import java.util.UUID;

public record OrganizationId(UUID value) {
    public OrganizationId {
        Objects.requireNonNull(value, "Organization ID cannot be null");
    }

    public static OrganizationId generator() {
        return new OrganizationId(UUID.randomUUID());
    }
 
    public static OrganizationId of(UUID value) {
        return new OrganizationId(value);
    }
}

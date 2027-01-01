package com.opspilot.modules.identity.models;

import java.util.Objects;
import java.util.UUID;

import com.opspilot.core.UuidParser;

public record OrganizationMembershipId(UUID value) {
    public OrganizationMembershipId {
        Objects.requireNonNull(value, "Membership ID cannot be null");
    }

    public static OrganizationMembershipId generate() {
        return new OrganizationMembershipId(UUID.randomUUID());
    }

    public static OrganizationMembershipId of(UUID value) {
        return new OrganizationMembershipId (value);
    }

    public static OrganizationMembershipId of(String value) {
        return of(UuidParser.parse(value, "Membership ID"));
    }
}

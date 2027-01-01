package com.opspilot.modules.identity.models;

import java.util.Objects;
import java.util.UUID;

import com.opspilot.core.UuidParser;

public record MembershipId(UUID value) {
    public MembershipId {
        Objects.requireNonNull(value, "Membership ID cannot be null");
    }

    public static MembershipId generate() {
        return new MembershipId(UUID.randomUUID());
    }

    public static MembershipId of(UUID value) {
        return new MembershipId(value);
    }

    public static MembershipId of(String value) {
        return of(UuidParser.parse(value, "Membership ID"));
    }
}

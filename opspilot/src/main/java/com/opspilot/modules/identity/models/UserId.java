package com.opspilot.modules.identity.models;

import java.util.Objects;
import java.util.UUID;

import com.opspilot.core.UuidParser;

public record UserId(UUID value) {
    public UserId {
        Objects.requireNonNull(value, "User ID cannot be null");
    }

    public static UserId generate() {
        return new UserId(UUID.randomUUID());
    }

    public static UserId of(UUID value) {
        return new UserId(value);
    }

    public static UserId of(String value) {
        return of(UuidParser.parse(value, "User ID"));
    }
}

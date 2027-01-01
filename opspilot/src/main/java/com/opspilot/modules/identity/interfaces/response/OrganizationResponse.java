package com.opspilot.modules.identity.interfaces.response;

import java.time.Instant;
import java.util.UUID;

public record OrganizationResponse(
    UUID id,
    String slug,
    String name,
    String description,
    String status,
    Instant createdAt,
    Instant updatedAt
) {
}
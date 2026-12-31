package com.opspilot.modules.identity.command;

import java.util.UUID;

public record UpdateOrganizationCommand(
    UUID id,
    String name,
    String description
) {
}
package com.opspilot.modules.identity.command;

public record CreateOrganizationCommand(
    String name,
    String slug,
    String description
) {
}

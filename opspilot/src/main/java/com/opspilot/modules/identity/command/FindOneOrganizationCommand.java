package com.opspilot.modules.identity.command;

public record FindOneOrganizationCommand(
    String id,
    String slug
) {
    
}

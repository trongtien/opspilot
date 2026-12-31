package com.opspilot.modules.identity.command;

import java.util.UUID;

public record ChangeStatusOrganizationCommand(
    UUID id,
    String status
) {
}
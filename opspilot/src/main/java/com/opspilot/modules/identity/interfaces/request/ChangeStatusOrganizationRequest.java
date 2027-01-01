package com.opspilot.modules.identity.interfaces.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ChangeStatusOrganizationRequest(
    @NotBlank(message = "Organization status is required")
    @Size(max = 255, message = "Status must not exceed 255 characters")
    String status
) {
}

package com.opspilot.modules.identity.interfaces.request;

import com.opspilot.modules.identity.models.OrganizationStatus;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Change status organization request")
public record ChangeStatusOrganizationRequest(
    @Schema(
        description = "Organization status",
        requiredMode = Schema.RequiredMode.REQUIRED, 
        example = "ACTIVE",
        implementation = OrganizationStatus.class
    )
    @NotBlank(message = "Organization status is required")
    @Size(max = 255, message = "Status must not exceed 255 characters")
    String status
) {
}

package com.opspilot.modules.identity.interfaces.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Update organization request")
public record UpdateOrganizationRequest(
    @Schema(
        description = "Organization name",
        example = "Acme Corporation",
        requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "Organization name is required")
    @Size(max = 255, message = "Name must not exceed 255 characters")
    String name,

    @Schema(
        description = "Organization description",
        example = "Enterprise organization"
    )
    @Size(max = 2000, message = "Description must not exceed 2000 characters")
    String description
) {
}

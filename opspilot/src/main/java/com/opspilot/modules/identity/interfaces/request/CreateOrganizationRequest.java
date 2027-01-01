package com.opspilot.modules.identity.interfaces.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Schema(description = "Create organization request")
public record CreateOrganizationRequest(
        @Schema(
            description = "Organization name",
            example = "Acme Corporation",
            requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "Organization name is required")
        @Size(max = 255, message = "Name must not exceed 255 characters")
        String name,

        @Schema(
            description = "Unique organization slug",
            example = "acme-corporation",
            requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "Organization slug is required")
        @Size(max = 100, message = "Slug must not exceed 100 characters")
        @Pattern(
                regexp = "^[a-z0-9]+(-[a-z0-9]+)*$",
                message = "Slug must contain lowercase letters, numbers and hyphens only"
        )
        String slug,

        @Schema(
            description = "Organization description",
            example = "Enterprise organization"
        )
        @Size(max = 2000, message = "Description must not exceed 2000 characters")
        String description
) {
}

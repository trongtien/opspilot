package com.opspilot.modules.identity.command;

import java.util.UUID;

import com.opspilot.core.BusinessException;
import com.opspilot.core.ErrorCodeEnum;
import com.opspilot.core.StringTransform;
import com.opspilot.modules.identity.models.OrganizationId;
import com.opspilot.modules.identity.models.OrganizationSlug;

public record FindOneOrganizationCommand(
    String id,
    String slug
) {
    public boolean isWithId() {
        return id != null && StringTransform.notString(slug);
    }

    public boolean isWithSlug() {
        return slug != null && StringTransform.notString(id);
    }

    public void validate() {
        if(StringTransform.notString(id) && StringTransform.notString(slug)) {
            throw new BusinessException(ErrorCodeEnum.BAD_REQUEST, "Field id and slug empty null");
        }
    }

    public OrganizationId tranformOrganizationId() {
        return new OrganizationId(UUID.fromString(id));
    }

    public OrganizationSlug tranformOrganizationSlug() {
        return new OrganizationSlug(slug);
    }
}

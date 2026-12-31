package com.opspilot.modules.identity.models;

import java.util.Objects;
import java.util.UUID;

import com.opspilot.core.BusinessException;
import com.opspilot.core.ErrorCodeEnum;

public record OrganizationId(UUID value) {
    public OrganizationId {
        Objects.requireNonNull(value, "Organization ID cannot be null");
    }

    public static OrganizationId generator() {
        return new OrganizationId(UUID.randomUUID());
    }

    public static OrganizationId of(String value) {
        try {
            UUID uuidConvert = UUID.fromString(value);
            return new OrganizationId(uuidConvert); 
        } catch (Exception e) {
            throw new BusinessException(ErrorCodeEnum.INTERNAL, null, e.getCause());
        }
    }

    public static OrganizationId of(UUID value) {
        return new OrganizationId(value);
    }
}

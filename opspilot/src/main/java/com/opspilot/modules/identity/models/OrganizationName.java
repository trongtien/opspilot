package com.opspilot.modules.identity.models;

import java.util.Objects;

import com.opspilot.core.BusinessException;
import com.opspilot.core.ErrorCodeEnum;

public record OrganizationName(String value) {
    public OrganizationName {
        Objects.requireNonNull(value, "Organization name cannot be null");
        value = value.trim();

        if (value.isBlank()) {
            throw new BusinessException(
                ErrorCodeEnum.BAD_REQUEST, 
                 "Organization name cannot be blank"
            );
        }

        if (value.length() > 255) {
            throw new BusinessException(
                ErrorCodeEnum.BAD_REQUEST, 
               "Organization name cannot exceed 255 characters"
            );
        }
    }

    public static OrganizationName of(String value) {
        return new OrganizationName(value);
    }
}

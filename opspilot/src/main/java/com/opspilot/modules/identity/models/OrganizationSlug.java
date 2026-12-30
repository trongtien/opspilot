package com.opspilot.modules.identity.models;

import java.util.Objects;
import java.util.regex.Pattern;

import com.opspilot.core.BusinessException;
import com.opspilot.core.ErrorCodeEnum;

public record OrganizationSlug(String value) {
    private static final Pattern FORMAT =
        Pattern.compile("^[a-z0-9]+(-[a-z0-9]+)*$");

    public OrganizationSlug {
        Objects.requireNonNull(value, "Organization slug cannot be null");
        
        value = value.trim();

        if (value.isBlank()) {
            throw new BusinessException(
                ErrorCodeEnum.BAD_REQUEST, 
                "Organization slug cannot be blank"
            );
        }

        if (value.length() > 100) {
            throw new BusinessException(
                ErrorCodeEnum.BAD_REQUEST, 
                "Organization slug cannot exceed 100 characters"
            );
        }

        if (!FORMAT.matcher(value).matches()) {
             throw new BusinessException(
                ErrorCodeEnum.BAD_REQUEST, "Organization slug format is invalid"
            );
        }
    }

    public static OrganizationSlug of(String value) {
        return new OrganizationSlug(value);
    }
} 

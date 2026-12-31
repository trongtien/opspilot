package com.opspilot.modules.identity.models;

import java.util.EnumSet;

import com.opspilot.core.BusinessException;
import com.opspilot.core.ErrorCodeEnum;
import com.opspilot.core.StringTransform;

import lombok.Getter;

@Getter
public enum OrganizationStatus {
    ACTIVE("ACTIVE"),
    SUSPENDED("SUSPENDED"),
    DELETED("DELETED");

    private final String status;

    OrganizationStatus(String status) {
        this.status = status;
    }

    public static OrganizationStatus of(String value) {
        if(StringTransform.notString(value)) {
            throw new BusinessException(
                ErrorCodeEnum.BAD_REQUEST,
                "Organization invalid valud"
            );
        }

        var valueTrim = value.trim().toUpperCase();
        return EnumSet.allOf(OrganizationStatus.class)
            .stream()
            .filter(s -> s.status.equals(valueTrim))
            .findFirst()
            .orElseThrow(() ->  new BusinessException(
                ErrorCodeEnum.BAD_REQUEST,
                "Organization invalid valud"
                )
            );
    }


    static BusinessException assertInvalidValue() {
        return new BusinessException(
                ErrorCodeEnum.BAD_REQUEST,
                "Organization invalid valud"
            );
    }
}

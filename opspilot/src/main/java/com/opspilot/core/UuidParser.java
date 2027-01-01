package com.opspilot.core;

import java.util.UUID;

public final class UuidParser {
    private UuidParser() {
    }

    public static UUID parse(String value, String fieldName) {
        if (StringTransform.notString(value)) {
            throw new BusinessException(ErrorCodeEnum.BAD_REQUEST, fieldName + " is required");
        }

        try {
            return UUID.fromString(value.trim());
        } catch (IllegalArgumentException e) {
            throw new BusinessException(ErrorCodeEnum.BAD_REQUEST, fieldName + " is invalid", e);
        }
    }
}

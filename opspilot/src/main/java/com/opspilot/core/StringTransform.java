package com.opspilot.core;

import java.util.EnumSet;
import java.util.Locale;

public class StringTransform {
    public static String toNullString(String value) {
        if (value == null) {
            return null;
        }

        String normalized = value.trim();
        return normalized.isEmpty() ? null : normalized;
    }

    public static boolean notString(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static <T extends Enum<T>> T tranformClassStatus(Class<T> classEnum, String enumValue, String messageInvalid) {
        if (notString(enumValue)) {
            throw new BusinessException(ErrorCodeEnum.BAD_REQUEST, messageInvalid);
        }

        var valueTrim = enumValue.trim().toUpperCase(Locale.ROOT);
        return EnumSet.allOf(classEnum)
            .stream()
            .filter(s -> s.name().equals(valueTrim))
            .findFirst()
            .orElseThrow(() -> new BusinessException(ErrorCodeEnum.BAD_REQUEST, messageInvalid));
    }
}

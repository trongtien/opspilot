package com.opspilot.core;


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
}

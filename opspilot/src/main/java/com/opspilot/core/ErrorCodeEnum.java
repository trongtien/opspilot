package com.opspilot.core;

import org.springframework.http.HttpStatus;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ErrorCodeEnum {
    SUCCESS("CODE_SUCCESS", HttpStatus.OK, "Success"),
    BAD_REQUEST("CODE_BAD_REQUEST", HttpStatus.BAD_REQUEST, "Bad request"),
    VALIDATION("CODE_VALIDATE_FIELD", HttpStatus.BAD_REQUEST, "Validation failed"),
    NOT_FOUND("CODE_NOT_FOUND", HttpStatus.NOT_FOUND, "Not found"),
    INTERNAL("CODE_SERVER_ERROR", HttpStatus.INTERNAL_SERVER_ERROR, "Internal server error"),
    RATE_LIMIT("CODE_RATE_LIMIT", HttpStatus.LOCKED, "Limit request"),
    UNAUTHORIZED("CODE_UNAUTHORIZED", HttpStatus.UNAUTHORIZED, "Unauthorized");
    
    private final String code;
    private final HttpStatus status;
    private final String defaultMessage;


    public static String messageValueOf(String message, ErrorCodeEnum code) {
        if(message != null && !message.isBlank()) {
            return message;
        }

        return code.defaultMessage;
    }

    public int getStatusValue() {
        return status.value();
    }
}

package com.opspilot.exceptions;

import com.opspilot.core.ErrorCodeEnum;

import lombok.Getter;


@Getter
public class BusinessException extends RuntimeException {
    private final ErrorCodeEnum errorCode;

    public BusinessException(ErrorCodeEnum errorCode) {
        this(errorCode, null, null);
    }

    public BusinessException(ErrorCodeEnum errorCode, String message) {
        super(ErrorCodeEnum.messageValueOf(message, errorCode));
        this.errorCode = errorCode;
    }

    public BusinessException(ErrorCodeEnum errorCode, String message, Throwable cause) {
        super(ErrorCodeEnum.messageValueOf(message, errorCode), cause);
        this.errorCode = errorCode;
    }
}

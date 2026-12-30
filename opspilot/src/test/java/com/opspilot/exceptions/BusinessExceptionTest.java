package com.opspilot.exceptions;
import org.junit.jupiter.api.Test;

import com.opspilot.core.ErrorCodeEnum;
import com.opspilot.exceptions.BusinessException;

import static org.assertj.core.api.Assertions.assertThat;

class BusinessExceptionTest {
    @Test
    void storesStatusCodeAndMessagePerInstance() {
        BusinessException badRequest = new BusinessException(ErrorCodeEnum.BAD_REQUEST);
        BusinessException notFound = new BusinessException(ErrorCodeEnum.NOT_FOUND, "Resource not found");

        assertThat(badRequest.getErrorCode().getStatus()).isEqualTo(ErrorCodeEnum.BAD_REQUEST.getStatus());
        assertThat(badRequest.getMessage()).isEqualTo("Bad request");
        assertThat(notFound.getErrorCode().getStatus()).isEqualTo(ErrorCodeEnum.NOT_FOUND.getStatus());
        assertThat(notFound.getMessage()).isEqualTo("Resource not found");
    }
}
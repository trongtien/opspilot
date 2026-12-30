package com.opspilot.filters;

import org.junit.jupiter.api.Test;

import com.opspilot.core.BusinessException;
import com.opspilot.core.ErrorCodeEnum;
import com.opspilot.core.GlobalExceptionHandler;

import static org.assertj.core.api.Assertions.assertThat;

class GlobalExceptionHandlerTest {
    @Test
    void returnsBusinessNotFoundMessageInMeta() {
        var response = new GlobalExceptionHandler()
                .handlerBusinessException(new BusinessException(ErrorCodeEnum.NOT_FOUND, "Account not found"));

        assertThat(response.getStatusCode().value()).isEqualTo(404);
        var meta = response.getBody().getMeta();
        assertThat(meta.getCode()).isEqualTo("CODE_NOT_FOUND");
        assertThat(meta.getMessage()).isEqualTo("Account not found");
        assertThat(meta.getError()).isNull();
    }
}

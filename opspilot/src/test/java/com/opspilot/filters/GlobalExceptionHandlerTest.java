package com.opspilot.filters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

import com.opspilot.core.BusinessException;
import com.opspilot.core.ErrorCodeEnum;
import com.opspilot.core.GlobalExceptionHandler;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(OutputCaptureExtension.class)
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

    @Test
    void returnsInternalErrorAndLogsUnknownException(CapturedOutput output) {
        var response = new GlobalExceptionHandler()
                .handleException(new IllegalStateException("database down"));

        assertThat(response.getStatusCode().value()).isEqualTo(500);
        assertThat(response.getBody().getMeta().getCode()).isEqualTo("CODE_SERVER_ERROR");
        assertThat(output).contains("IllegalStateException: database down", "\tat ");
    }
}

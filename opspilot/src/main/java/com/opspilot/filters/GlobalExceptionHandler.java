package com.opspilot.filters;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import com.opspilot.core.ApiResponses;
import com.opspilot.core.ErrorCodeEnum;
import com.opspilot.core.ResponseDTO;
import com.opspilot.exceptions.BusinessException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ResponseDTO<?>> handlerBusinessException(BusinessException ex) {
        return assertExceptionResponse(ex);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseDTO<?>> handlerValidationException(MethodArgumentNotValidException ex) {
        return assertExceptionResponse(ex);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ResponseDTO<?>> handleNotFoundException(NoResourceFoundException ex) {
        log.warn("Router not found", ex.getMessage());
        return assertExceptionResponse(ex);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseDTO<?>> handleException(
            Exception ex) {

        log.error("Unexpected system error", ex.getMessage());
        log.error("-->", ex.getClass());
        log.error("-->", ex.getCause());
        log.error("-->", ex.getStackTrace().toString());
        return assertExceptionResponse(ex);
    }

    private ResponseEntity<ResponseDTO<?>> assertExceptionResponse(Throwable exception) {
         if(exception instanceof BusinessException businessException) {
            ResponseDTO<?> payload  = switch (businessException.getErrorCode()) {
                    case BAD_REQUEST -> ApiResponses.BadRequest(businessException.getMessage());
                    case INTERNAL -> ApiResponses.InternalServerError(null);
                    case NOT_FOUND -> ApiResponses.NotFound(businessException.getMessage());
                    case VALIDATION -> ApiResponses.BadRequest(null);
                    default -> ApiResponses.InternalServerError(null);
                };

            return ResponseEntity
                .status(businessException.getErrorCode().getStatusValue())
                .body(payload);
        }

        if(exception instanceof MethodArgumentNotValidException methodException) {
            return ResponseEntity
                .status(ErrorCodeEnum.BAD_REQUEST.getStatusValue())
                .body(ApiResponses.AssertValidateRequest(methodException));
        }
        
        if(exception instanceof NoResourceFoundException) {
            return ResponseEntity
                .status(ErrorCodeEnum.NOT_FOUND.getStatusValue())
                .body(ApiResponses.NotFound(null));
        }

        return ResponseEntity
                .status(ErrorCodeEnum.INTERNAL.getStatusValue())
                .body(ApiResponses.InternalServerError(null));
    }
}

package com.opspilot.core;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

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

        this.printLogException(ex);
        return assertExceptionResponse(ex);
    }

    private ResponseEntity<ResponseDTO<?>> assertExceptionResponse(Throwable exception) {
         if(exception instanceof BusinessException businessException) {
            ResponseDTO<?> payload  = switch (businessException.getErrorCode()) {
                    case BAD_REQUEST -> ApiResponses.BadRequest(businessException.getMessage());
                    case NOT_FOUND -> ApiResponses.NotFound(businessException.getMessage());
                    case VALIDATION -> ApiResponses.BadRequest(null);
                    case RATE_LIMIT -> ApiResponses.RateLimit();
                    case UNAUTHORIZED -> {
                        this.printLogException(businessException);
                        yield ApiResponses.Unauthorized();
                    }
                    default -> {
                      this.printLogException(businessException);
                      yield ApiResponses.InternalServerError(null);
                    }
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

        this.printLogException(exception);

        return ResponseEntity
                .status(ErrorCodeEnum.UNAUTHORIZED.getStatusValue())
                .body(ApiResponses.Unauthorized());
    }

    private void printLogException(Throwable exception) {
        log.error("Unexpected system error", exception.getMessage());
        log.error("-->", exception.getClass());
        log.error("-->", exception.getCause());
        log.error("-->", exception.getStackTrace().toString());
    }
}

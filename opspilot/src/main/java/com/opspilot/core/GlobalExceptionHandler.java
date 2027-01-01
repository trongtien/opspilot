package com.opspilot.core;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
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
        log.warn("Router not found: {}", ex.getMessage());
        return assertExceptionResponse(ex);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ResponseDTO<?>> handleTypeMismatchException(MethodArgumentTypeMismatchException ex) {
        return badRequest(ex.getName() + " is invalid");
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ResponseDTO<?>> handleNotReadableException(HttpMessageNotReadableException ex) {
        return badRequest("Request body is invalid");
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ResponseDTO<?>> handleException(
            Exception ex) {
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
                .status(ErrorCodeEnum.INTERNAL.getStatusValue())
                .body(ApiResponses.InternalServerError(null));
    }

    private ResponseEntity<ResponseDTO<?>> badRequest(String message) {
        return ResponseEntity
                .status(ErrorCodeEnum.BAD_REQUEST.getStatusValue())
                .body(ApiResponses.BadRequest(message));
    }

    private void printLogException(Throwable exception) {
        log.error("Unexpected system error", exception);
    }
}

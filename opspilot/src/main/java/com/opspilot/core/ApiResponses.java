package com.opspilot.core;

import java.util.stream.Collectors;

import org.springframework.web.bind.MethodArgumentNotValidException;

public class ApiResponses {

    public static ResponseDTO<?> Ok(Object data) {
        var meta = new MetadataDTO(null, ErrorCodeEnum.SUCCESS);
        return  ResponseDTO.builder().data(data).meta(meta).build(); 
    }
    public static ResponseDTO<?> Ok(Object data, String message) {
        var meta = new MetadataDTO(message, ErrorCodeEnum.SUCCESS);
        return  ResponseDTO.builder().data(data).meta(meta).build(); 
    }
        
    public static ResponseDTO<?> BadRequest(String message) {
        var meta = new MetadataDTO(message, ErrorCodeEnum.BAD_REQUEST);
        return  ResponseDTO.builder().data(null).meta(meta).build(); 
    }

    public static ResponseDTO<?> ValidateFieldError(String error) {
        var meta = new MetadataDTO(null, ErrorCodeEnum.VALIDATION, error);
        return ResponseDTO.builder().data(null).meta(meta).build(); 
    }

    public static ResponseDTO<?> NotFound(String message) {
        var meta = new MetadataDTO(message, ErrorCodeEnum.NOT_FOUND);

        return ResponseDTO.builder().data(null).meta(meta).build(); 
    }

    public static ResponseDTO<?> RateLimit() {
        var meta = new MetadataDTO(null, ErrorCodeEnum.RATE_LIMIT);

        return ResponseDTO.builder().data(null).meta(meta).build(); 
    }

    public static ResponseDTO<?> Unauthorized() {
        var meta = new MetadataDTO(null, ErrorCodeEnum.UNAUTHORIZED);

        return ResponseDTO.builder().data(null).meta(meta).build(); 
    }

    public static ResponseDTO<?> InternalServerError(String error) {
        var meta = new MetadataDTO(null, ErrorCodeEnum.INTERNAL, error);
        return ResponseDTO.builder().data(null).meta(meta).build(); 
    }
    
    public static ResponseDTO<?> AssertValidateRequest(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(error ->
                error.getField() + ": " + error.getDefaultMessage()
            )
            .collect(Collectors.joining(", "));

        return ValidateFieldError(message);
    }
}

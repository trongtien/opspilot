package com.opspilot.core;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MetadataDTO {
    private int status;
    private String code;
    private Integer page;
    private Integer limit;
    private String message;
    private String  error;    

    public MetadataDTO(String message, ErrorCodeEnum errorCode) {
        this(message, errorCode, null);
    } 

    public MetadataDTO(String message, ErrorCodeEnum errorCode, String error) {
        this.message = ErrorCodeEnum.messageValueOf(message, errorCode);
        this.status = errorCode.getStatus().value();
        this.code = errorCode.getCode();
        this.error = error;
    }

    public static MetadataDTO success() {
        return new MetadataDTO(null, ErrorCodeEnum.SUCCESS);
    } 
}
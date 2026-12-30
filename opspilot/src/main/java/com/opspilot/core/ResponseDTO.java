package com.opspilot.core;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResponseDTO<TObject> {
    @JsonProperty("data")
    private TObject data;
    
    @JsonProperty("meta")
    private MetadataDTO meta;
}

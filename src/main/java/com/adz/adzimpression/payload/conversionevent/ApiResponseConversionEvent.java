package com.adz.adzimpression.payload.conversionevent;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseConversionEvent {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private ConversionEventData conversionEventData;
    @JsonProperty("message")
    private String message;
}

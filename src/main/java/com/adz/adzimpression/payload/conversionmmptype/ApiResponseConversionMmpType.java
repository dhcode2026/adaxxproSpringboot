package com.adz.adzimpression.payload.conversionmmptype;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseConversionMmpType {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private ConversionMmpTypeData conversionMmpTypeData;
    @JsonProperty("message")
    private String message;
}

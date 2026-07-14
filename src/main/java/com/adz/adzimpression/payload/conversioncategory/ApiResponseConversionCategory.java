package com.adz.adzimpression.payload.conversioncategory;

import com.adz.adzimpression.payload.conversion.ConversionData;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseConversionCategory {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private ConversionCategoryData conversionCategoryData;
    @JsonProperty("message")
    private String message;
}

package com.adz.adzimpression.payload.macro;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ApiResponseMacro {
    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private MacroData macroData;
    @JsonProperty("message")
    private String message;

}

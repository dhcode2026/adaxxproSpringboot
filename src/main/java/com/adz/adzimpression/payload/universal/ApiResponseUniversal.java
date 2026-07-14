package com.adz.adzimpression.payload.universal;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseUniversal implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private UniversalData universalData;
    @JsonProperty("message")
    private String message;

}

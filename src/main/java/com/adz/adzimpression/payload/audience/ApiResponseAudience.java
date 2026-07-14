package com.adz.adzimpression.payload.audience;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseAudience implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private AudienceData audienceData;
    @JsonProperty("message")
    private String message;
}

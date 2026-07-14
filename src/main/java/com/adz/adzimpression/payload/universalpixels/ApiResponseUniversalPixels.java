package com.adz.adzimpression.payload.universalpixels;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseUniversalPixels implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private UniversalPixelsData universalPixelsData;
    @JsonProperty("message")
    private String message;
}

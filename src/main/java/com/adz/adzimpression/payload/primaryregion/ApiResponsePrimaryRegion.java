package com.adz.adzimpression.payload.primaryregion;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponsePrimaryRegion implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private PrimaryRegionData primaryRegionData;
    @JsonProperty("message")
    private String message;
}

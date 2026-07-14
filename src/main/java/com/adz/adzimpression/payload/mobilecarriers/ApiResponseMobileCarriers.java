package com.adz.adzimpression.payload.mobilecarriers;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseMobileCarriers implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private MobileCarriersData mobileCarriersData;
    @JsonProperty("message")
    private String message;
}

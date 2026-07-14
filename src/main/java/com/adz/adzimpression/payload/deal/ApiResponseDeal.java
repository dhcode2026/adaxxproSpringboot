package com.adz.adzimpression.payload.deal;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseDeal implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private DealData dealData;
    @JsonProperty("message")
    private String message;
}

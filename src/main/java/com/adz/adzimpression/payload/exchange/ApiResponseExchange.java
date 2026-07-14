package com.adz.adzimpression.payload.exchange;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseExchange implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private ExchangeData exchangeData;
    @JsonProperty("message")
    private String message;
}

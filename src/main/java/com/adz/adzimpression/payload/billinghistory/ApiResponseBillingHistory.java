package com.adz.adzimpression.payload.billinghistory;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApiResponseBillingHistory {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private BillingHistoryData billingHistoryData;
    @JsonProperty("message")
    private String message;
}

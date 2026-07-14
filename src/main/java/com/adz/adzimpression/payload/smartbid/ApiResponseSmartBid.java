package com.adz.adzimpression.payload.smartbid;

import com.adz.adzimpression.payload.simplebid.SimpleBidData;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseSmartBid implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private SmartBidData smartBidData;
    @JsonProperty("message")
    private String message;
}

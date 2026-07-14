package com.adz.adzimpression.payload.kibanatotalbiddata;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseKibanaTotalBidData {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private KibanaTotalBidDataData kibanaTotalBidDataData;
    @JsonProperty("message")
    private String message;
}

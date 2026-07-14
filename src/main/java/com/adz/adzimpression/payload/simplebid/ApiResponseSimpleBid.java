package com.adz.adzimpression.payload.simplebid;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseSimpleBid implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private SimpleBidData simpleBidData;
    @JsonProperty("message")
    private String message;
}

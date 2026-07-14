package com.adz.adzimpression.payload.creativeattributes;
import com.adz.adzimpression.payload.mobilecarriers.MobileCarriersData;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseCreativeAttribute implements Serializable  {
    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private CreativeAttributeData creativeAttributeData;
    @JsonProperty("message")
    private String message;
    
}

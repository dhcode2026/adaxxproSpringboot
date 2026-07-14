package com.adz.adzimpression.payload.brand.brandinfo;

import com.adz.adzimpression.payload.brand.BrandData;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseBrandInfo implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private BrandInfoData brandInfoData;
    @JsonProperty("message")
    private String message;
}

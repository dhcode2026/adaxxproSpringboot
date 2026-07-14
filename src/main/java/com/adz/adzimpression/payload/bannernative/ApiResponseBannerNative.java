package com.adz.adzimpression.payload.bannernative;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseBannerNative implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private BannerNativeData bannerNativeData;
    @JsonProperty("message")
    private String message;
}

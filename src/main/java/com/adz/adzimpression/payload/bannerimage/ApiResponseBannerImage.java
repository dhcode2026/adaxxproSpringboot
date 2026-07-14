package com.adz.adzimpression.payload.bannerimage;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseBannerImage implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private BannerImageData bannerImageData;
    @JsonProperty("message")
    private String message;
}

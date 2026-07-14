package com.adz.adzimpression.payload.banners;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseBanners implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private BannersData bannersData;
    @JsonProperty("message")
    private String message;
}

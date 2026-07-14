package com.adz.adzimpression.payload.bannervideos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseBannerVideos implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private BannerVideosData bannerVideosData;
    @JsonProperty("message")
    private String message;
}

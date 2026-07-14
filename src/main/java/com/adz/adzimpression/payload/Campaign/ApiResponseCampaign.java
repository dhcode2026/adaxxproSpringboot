package com.adz.adzimpression.payload.Campaign;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseCampaign implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private CampaignData campaignData;
    @JsonProperty("message")
    private String message;
}

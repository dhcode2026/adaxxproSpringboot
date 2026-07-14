package com.adz.adzimpression.payload.linkedcampaigndetails;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseLinkedCampaignDetails {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private LinkedCampaignDetailsData linkedCampaignDetailsData;
    @JsonProperty("message")
    private String message;
}

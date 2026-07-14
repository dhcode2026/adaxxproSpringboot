package com.adz.adzimpression.payload.kibanacampaigndomain;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseKibanaCampaignDomain {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private KibanaCampaignDomainData kibanaCampaignDomainData;
    @JsonProperty("message")
    private String message;
}

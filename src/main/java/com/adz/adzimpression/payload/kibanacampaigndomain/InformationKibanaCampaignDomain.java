package com.adz.adzimpression.payload.kibanacampaigndomain;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class InformationKibanaCampaignDomain {

    private Long kibanaCampaignDomainId;
    private Long totalClicks;
    private Long totalImpression;
    private Double avgCpmBid;
    private String domain;
    private String exchange;
    
    private String campaignDomainDate;
	private BigDecimal ctr;
}

package com.adz.adzimpression.payload.kibanacampaigndomain;

import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InformationKibanaCampaignDomain implements Serializable {

    private Long kibanaCampaignDomainId;
    private Long totalClicks;
    private Long totalImpression;
    private Double avgCpmBid;
    private String domain;
    private String exchange;
    
    private String campaignDomainDate;
	private BigDecimal ctr;
}

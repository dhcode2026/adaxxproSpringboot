package com.adz.adzimpression.payload.kibanacampaigndomain;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Date;

@Data
@AllArgsConstructor
public class ApiRequestKibanaCampaignDomain {

    private Long campaignId;
    private Date startDate;
    private Date endDate;
}

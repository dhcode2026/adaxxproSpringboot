package com.adz.adzimpression.service.kibanacampaigndomain;

import com.adz.adzimpression.payload.kibanacampaigndomain.ApiRequestKibanaCampaignDomain;
import com.adz.adzimpression.payload.kibanacampaigndomain.ApiResponseKibanaCampaignDomain;
import jakarta.servlet.http.HttpServletRequest;

public interface KibanaCampaignDomainService {
    ApiResponseKibanaCampaignDomain getAllKibanaCampaignDomain(ApiRequestKibanaCampaignDomain apiRequestKibanaCampaignDomain, HttpServletRequest request);
}

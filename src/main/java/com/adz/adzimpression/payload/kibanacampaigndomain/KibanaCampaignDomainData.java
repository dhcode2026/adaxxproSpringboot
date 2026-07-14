package com.adz.adzimpression.payload.kibanacampaigndomain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class KibanaCampaignDomainData {

    private List<InformationKibanaCampaignDomain> informationKibanaCampaignDomains;
}

package com.adz.adzimpression.payload.kibanacampaigndomain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.io.Serializable;
import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class KibanaCampaignDomainData implements Serializable {

    private List<InformationKibanaCampaignDomain> content;
    private Pagination pagination;

}

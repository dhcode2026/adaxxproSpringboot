package com.adz.adzimpression.payload.linktocampaign;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestLinkToCampaign {

    private List<Long> campaignIds;
    private List<Long> creatives;
}

package com.adz.adzimpression.payload.linkedcampaigndetails;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LinkedCampaignDetailsData {

    private List<LinkedCampaignDetails> linkedCampaignDetails;
}

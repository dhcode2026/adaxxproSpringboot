package com.adz.adzimpression.payload.Campaign;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CampaignData implements Serializable {

    private List<InformationCampaign>  informationCampaigns;
}

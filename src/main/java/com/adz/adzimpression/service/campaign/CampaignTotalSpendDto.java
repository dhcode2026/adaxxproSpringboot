package com.adz.adzimpression.service.campaign;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CampaignTotalSpendDto {

    private Long campaignId;
    private Double totalHourlyCost;


}

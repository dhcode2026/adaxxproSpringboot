package com.adz.adzimpression.service.campaign;

import com.adz.adzimpression.model.CampaignTotalSpend;
import com.adz.adzimpression.repository.CampaignRepository;
import com.adz.adzimpression.repository.CampaignTotalSpendRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CampaignTotalSpendSeduler {

    @Autowired
    CampaignTotalSpendRepository campaignTotalSpendRepository;
    @Autowired
    CampaignRepository campaignRepository;

    @Async
    @Scheduled(fixedRateString = "PT1h")
    public void callExternalApi() {
        List<CampaignTotalSpendDto> campaignTotalSpendDto = campaignTotalSpendRepository.findAllCampaign();

        for (CampaignTotalSpendDto spend : campaignTotalSpendDto) {


            Long campaignId = spend.getCampaignId();
            Double hourlyCost = spend.getTotalHourlyCost();

            campaignRepository.updateTotalSpend(
                    campaignId,
                    hourlyCost
            );

            System.out.println("Campaign ID: " + campaignId);
            System.out.println("Hourly Cost: " + hourlyCost);
        }

    }

}

package com.adz.adzimpression.service.impressionctr;

import com.adz.adzimpression.payload.impressionctr.*;
import com.adz.adzimpression.repository.ImpressionCtrRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ImpressionCtrServiceImpl implements ImpressionCtrService {

    private final ImpressionCtrRepository impressionCtrRepository;

    @Override
    public List<ImpressionCtrResponse> impressionctr(ImpCtrRequestDashboard request) {

        List<ImpressionCtrData> exchangeWiseData = impressionCtrRepository.findExchangeWiseImpressionCtr(
                request.getStartDate(),
                request.getEndDate()
        );

        List<ImpressionCtrExchange> exchangeList = new ArrayList<>();

        for (ImpressionCtrData exchangeData : exchangeWiseData) {
            String exchangeName = exchangeData.getExchange();
            if (exchangeName == null) continue;

            List<ImpressionCtrData> countryWiseData = impressionCtrRepository.findCountryWiseImpressionCtr(
                    request.getStartDate(),
                    request.getEndDate(),
                    exchangeName
            );

            List<ImpressionCtrCountry> countryList = new ArrayList<>();

            for (ImpressionCtrData cData : countryWiseData) {
                String country = cData.getCountry();
                if (country == null) continue;

                List<ImpressionCtrData> campaignWiseData = impressionCtrRepository.findCampaignWiseImpressionCtr(
                        request.getStartDate(),
                        request.getEndDate(),
                        exchangeName,
                        country
                );

                List<ImpressionCtrCampaign> campaignList = new ArrayList<>();

                for (ImpressionCtrData campData : campaignWiseData) {
                    Long campaignId = campData.getCampaign_id();
                    if (campaignId == null) continue;

                    List<ImpressionCtrData> adsWiseData = impressionCtrRepository.findAdsWiseImpressionCtr(
                            request.getStartDate(),
                            request.getEndDate(),
                            exchangeName,
                            country,
                            campaignId
                    );

                    List<ImpressionCtrAd> adsList = adsWiseData.stream().map(adData -> {
                        long adImpressions = adData.getTotal_win() != null ? adData.getTotal_win() : 0L;
                        long adClicks = adData.getClicks() != null ? adData.getClicks() : 0L;
                        if (adImpressions == 0) adClicks = 0L;
                        double adCtr = adImpressions > 0 ? ((double) adClicks / adImpressions) * 100.0 : 0.0;
                        
                        return new ImpressionCtrAd(
                                adData.getCreative_id(),
                                adData.getAds_name(),
                                adImpressions,
                                adClicks,
                                adCtr
                        );
                    }).collect(Collectors.toList());

                    long campImpressions = adsList.stream().mapToLong(ad -> ad.getTotalWin() != null ? ad.getTotalWin() : 0L).sum();
                    long campClicks = adsList.stream().mapToLong(ad -> ad.getClicks() != null ? ad.getClicks() : 0L).sum();
                    double campCtr = campImpressions > 0 ? ((double) campClicks / campImpressions) * 100.0 : 0.0;

                    campaignList.add(new ImpressionCtrCampaign(
                            campaignId,
                            campData.getCampaign_name(),
                            campImpressions,
                            campClicks,
                            campCtr,
                            adsList
                    ));
                }

                long countryImpressions = campaignList.stream().mapToLong(camp -> camp.getTotalWin() != null ? camp.getTotalWin() : 0L).sum();
                long countryClicks = campaignList.stream().mapToLong(camp -> camp.getClicks() != null ? camp.getClicks() : 0L).sum();
                double countryCtr = countryImpressions > 0 ? ((double) countryClicks / countryImpressions) * 100.0 : 0.0;

                countryList.add(new ImpressionCtrCountry(
                        country,
                        countryImpressions,
                        countryClicks,
                        countryCtr,
                        campaignList
                ));
            }

            long exchangeImpressions = countryList.stream().mapToLong(countryObj -> countryObj.getTotalWin() != null ? countryObj.getTotalWin() : 0L).sum();
            long exchangeClicks = countryList.stream().mapToLong(countryObj -> countryObj.getClicks() != null ? countryObj.getClicks() : 0L).sum();
            double exchangeCtr = exchangeImpressions > 0 ? ((double) exchangeClicks / exchangeImpressions) * 100.0 : 0.0;

            exchangeList.add(new ImpressionCtrExchange(
                    exchangeName,
                    exchangeImpressions,
                    exchangeClicks,
                    exchangeCtr,
                    countryList
            ));
        }

        ImpressionCtrResponse response = new ImpressionCtrResponse();
        response.setExchangeData(exchangeList);

        return List.of(response);
    }
}
package com.adz.adzimpression.service.dayofweek;


import com.adz.adzimpression.payload.dayofweek.*;
import com.adz.adzimpression.repository.DayOfWeekRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DayOfWeekServiceImpl implements DayOfWeekService {

    private final DayOfWeekRepository dayOfWeekRepository;

    @Override
    public List<DayOfWeekResponse> dayOfWeek(DayOfWeekRequest request) {
        List<DayOfWeekBasedResponse> dayOfWeekExchangeBased = dayOfWeekRepository.dayOfWeekBased(request.getStartDate(), request.getEndDate());

        dayOfWeekExchangeBased.forEach(exchange -> {
            List<DayOfWeekCampaignBasedResponse> details =
                    dayOfWeekRepository.dayOfWeekBasedCampaign(
                            request.getStartDate(),
                            request.getEndDate(),
                            exchange.getExchangeName()
                    );
            details.forEach(detail -> {
                List<DayOfWeekAdsBasedResponse> adsBasedDetails = dayOfWeekRepository.dayOfWeekBasedCreative(
                        request.getStartDate(),
                        request.getEndDate(),
                        exchange.getExchangeName(),
                        detail.getCampaignId()
                );




                adsBasedDetails.forEach(ad -> {

                    Double totalWin = ad.getTotalWin() != null ? ad.getTotalWin().doubleValue() : 0.0;
                    BigDecimal price = ad.getPrice() != null ? ad.getPrice() : BigDecimal.ZERO;
                    BigDecimal rate = ad.getRate() != null ? ad.getRate() : BigDecimal.ZERO;

                    Double platformEcpm = price.multiply(rate).doubleValue();
                    Double mediaEcpm = price.subtract(BigDecimal.valueOf(platformEcpm)).doubleValue();
                    Double mediaSpend = totalWin/1000*mediaEcpm;
                    Double platformSpend = totalWin/1000*platformEcpm;

                    Double totalSpend = mediaSpend + platformSpend;
                    totalSpend = Math.round(totalSpend * 100.0) / 100.0;

                    long clicks = ad.getTotalClicks() != null ? ad.getTotalClicks() : 0L;
                    long impressions = ad.getTotalRequest() != null ? ad.getTotalRequest() : 0L;

                    double totalCtr = 0.0;

                    if (impressions > 0) {
                        totalCtr = clicks / (double) impressions;


                    }

                    ad.setTotalCtr(totalCtr);



                });

                detail.setAdsData(adsBasedDetails);
            });

            exchange.setDayOfWeekCampaignBasedResponseList(details);
        });

        DayOfWeekResponse dayOfWeekResponse = new DayOfWeekResponse();
        dayOfWeekResponse.setDayOfWeekBased(dayOfWeekExchangeBased);
        return List.of(dayOfWeekResponse);
    }

}


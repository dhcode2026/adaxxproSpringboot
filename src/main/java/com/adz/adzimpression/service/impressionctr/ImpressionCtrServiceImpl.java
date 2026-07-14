package com.adz.adzimpression.service.impressionctr;


import com.adz.adzimpression.payload.impressionctr.CreativeImpCtrData;
import com.adz.adzimpression.payload.impressionctr.ImpCtrRequestDashboard;
import com.adz.adzimpression.payload.impressionctr.ImpressionCtrCountry;
import com.adz.adzimpression.payload.impressionctr.ImpressionCtrDetail;
import com.adz.adzimpression.payload.impressionctr.ImpressionCtrResponse;
import com.adz.adzimpression.repository.ImpressionCtrRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ImpressionCtrServiceImpl implements ImpressionCtrService {

    private final ImpressionCtrRepository impressionCtrRepository;

    @Override
    public List<ImpressionCtrResponse> impressionctr(ImpCtrRequestDashboard request) {

        List<CreativeImpCtrData> details = impressionCtrRepository.impressionByCreative(
                request.getStartDate(),
                request.getEndDate()
        );

        // Group by country (which is the city value from database)
        Map<String, List<CreativeImpCtrData>> groupedByCountry = details.stream()
                .collect(Collectors.groupingBy(CreativeImpCtrData::getCountry));

        List<ImpressionCtrCountry> impressionCtrCountries = groupedByCountry.entrySet().stream()
                .map(entry -> {
                    String country = entry.getKey();
                    List<CreativeImpCtrData> countryDetails = entry.getValue();

                    // Calculate aggregates for the country
                    Long totalImpressions = countryDetails.stream()
                            .mapToLong(d -> d.getTotalImpressions() != null ? d.getTotalImpressions() : 0L)
                            .sum();
                    Long totalClicks = countryDetails.stream()
                            .mapToLong(d -> d.getTotalClicks() != null ? d.getTotalClicks() : 0L)
                            .sum();
                    Long totalConversion = countryDetails.stream()
                            .mapToLong(d -> d.getTotalConversion() != null ? d.getTotalConversion() : 0L)
                            .sum();

                    // Calculate CTR: (totalClicks * 100) / totalImpressions
                    BigDecimal totalCtr = BigDecimal.ZERO;
                    if (totalImpressions > 0) {
                        totalCtr = BigDecimal.valueOf(totalClicks * 100.0 / totalImpressions)
                                .setScale(2, java.math.RoundingMode.HALF_UP);
                    }

                    // Build campaign details for this country
                    List<ImpressionCtrDetail> campaignDetails = countryDetails.stream()
                            .map(d -> new ImpressionCtrDetail(
                                    d.getCampaignName(),
                                    d.getExchange(),
                                    d.getTotalImpressions(),
                                    d.getTotalClicks(),
                                    d.getTotalConversion(),
                                    d.getTotalCtr()
                            ))
                            .toList();

                    return new ImpressionCtrCountry(country, totalImpressions, totalClicks, totalConversion, totalCtr, campaignDetails);
                })
                .toList();

        ImpressionCtrResponse response = new ImpressionCtrResponse();
        response.setImpressionCtrCountries(impressionCtrCountries);

        return List.of(response);
    }
}
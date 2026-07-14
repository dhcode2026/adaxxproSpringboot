package com.adz.adzimpression.service.spendrevenue;

import com.adz.adzimpression.payload.spendrevenue.ApiSpendAndRevenueRequest;
import com.adz.adzimpression.payload.spendrevenue.OverviewResponse;
import com.adz.adzimpression.repository.SpendRevenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SpendRevenueServiceImpl implements SpendRevenueService {

    private final SpendRevenueRepository repository;

    @Override
    public OverviewResponse spendrevenue(ApiSpendAndRevenueRequest request) {
        String start = request.getStartDate();
        String end = request.getEndDate();
        List<Object[]> rows = repository.findSpendRevenue(start, end);

        OverviewResponse out = new OverviewResponse();
        // ensure overview and exchanges list are initialized to avoid NPEs
        if (out.getOverview() == null) {
            out.setOverview(new OverviewResponse.Overview());
        }
        if (out.getOverview().getExchanges() == null) {
            out.getOverview().setExchanges(new java.util.ArrayList<>());
        }
        Map<String, OverviewResponse.Exchange> exchangeMap = new HashMap<>();

        for (Object[] r : rows) {
            String exchange = toStringSafe(r[0]);
            String country = toStringSafe(r[1]);
            Long campaignId = toLongSafe(r[2]);
            String campaignName = toStringSafe(r[3]);
            String adType = toStringSafe(r[4]);
            Long adId = toLongSafe(r[5]);
            String adName = toStringSafe(r[6]);
            BigDecimal totalSpend = toBigDecimalSafe(r[7]);
            BigDecimal revenue = toBigDecimalSafe(r[8]);
            BigDecimal totalConversions = toBigDecimalSafe(r[9]);

            // Ensure exchange
            OverviewResponse.Exchange exch = exchangeMap.get(exchange);
            if (exch == null) {
                exch = new OverviewResponse.Exchange(exchange, new OverviewResponse.Summary(), null);
                exch.setCountries(new java.util.ArrayList<>());
                exchangeMap.put(exchange, exch);
                out.getOverview().getExchanges().add(exch);
            }

            // Ensure country
            String countryKey = country == null ? "ALL" : country;
            OverviewResponse.Country cnt = exch.getCountries().stream()
                    .filter(c -> (c.getCountry() == null ? "ALL" : c.getCountry()).equals(countryKey))
                    .findFirst().orElse(null);
            if (cnt == null) {
                cnt = new OverviewResponse.Country(country, new OverviewResponse.Summary(), null);
                cnt.setCampaigns(new java.util.ArrayList<>());
                exch.getCountries().add(cnt);
            }

            // Ensure campaign
            OverviewResponse.Campaign camp = cnt.getCampaigns().stream()
                    .filter(c -> c.getCampaignid() != null && c.getCampaignid().equals(campaignId))
                    .findFirst().orElse(null);
            if (camp == null) {
                camp = new OverviewResponse.Campaign(campaignId, campaignName, new OverviewResponse.Summary(), null);
                camp.setAdtypes(new java.util.ArrayList<>());
                cnt.getCampaigns().add(camp);
            }

            // Ensure adtype
            OverviewResponse.AdType at = camp.getAdtypes().stream()
                    .filter(a -> a.getType() != null && a.getType().equals(adType))
                    .findFirst().orElse(null);
            if (at == null) {
                at = new OverviewResponse.AdType(adType, new OverviewResponse.Summary(), null);
                at.setAds(new java.util.ArrayList<>());
                camp.getAdtypes().add(at);
            }

            // Add ad
            OverviewResponse.Ad ad = new OverviewResponse.Ad(adId, adName, new OverviewResponse.Metrics());
            ad.getMetrics().setSpend(totalSpend == null ? BigDecimal.ZERO : totalSpend);
            ad.getMetrics().setRevenue(revenue == null ? BigDecimal.ZERO : revenue);
            if (totalConversions != null && totalConversions.compareTo(BigDecimal.ZERO) > 0) {
                ad.getMetrics().setCost_per_conversion(totalSpend == null ? null : totalSpend.divide(totalConversions, 4, RoundingMode.HALF_UP));
                ad.getMetrics().setRevenue_per_conversion(revenue == null ? null : revenue.divide(totalConversions, 4, RoundingMode.HALF_UP));
            }
            at.getAds().add(ad);

            // Accumulate summaries (use zero for null monetary values to avoid NPEs in summary math)
            OverviewResponse.Summary rowSummary = new OverviewResponse.Summary();
            rowSummary.addValues(totalSpend == null ? BigDecimal.ZERO : totalSpend,
                    revenue == null ? BigDecimal.ZERO : revenue,
                    totalConversions == null ? BigDecimal.ZERO : totalConversions);

            at.accumulate(rowSummary);
            camp.accumulate(rowSummary);
            cnt.accumulate(rowSummary);
            exch.accumulate(rowSummary);
        }

        // Finalize metrics (compute cost_per_conversion and revenue_per_conversion)
        out.getOverview().getExchanges().forEach(exch -> {
            exch.getCountries().forEach(cnt -> {
                cnt.getCampaigns().forEach(camp -> {
                    camp.getAdtypes().forEach(at -> {
                        at.getSummary().finalizeMetrics();
                        at.getAds().forEach(ad -> {
                            // already set per-ad
                        });
                    });
                    camp.getSummary().finalizeMetrics();
                });
                cnt.getSummary().finalizeMetrics();
            });
            exch.getSummary().finalizeMetrics();
        });

        return out;
    }

    private String toStringSafe(Object o) {
        return o == null ? null : o.toString();
    }

    private Long toLongSafe(Object o) {
        if (o == null) return null;
        if (o instanceof Number) return ((Number) o).longValue();
        try {
            return Long.parseLong(o.toString());
        } catch (Exception e) {
            return null;
        }
    }

    private BigDecimal toBigDecimalSafe(Object o) {
        if (o == null) return null;
        if (o instanceof BigDecimal) return (BigDecimal) o;
        if (o instanceof Number) return BigDecimal.valueOf(((Number) o).doubleValue());
        try {
            return new BigDecimal(o.toString());
        } catch (Exception e) {
            return null;
        }
    }
}


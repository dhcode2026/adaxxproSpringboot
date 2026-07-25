package com.adz.adzimpression.service.spendrevenue;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Campaign;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.spendrevenue.ApiSpendAndRevenueRequest;
import com.adz.adzimpression.payload.spendrevenue.OverviewResponse;
import com.adz.adzimpression.repository.CampaignRepository;
import com.adz.adzimpression.repository.SpendRevenueRepository;
import com.adz.adzimpression.repository.UserRepository;
import com.adz.adzimpression.security.service.SecurityRoleHelper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SpendRevenueServiceImpl implements SpendRevenueService {

    private final SpendRevenueRepository repository;
    private final CampaignRepository campaignRepository;
    private final SecurityRoleHelper roleHelper;
    private final UserRepository userRepository;

    private static final Logger logger = LoggerFactory.getLogger(SpendRevenueServiceImpl.class);

    @Override
    public OverviewResponse spendrevenue(ApiSpendAndRevenueRequest request) {
        return null;
    }

    @Override
    public OverviewResponse spendrevenue(ApiSpendAndRevenueRequest request, HttpServletRequest header_request) {

        logger.info("SpendRevenue request received for userId: {}, startDate: {}, endDate: {}",
                request.getUserId(), request.getStartDate(), request.getEndDate());

        Long roleId = userRepository.findRoleByUserId(request.getUserId());

        List<Object[]> exchangeRows = repository.findSpendRevenue(request.getStartDate(), request.getEndDate());

        OverviewResponse out = new OverviewResponse();
        out.setOverview(new OverviewResponse.Overview());
        out.getOverview().setExchanges(new ArrayList<>());

        List<OverviewResponse.Campaign> campaigns_new = new ArrayList<>();

        for (Object[] exRow : exchangeRows) {

            String exchangeName = toStringSafe(exRow[0]);

            OverviewResponse.Exchange exch = new OverviewResponse.Exchange(exchangeName, new OverviewResponse.Summary(), null);
            exch.setCampaigns(new ArrayList<>());

            List<Object[]> campaignRows = repository.findCampaignSpendRevenue(
                    request.getStartDate(),
                    request.getEndDate(),
                    exchangeName
            );

            logger.info("Query: findCampaignSpendRevenue | params: [startDate={}, endDate={}, exchangeName={}] | returned: {} records | data: {}",
                    request.getStartDate(),
                    request.getEndDate(),
                    exchangeName,
                    campaignRows.size(),
                    campaignRows);

            switch (roleId.intValue()) {

                case 1 -> {
                    for (Object[] campRow : campaignRows) {
                        OverviewResponse.Campaign camp = buildCampaign(campRow, exchangeName, request);
                        exch.getCampaigns().add(camp);
                        exch.accumulate(camp.getSummary());
                    }
                }

                case 2 -> {
                    for (Object[] campRow : campaignRows) {
                        Long campaignId = toLongSafe(campRow[0]);
                        Campaign agency_campaign = findByIdOrThrow(campaignId);

                        if (roleHelper.validateAccess(agency_campaign.getAgencyId(), Long.valueOf(request.getUserId()))) {
                            OverviewResponse.Campaign camp = buildCampaign(campRow, exchangeName, request);
                            campaigns_new.add(camp);
                        }
                    }
                    exch.setCampaigns(new ArrayList<>(campaigns_new));
                    exch.getCampaigns().forEach(c -> exch.accumulate(c.getSummary()));
                    campaigns_new.clear();
                }

                case 3 -> {
                    for (Object[] campRow : campaignRows) {
                        Long campaignId = toLongSafe(campRow[0]);
                        Campaign agency_campaign = findByIdOrThrow(campaignId);

                        if (roleHelper.validateAccess(agency_campaign.getAdvertiserId(), Long.valueOf(request.getUserId()))) {
                            OverviewResponse.Campaign camp = buildCampaign(campRow, exchangeName, request);
                            campaigns_new.add(camp);
                        }
                    }
                    exch.setCampaigns(new ArrayList<>(campaigns_new));
                    exch.getCampaigns().forEach(c -> exch.accumulate(c.getSummary()));
                    campaigns_new.clear();
                }

                default -> {
                    for (Object[] campRow : campaignRows) {
                        Long campaignId = toLongSafe(campRow[0]);
                        Campaign agency_campaign = findByIdOrThrow(campaignId);

                        if (header_request.getHeader("advertiserId") != null) {
                            if (roleHelper.validateAccess(agency_campaign.getUserId(), Long.valueOf(header_request.getHeader("userId")))) {
                                OverviewResponse.Campaign camp = buildCampaign(campRow, exchangeName, request);
                                campaigns_new.add(camp);
                            } else if (roleHelper.validateAccess(agency_campaign.getAdvertiserId(), Long.valueOf(header_request.getHeader("advertiserId")))) {
                                OverviewResponse.Campaign camp = buildCampaign(campRow, exchangeName, request);
                                campaigns_new.add(camp);
                            }
                        } else {
                            if (roleHelper.validateAccess(agency_campaign.getUserId(), Long.valueOf(header_request.getHeader("userId")))) {
                                OverviewResponse.Campaign camp = buildCampaign(campRow, exchangeName, request);
                                campaigns_new.add(camp);
                            } else if (roleHelper.validateAccess(agency_campaign.getAgencyId(), Long.valueOf(header_request.getHeader("agencyId")))) {
                                OverviewResponse.Campaign camp = buildCampaign(campRow, exchangeName, request);
                                campaigns_new.add(camp);
                            }
                        }
                    }
                    exch.setCampaigns(new ArrayList<>(campaigns_new));
                    exch.getCampaigns().forEach(c -> exch.accumulate(c.getSummary()));
                    campaigns_new.clear();
                }
            }

            exch.getSummary().finalizeMetrics();

            out.getOverview().getExchanges().add(exch);
        }

        return out;
    }

    private OverviewResponse.Campaign buildCampaign(Object[] campRow, String exchangeName, ApiSpendAndRevenueRequest request) {

        Long campaignId = toLongSafe(campRow[0]);
        String campaignName = toStringSafe(campRow[1]);

        OverviewResponse.Campaign camp = new OverviewResponse.Campaign(campaignId, campaignName, new OverviewResponse.Summary(), null);
        camp.setAdtypes(new ArrayList<>());

        List<Object[]> creativeRows = repository.findCreativeSpendRevenue(
                request.getStartDate(),
                request.getEndDate(),
                exchangeName,
                campaignId
        );

        logger.info("Query: findCreativeSpendRevenue | params: [startDate={}, endDate={}, exchangeName={}, campaignId={}] | returned: {} records | data: {}",
                request.getStartDate(),
                request.getEndDate(),
                exchangeName,
                campaignId,
                creativeRows.size(),
                creativeRows);

        for (Object[] r : creativeRows) {
            Long creativeId = toLongSafe(r[0]);
            String creativeName = toStringSafe(r[1]);
            String creativeType = toStringSafe(r[2]);
            BigDecimal totalWin = toBigDecimalSafe(r[3]);
            BigDecimal totalClicks = toBigDecimalSafe(r[4]);
            BigDecimal revenue = toBigDecimalSafe(r[5]);
            BigDecimal totalSpend = toBigDecimalSafe(r[8]);

            String adTypeKey = creativeType == null ? "UNKNOWN" : creativeType;
            OverviewResponse.AdType at = camp.getAdtypes().stream()
                    .filter(a -> a.getType() != null && a.getType().equals(adTypeKey))
                    .findFirst().orElse(null);
            if (at == null) {
                at = new OverviewResponse.AdType(adTypeKey, new OverviewResponse.Summary(), null);
                at.setAds(new ArrayList<>());
                camp.getAdtypes().add(at);
            }

            OverviewResponse.Ad ad = new OverviewResponse.Ad(creativeId, creativeName, new OverviewResponse.Metrics());
            ad.getMetrics().setSpend(totalSpend == null ? BigDecimal.ZERO : totalSpend);
            ad.getMetrics().setRevenue(revenue == null ? BigDecimal.ZERO : revenue);
            ad.getMetrics().setClicks(totalClicks == null ? BigDecimal.ZERO : totalClicks);
            if (totalClicks != null && totalClicks.compareTo(BigDecimal.ZERO) > 0) {
                ad.getMetrics().setCost_per_conversion(totalSpend == null ? null : totalSpend.divide(totalClicks, 4, RoundingMode.HALF_UP));
                ad.getMetrics().setRevenue_per_conversion(revenue == null ? null : revenue.divide(totalClicks, 4, RoundingMode.HALF_UP));
            }
            at.getAds().add(ad);

            OverviewResponse.Summary rowSummary = new OverviewResponse.Summary();
            rowSummary.addValues(totalSpend == null ? BigDecimal.ZERO : totalSpend,
                    revenue == null ? BigDecimal.ZERO : revenue,
                    totalClicks == null ? BigDecimal.ZERO : totalClicks);

            at.accumulate(rowSummary);
            camp.accumulate(rowSummary);
        }

        camp.getAdtypes().forEach(at -> at.getSummary().finalizeMetrics());
        camp.getSummary().finalizeMetrics();

        return camp;
    }

    private Campaign findByIdOrThrow(Long id) {
        return campaignRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.CAMPAIGN, "campaign not found"));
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
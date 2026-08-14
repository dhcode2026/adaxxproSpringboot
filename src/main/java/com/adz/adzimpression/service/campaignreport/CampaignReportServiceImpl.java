package com.adz.adzimpression.service.campaignreport;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Campaign;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.campaignreport.*;
import com.adz.adzimpression.repository.CampaignReportRepository;
import com.adz.adzimpression.repository.CampaignRepository;
import com.adz.adzimpression.repository.UserRepository;
import com.adz.adzimpression.security.service.SecurityRoleHelper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CampaignReportServiceImpl implements CampaignReportService {

    private final CampaignReportRepository campaignReportRepository;
    private final CampaignRepository campaignRepository;
    private final SecurityRoleHelper roleHelper;
    private final UserRepository userRepository;

    private static final Logger logger = LoggerFactory.getLogger(CampaignReportServiceImpl.class);

    @Override
    public List<CampaignReportResponse> campaignreport(ApiRequestCampaignReport request, HttpServletRequest header_request,int size,int page) {

        logger.info("Campaign Report request received for userId: {}, startDate: {}, endDate: {}",
                request.getUserId(), request.getStartDate(), request.getEndDate());

        Pageable pageable = PageRequest.of(page, size);

        Long roleId = userRepository.findRoleByUserId(request.getUserId());

        List<CampaignExchangeResponseData> exchangeData = campaignReportRepository.getCampaignReportData(request.getStartDate(), request.getEndDate());

        List<CompletableFuture<Void>> exchangeFutures = exchangeData.stream().map(exchange ->
                CompletableFuture.runAsync(() -> {
                    List<CampaignResponseData> details = campaignReportRepository.findAllExchangeNameBasedResponse(
                            request.getStartDate(),
                            request.getEndDate(),
                            exchange.getExchangeName()
                    );

                    List<CompletableFuture<CampaignResponseData>> detailFutures = details.stream()
                            .map(detail -> processDetailAsync(detail, request, exchange.getExchangeName(), header_request, roleId.intValue()))
                            .collect(Collectors.toList());

                    CompletableFuture.allOf(detailFutures.toArray(new CompletableFuture[0])).join();

                    List<CampaignResponseData> processedDetails = detailFutures.stream()
                            .map(CompletableFuture::join)
                            .filter(Objects::nonNull)
                            .collect(Collectors.toList());

                    exchange.setCampaignData(processedDetails);
                })
        ).collect(Collectors.toList());

        CompletableFuture.allOf(exchangeFutures.toArray(new CompletableFuture[0])).join();

        CampaignReportResponse campaignReportResponse = new CampaignReportResponse();
        campaignReportResponse.setCampaignReportResponseData(exchangeData);

        return List.of(campaignReportResponse);
    }

    private CompletableFuture<CampaignResponseData> processDetailAsync(
            CampaignResponseData detail,
            ApiRequestCampaignReport request,
            String exchangeName,
            HttpServletRequest header_request,
            int roleId) {

        return CompletableFuture.supplyAsync(() -> {
            boolean hasAccess = false;

            if (roleId == 1) {
                hasAccess = true;
            } else {
                Campaign agency_campaign = findByIdOrThrow(detail.getCampaignId());
                if (roleId == 2) {
                    hasAccess = roleHelper.validateAccess(agency_campaign.getAgencyId(), Long.valueOf(request.getUserId()));
                } else if (roleId == 3) {
                    hasAccess = roleHelper.validateAccess(agency_campaign.getAdvertiserId(), Long.valueOf(request.getUserId()));
                } else if (roleId == 8) {
                    hasAccess = roleHelper.validateAccess(agency_campaign.getUserId(), Long.valueOf(request.getUserId()));
                } else {
                    if (header_request.getHeader("advertiserId") != null) {
                        if (roleHelper.validateAccess(agency_campaign.getUserId(), Long.valueOf(header_request.getHeader("userId")))) {
                            hasAccess = true;
                        } else if (roleHelper.validateAccess(agency_campaign.getAdvertiserId(), Long.valueOf(header_request.getHeader("advertiserId")))) {
                            hasAccess = true;
                        }
                    } else {
                        if (roleHelper.validateAccess(agency_campaign.getUserId(), Long.valueOf(header_request.getHeader("userId")))) {
                            hasAccess = true;
                        } else if (roleHelper.validateAccess(agency_campaign.getAgencyId(), Long.valueOf(header_request.getHeader("agencyId")))) {
                            hasAccess = true;
                        }
                    }
                }
            }

            if (!hasAccess) {
                return null;
            }

            CompletableFuture<List<CampaignAllAds>> adsFuture = CompletableFuture.supplyAsync(() -> {
                List<CampaignAllAds> ads = campaignReportRepository.findCampaignAllAds(
                        request.getStartDate(),
                        request.getEndDate(),
                        exchangeName,
                        detail.getCampaignId()
                );
                processAdsDetails(ads);
                return ads;
            });

            CompletableFuture<List<CampaignCountryCityData>> countryFuture = CompletableFuture.supplyAsync(() ->
                    campaignReportRepository.findCampaignCountryCityData(
                            request.getStartDate(),
                            request.getEndDate(),
                            exchangeName,
                            detail.getCampaignId()
                    )
            );

            CompletableFuture.allOf(adsFuture, countryFuture).join();

            detail.setAdsData(adsFuture.join());
            detail.setCountryCityData(countryFuture.join());
            return detail;
        });
    }

    private void processAdsDetails(List<CampaignAllAds> adsDetails) {
        if (adsDetails == null) return;
        adsDetails.forEach(ad -> {
            Double totalWin = ad.getTotalWin() != null ? ad.getTotalWin().doubleValue() : 0.0;
            Double price = ad.getPrice() != null ? ad.getPrice() : 0.0;
            Double rate = ad.getRate() != null ? ad.getRate() : 0.0;

            Double platformEcpm = price * rate;
            Double mediaEcpm = price - platformEcpm;
            Double mediaSpend = totalWin / 1000 * mediaEcpm;
            Double platformSpend = totalWin / 1000 * platformEcpm;

            Double totalSpend = mediaSpend + platformSpend;
            totalSpend = Math.round(totalSpend * 100.0) / 100.0;

            ad.setTotalSpend(totalSpend);
        });
    }

    private Campaign findByIdOrThrow(Long id){
        return campaignRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException(404, ResourceType.CAMPAIGN,"campaign not found"));
    }
}




package com.adz.adzimpression.service.dashboardoverview;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Campaign;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.dashboard.*;
import com.adz.adzimpression.repository.CampaignRepository;
import com.adz.adzimpression.repository.DashboardRepository;
import com.adz.adzimpression.repository.UserRepository;
import com.adz.adzimpression.security.service.SecurityRoleHelper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final DashboardRepository dashboardRepository;
    private final CampaignRepository campaignRepository;
    private final SecurityRoleHelper roleHelper;
    private final UserRepository userRepository;

    private static final Logger logger = LoggerFactory.getLogger(DashboardServiceImpl.class);


    @Override
    public List<DashboardResponse> dashboard(ApiRequestDashboard request, HttpServletRequest header_request) {

        logger.info("Dashboard request received for userId: {}, startDate: {}, endDate: {}",
                request.getUserId(), request.getStartDate(), request.getEndDate());;

        Long roleId = userRepository.findRoleByUserId(request.getUserId());


        List<ExchangeNameBasedResponse> exchangeData = dashboardRepository.dashboard(request.getStartDate(), request.getEndDate());


        List<CampaignData> details_new = new ArrayList<>();
        List<AdData> adsDetails_new = new ArrayList<>();

        exchangeData.forEach(exchange -> {
            List<CampaignData> details =
                    dashboardRepository.findAllExchangeNameBasedResponse(
                            request.getStartDate(),
                            request.getEndDate(),
                            exchange.getExchangeName()
                    );

            logger.info("Query: findAllExchangeNameBasedResponse | params: [startDate={}, endDate={}, exchangeName={}] | returned: {} records | data: {}",
                    request.getStartDate(),
                    request.getEndDate(),
                    exchange.getExchangeName(),
                    details.size(),
                    details);

            switch (roleId.intValue()) {

                case 1 -> {
                    details.forEach(detail -> {

                        List<AdData> adsDetails = dashboardRepository.findAllAds(
                                request.getStartDate(),
                                request.getEndDate(),
                                exchange.getExchangeName(),
                                detail.getCampaignId()
                        );



                        adsDetails.forEach(ad -> {

                            Double totalWin = ad.getTotalWin() != null ? ad.getTotalWin().doubleValue() : 0.0;
                            Double price = ad.getPrice() != null ? ad.getPrice() : 0.0;
                            Double rate = ad.getRate() != null ? ad.getRate() : 0.0;

                            Double platformEcpm = price * rate;
                            Double mediaEcpm = price - platformEcpm;
                            Double mediaSpend = totalWin/1000*mediaEcpm;
                            Double platformSpend = totalWin/1000*platformEcpm;

                            Double totalSpend = mediaSpend + platformSpend;
                            totalSpend = Math.round(totalSpend * 100.0) / 100.0;

                            ad.setTotalSpend(totalSpend);
                        });


                        detail.setAdsData(adsDetails);

                    });
//
                    exchange.setCampaignData(details);
                }

                case 2 -> {
                    details.forEach(detail -> {


                        Campaign agency_campaign =  findByIdOrThrow(detail.getCampaignId());

                        if(roleHelper.validateAccess(agency_campaign.getAgencyId(),Long.valueOf(request.getUserId())))
                        {
                            List<AdData> adsDetails = dashboardRepository.findAllAds(
                                    request.getStartDate(),
                                    request.getEndDate(),
                                    exchange.getExchangeName(),
                                    detail.getCampaignId()
                            );

                            adsDetails.forEach(ad -> {

                                Double totalWin = ad.getTotalWin() != null ? ad.getTotalWin().doubleValue() : 0.0;
                                Double price = ad.getPrice() != null ? ad.getPrice() : 0.0;
                                Double rate = ad.getRate() != null ? ad.getRate() : 0.0;

                                Double platformEcpm = price * rate;
                                Double mediaEcpm = price - platformEcpm;
                                Double mediaSpend = totalWin/1000*mediaEcpm;
                                Double platformSpend = totalWin/1000*platformEcpm;

                                Double totalSpend = mediaSpend + platformSpend;
                                totalSpend = Math.round(totalSpend * 100.0) / 100.0;

                                ad.setTotalSpend(totalSpend);
                            });


                            detail.setAdsData(adsDetails);

                            details_new.add(detail);

                        }


                    });
                    exchange.setCampaignData(new ArrayList<>(details_new));
                    details_new.clear();
                }

                case 3 -> {

                    details.forEach(detail -> {


                        Campaign agency_campaign =  findByIdOrThrow(detail.getCampaignId());

                        if(roleHelper.validateAccess(agency_campaign.getAdvertiserId(),Long.valueOf(request.getUserId())))
                        {
                            List<AdData> adsDetails = dashboardRepository.findAllAds(
                                    request.getStartDate(),
                                    request.getEndDate(),
                                    exchange.getExchangeName(),
                                    detail.getCampaignId()
                            );

                            adsDetails.forEach(ad -> {

                                Double totalWin = ad.getTotalWin() != null ? ad.getTotalWin().doubleValue() : 0.0;
                                Double price = ad.getPrice() != null ? ad.getPrice() : 0.0;
                                Double rate = ad.getRate() != null ? ad.getRate() : 0.0;

                                Double platformEcpm = price * rate;
                                Double mediaEcpm = price - platformEcpm;
                                Double mediaSpend = totalWin/1000*mediaEcpm;
                                Double platformSpend = totalWin/1000*platformEcpm;

                                Double totalSpend = mediaSpend + platformSpend;
                                totalSpend = Math.round(totalSpend * 100.0) / 100.0;

                                ad.setTotalSpend(totalSpend);
                            });


                            detail.setAdsData(adsDetails);

                            details_new.add(detail);

                        }



                    });
                    exchange.setCampaignData(new ArrayList<>(details_new));
                    details_new.clear();
                }
                case 8 -> {
                    details.forEach(detail -> {

                        Campaign agency_campaign =  findByIdOrThrow(detail.getCampaignId());

                        if(roleHelper.validateAccess(agency_campaign.getUserId(),Long.valueOf(request.getUserId())))
                        {
                            List<AdData> adsDetails = dashboardRepository.findAllAds(
                                    request.getStartDate(),
                                    request.getEndDate(),
                                    exchange.getExchangeName(),
                                    detail.getCampaignId()
                            );

                            adsDetails.forEach(ad -> {

                                Double totalWin = ad.getTotalWin() != null ? ad.getTotalWin().doubleValue() : 0.0;
                                Double price = ad.getPrice() != null ? ad.getPrice() : 0.0;
                                Double rate = ad.getRate() != null ? ad.getRate() : 0.0;

                                Double platformEcpm = price * rate;
                                Double mediaEcpm = price - platformEcpm;
                                Double mediaSpend = totalWin/1000*mediaEcpm;
                                Double platformSpend = totalWin/1000*platformEcpm;

                                Double totalSpend = mediaSpend + platformSpend;
                                totalSpend = Math.round(totalSpend * 100.0) / 100.0;

                                ad.setTotalSpend(totalSpend);
                            });


                            detail.setAdsData(adsDetails);

                            details_new.add(detail);

                        }



                    });
                    exchange.setCampaignData(new ArrayList<>(details_new));
                    details_new.clear();

                }

                default -> {


                    details.forEach(detail -> {


                        Campaign agency_campaign =  findByIdOrThrow(detail.getCampaignId());


                        if(header_request.getHeader("advertiserId") != null) {
                            if (roleHelper.validateAccess(agency_campaign.getUserId(), Long.valueOf(header_request.getHeader("userId"))))
                            {

                                List<AdData> adsDetails = dashboardRepository.findAllAds(
                                        request.getStartDate(),
                                        request.getEndDate(),
                                        exchange.getExchangeName(),
                                        detail.getCampaignId()
                                );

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


                                detail.setAdsData(adsDetails);

                                details_new.add(detail);

                            }
                            else if (roleHelper.validateAccess(agency_campaign.getAdvertiserId(),Long.valueOf(header_request.getHeader("advertiserId"))))
                            {

                                List<AdData> adsDetails = dashboardRepository.findAllAds(
                                        request.getStartDate(),
                                        request.getEndDate(),
                                        exchange.getExchangeName(),
                                        detail.getCampaignId()
                                );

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


                                detail.setAdsData(adsDetails);

                                details_new.add(detail);

                            }
                        }
                        else{
                            if(roleHelper.validateAccess(agency_campaign.getUserId(),Long.valueOf(header_request.getHeader("userId"))))
                            {

                                List<AdData> adsDetails = dashboardRepository.findAllAds(
                                        request.getStartDate(),
                                        request.getEndDate(),
                                        exchange.getExchangeName(),
                                        detail.getCampaignId()
                                );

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


                                detail.setAdsData(adsDetails);

                                details_new.add(detail);

                            }
                            else if (roleHelper.validateAccess(agency_campaign.getAgencyId(),Long.valueOf(header_request.getHeader("agencyId"))))
                            {

                                List<AdData> adsDetails = dashboardRepository.findAllAds(
                                        request.getStartDate(),
                                        request.getEndDate(),
                                        exchange.getExchangeName(),
                                        detail.getCampaignId()
                                );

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


                                detail.setAdsData(adsDetails);

                                details_new.add(detail);

                            }

                        }

                    });
                    exchange.setCampaignData(new ArrayList<>(details_new));
                    details_new.clear();


                }
            }

            // Example: set nested data if your model supports it
            //exchange.setDetails(details);
        });
        DashboardResponse dashboardResponse = new DashboardResponse();
        dashboardResponse.setExchangeNameBased(exchangeData);

        return List.of(dashboardResponse);
    }
    private  Campaign findByIdOrThrow(Long id){
        return  campaignRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException(404, ResourceType.CAMPAIGN,"campaign  not found"));
    }
}
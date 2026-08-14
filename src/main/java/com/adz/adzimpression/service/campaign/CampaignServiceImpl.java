package com.adz.adzimpression.service.campaign;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.*;
import com.adz.adzimpression.payload.Campaign.*;
import com.adz.adzimpression.payload.Campaign.log.ApiRequestPostBackConversion;
import com.adz.adzimpression.payload.Campaign.log.ApiResponseClickLog;
import com.adz.adzimpression.payload.Campaign.log.ApiResponseConversionLog;
import com.adz.adzimpression.payload.Campaign.log.ApiResponsePostBackConversionLog;
import com.adz.adzimpression.payload.UpdateStatusRequest;
import com.adz.adzimpression.payload.linktocampaign.ApiRequestLinkToCampaign;
import com.adz.adzimpression.payload.postbackLog.PageData;
import com.adz.adzimpression.repository.*;
import com.adz.adzimpression.security.service.SecurityRoleHelper;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import com.adz.adzimpression.service.creatives.CreativesServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.apache.catalina.User;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageImpl;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

@Service
@AllArgsConstructor
public class CampaignServiceImpl implements CampaignService {

    private  CampaignRepository campaignRepository;
    private  AuditingLogRepository auditingLogRepository;
    private  PacingRepository pacingRepository;
    private  CampaignVideosRepository campaignVideosRepository;
    private  CampaignDomainRepository campaignDomainRepository;
    private  CampaignInventoryRepository campaignInventoryRepository;
    private  CampaignTargetDevicesRepository campaignTargetDevicesRepository;
    private  CampaignConversionEventRepository campaignConversionEventRepository;
    private  ModelMapper mapper;
    private UserRepository userRepository;
    private  CampaignTargetGeoRepository campaignTargetGeoRepository;
    private  CampaignOsVersionsRepository campaignOsVersionsRepository;
    private  CampaignGeoLocationsRepository campaignGeoLocationsRepository;
    private  CampaignLocationsRepository campaignLocationsRepository;
    private  AuditLogServiceImpl auditLogServiceImpl;
    private  SecurityRoleHelper roleHelper;
    private  CreativesRepository creativeRepository;
    private  BillingHistoryRepository billingHistoryRepository;
    private  CreativesServiceImpl creativesServiceImpl;
    private  AdminRepository adminRepository;
    private  BillingRepository billingRepository;
    private  RoleRepository roleRepository;


    @Override
    public Object getAllCampaign(HttpServletRequest request) {

        if(roleHelper.isSuperAdmin())
        {
            List<CampaignReportDto> informationCampaigns=campaignRepository.findAllCampaignSuperAdmin();
            HashMap<Object,Object> map=new HashMap<>();
            map.put("Status",200);
            map.put("data",informationCampaigns);
            map.put("message","campaign data fetched successfully");
            return map;
        }
        else if (roleHelper.isAgency())
        {
            List<CampaignReportDto> informationCampaigns=campaignRepository.findAllCampaignAgency(Long.valueOf(request.getHeader("userId")));
            HashMap<Object,Object> map=new HashMap<>();
            map.put("Status",200);
            map.put("data",informationCampaigns);
            map.put("message","campaign data fetched successfully");
            return map;
        }
        else if (roleHelper.isAdvertiser())
        {
            List<CampaignReportDto> informationCampaigns=campaignRepository.findAllCampaignAdvertiser(Long.valueOf(request.getHeader("userId")));
            HashMap<Object,Object> map=new HashMap<>();
            map.put("Status",200);
            map.put("data",informationCampaigns);
            map.put("message","campaign data fetched successfully");
            return map;
        }
        else if(roleHelper.isAccountManager()){

            List<Long> advertiser_id =   adminRepository.findAdvertiserIdsByAccountManagerId(Long.valueOf(request.getHeader("userId")));

            List<CampaignReportDto> informationCampaigns=campaignRepository.findAllCampaignAccountManager(Long.valueOf(request.getHeader("userId")), advertiser_id);
            HashMap<Object,Object> map=new HashMap<>();
            map.put("Status",200);
            map.put("data",informationCampaigns);
            map.put("message","campaign data fetched successfully");
            return map;
        }
        else
        {
            if(request.getHeader("advertiserId")!=null) {
                List<CampaignReportDto> informationCampaigns = campaignRepository.findAllCampaignUserWithAdvertiser(Long.valueOf(request.getHeader("userId")),Long.valueOf(request.getHeader("advertiserId")));
                HashMap<Object, Object> map = new HashMap<>();
                map.put("Status", 200);
                map.put("data", informationCampaigns);
                map.put("message", "campaign data fetched successfully");
                return map;
            }
            else
            {
                List<CampaignReportDto> informationCampaigns = campaignRepository.findAllCampaignUserWithAgency(Long.valueOf(request.getHeader("userId")),Long.valueOf(request.getHeader("agencyId")));
                HashMap<Object, Object> map = new HashMap<>();
                map.put("Status", 200);
                map.put("data", informationCampaigns);
                map.put("message", "campaign data fetched successfully");
                return map;
            }
        }


    }

    @Override
    public Object getAllCampaignWithDate(CampaignApiRequest  campaignApiRequest,HttpServletRequest request,int page ,int size) {
        Pageable pageable = PageRequest.of(page, size);


        if(roleHelper.isSuperAdmin())
        {
            List<CampaignReportDto> informationCampaigns;
            Page<CampaignReportDto> infocampaigns;

            if (campaignApiRequest.getCampaignId() != null
                    && !campaignApiRequest.getCampaignId().isEmpty()) {

                informationCampaigns = campaignRepository.findCampaignByIdSuperAdmin(
                        campaignApiRequest.getCampaignId(),
                        campaignApiRequest.getStartDate(),
                        campaignApiRequest.getEndDate());

            } else {

                infocampaigns = campaignRepository.findAllCampaignWithDateSuperAdmin(
                        campaignApiRequest.getStartDate(),
                        campaignApiRequest.getEndDate(),
                        pageable
                );
                HashMap<Object,Object> map=new HashMap<>();
                map.put("Status",200);
                map.put("data",infocampaigns);
                map.put("message","campaign data fetched successfully");
                return map;
            }
            HashMap<Object,Object> map=new HashMap<>();
            map.put("Status",200);
            map.put("data",informationCampaigns);
            map.put("message","campaign data fetched successfully");
            return map;
        }
        else if (roleHelper.isAgency())
        {
            List<CampaignReportDto> informationCampaigns;
            Page<CampaignReportDto> infocampaigns;

            if (campaignApiRequest.getCampaignId() != null
                    && !campaignApiRequest.getCampaignId().isEmpty()) {

                informationCampaigns = campaignRepository.findCampaignByIdAgency(
                        campaignApiRequest.getCampaignId(),
                        campaignApiRequest.getStartDate(),
                        campaignApiRequest.getEndDate(),
                        Long.valueOf(request.getHeader("userId"))

                );

            } else {

                infocampaigns = campaignRepository.findAllCampaignWithDateAgency(
                        campaignApiRequest.getStartDate(),
                        campaignApiRequest.getEndDate(),
                        Long.valueOf(request.getHeader("userId")),
                        pageable
                );

                HashMap<Object,Object> map=new HashMap<>();
                map.put("Status",200);
                map.put("data",infocampaigns);
                map.put("message","campaign data fetched successfully");
                return map;
            }
            HashMap<Object,Object> map=new HashMap<>();
            map.put("Status",200);
            map.put("data",informationCampaigns);
            map.put("message","campaign data fetched successfully");
            return map;
        }
        else if (roleHelper.isAdvertiser())
        {
            List<CampaignReportDto> informationCampaigns;
            Page<CampaignReportDto> infocampaigns;

            if (campaignApiRequest.getCampaignId() != null
                    && !campaignApiRequest.getCampaignId().isEmpty()) {

                informationCampaigns = campaignRepository.findCampaignByIdAdvertiser(
                        campaignApiRequest.getCampaignId(),
                        campaignApiRequest.getStartDate(),
                        campaignApiRequest.getEndDate(),
                        Long.valueOf(request.getHeader("userId"))

                );

            } else {

                infocampaigns = campaignRepository.findAllCampaignWithDateAdvertiser(
                        campaignApiRequest.getStartDate(),
                        campaignApiRequest.getEndDate(),
                        Long.valueOf(request.getHeader("userId")),
                        pageable
                );
                HashMap<Object,Object> map=new HashMap<>();
                map.put("Status",200);
                map.put("data",infocampaigns);
                map.put("message","campaign data fetched successfully");
                return map;
            }

            HashMap<Object,Object> map=new HashMap<>();
            map.put("Status",200);
            map.put("data",informationCampaigns);
            map.put("message","campaign data fetched successfully");
            return map;
        } else if (roleHelper.isAccountManager()) {

            List<CampaignReportDto> informationCampaigns;
            Page<CampaignReportDto> infocampaigns;
            List<Long> advertiser_id =   adminRepository.findAdvertiserIdsByAccountManagerId(Long.valueOf(request.getHeader("userId")));


            if (campaignApiRequest.getCampaignId() != null
                    && !campaignApiRequest.getCampaignId().isEmpty()) {

                informationCampaigns = campaignRepository.AcountmanagerCampaingWithID(
                        campaignApiRequest.getCampaignId(),
                        campaignApiRequest.getStartDate(),
                        campaignApiRequest.getEndDate()
                );

            } else {

                infocampaigns = campaignRepository.findAllCampaignAccountManagerWithDate(
                        Long.valueOf(request.getHeader("userId")),
                        advertiser_id,
                        campaignApiRequest.getStartDate(),
                        campaignApiRequest.getEndDate(),
                        pageable
                );
                HashMap<Object,Object> map=new HashMap<>();
                map.put("Status",200);
                map.put("data",infocampaigns);
                map.put("message","campaign data fetched successfully");
                return map;
            }
            HashMap<Object,Object> map=new HashMap<>();
            map.put("Status",200);
            map.put("data",informationCampaigns);
            map.put("message","campaign data fetched successfully");
            return map;
        }
        else
        {

            if(request.getHeader("advertiserId") != null)
            {
                List<CampaignReportDto> informationCampaigns;
                Page<CampaignReportDto> infocampaigns;


                if (campaignApiRequest.getCampaignId() != null
                        && !campaignApiRequest.getCampaignId().isEmpty()) {

                    informationCampaigns = campaignRepository.findCampaignByIdUserWithAdvertiser(
                            campaignApiRequest.getCampaignId(),
                            campaignApiRequest.getStartDate(),
                            campaignApiRequest.getEndDate(),
                            Long.valueOf(request.getHeader("userId")),
                            Long.valueOf(request.getHeader("advertiserId"))
                    );

                } else {

                    infocampaigns = campaignRepository.findAllCampaignWithDateUserWithAdvertiser(
                            campaignApiRequest.getStartDate(),
                            campaignApiRequest.getEndDate(),
                            Long.valueOf(request.getHeader("userId")),
                            Long.valueOf(request.getHeader("advertiserId")),
                            pageable
                    );
                    HashMap<Object,Object> map=new HashMap<>();
                    map.put("Status",200);
                    map.put("data",infocampaigns);
                    map.put("message","campaign data fetched successfully");
                    return map;
                }
                HashMap<Object,Object> map=new HashMap<>();
                map.put("Status",200);
                map.put("data",informationCampaigns);
                map.put("message","campaign data fetched successfully");
                return map;
            }
            else
            {
                List<CampaignReportDto> informationCampaigns;
                Page<CampaignReportDto> infocampaigns;

                if (campaignApiRequest.getCampaignId() != null
                        && !campaignApiRequest.getCampaignId().isEmpty()) {

                    informationCampaigns = campaignRepository.findCampaignByIdUserWithAgency(
                            campaignApiRequest.getCampaignId(),
                            campaignApiRequest.getStartDate(),
                            campaignApiRequest.getEndDate(),
                            Long.valueOf(request.getHeader("userId")),
                            Long.valueOf(request.getHeader("agencyId"))
                    );

                } else {

                    infocampaigns = campaignRepository.findAllCampaignWithDateUserWithAgency(
                            campaignApiRequest.getStartDate(),
                            campaignApiRequest.getEndDate(),
                            Long.valueOf(request.getHeader("userId")),
                            Long.valueOf(request.getHeader("agencyId")),
                            pageable
                    );
                    HashMap<Object,Object> map=new HashMap<>();
                    map.put("Status",200);
                    map.put("data",infocampaigns);
                    map.put("message","campaign data fetched successfully");
                    return map;
                }
                HashMap<Object,Object> map=new HashMap<>();
                map.put("Status",200);
                map.put("data",informationCampaigns);
                map.put("message","campaign data fetched successfully");
                return map;
            }
        }
    }


    @Override
    public ApiResponseCampaign getCampaignById(Long id,HttpServletRequest request) {

        Campaign campaign=findByIdOrThrow(id);

        return buildResponse(200, Collections.singletonList(mapToInfo(campaign)),"campaign data fetched successfully");
    }


    @Override
    public ApiResponseCampaign updateCampaignById(Long id, ApiRequestCampaign apiRequestCampaign, HttpServletRequest request) {

        Campaign campaign=findByIdOrThrow(id);

        campaign.setRadiusUnit(apiRequestCampaign.getRadiusUnit());
        campaign.setFileName(apiRequestCampaign.getFileName());
        campaign.setHyperlocalType(apiRequestCampaign.getHyperlocalType());
        campaign.setExterndName(apiRequestCampaign.getExterndName());
        campaign.setCampaignType(apiRequestCampaign.getCampaignType());
        campaign.setTargetCpc(apiRequestCampaign.getTargetCpc());
        campaign.setMmpName(apiRequestCampaign.getMmpName());
        campaign.setActualPrice(apiRequestCampaign.getActualPrice());
        campaign.setMmpId(apiRequestCampaign.getMmpId());
        campaign.setDeals(apiRequestCampaign.getDeals());
        campaign.setAppWebId(apiRequestCampaign.getAppWebId());
        campaign.setAppWebName(apiRequestCampaign.getAppWebName());
        campaign.setCustomerId(apiRequestCampaign.getCustomerId());
        campaign.setPagePosition(apiRequestCampaign.getPagePosition());
        campaign.setSubId(apiRequestCampaign.getSubId());
        campaign.setDeviceId(apiRequestCampaign.getDeviceId());
        campaign.setExcludeAdsTxt(apiRequestCampaign.getExcludeAdsTxt());
        campaign.setActivateTime(apiRequestCampaign.getActivateTime());
        campaign.setExpireTime(apiRequestCampaign.getExpireTime());
        campaign.setCost(apiRequestCampaign.getCost());
        campaign.setAdDomain(apiRequestCampaign.getAdDomain());
        campaign.setClicks(apiRequestCampaign.getClicks());
        campaign.setBanners(apiRequestCampaign.getBanners());
        campaign.setVideos(apiRequestCampaign.getVideos());
        campaign.setAudios(apiRequestCampaign.getAudios());
        campaign.setOsversionOption(apiRequestCampaign.getOsversionOption());
        campaign.setNatives(apiRequestCampaign.getNatives());
        campaign.setRules(apiRequestCampaign.getRules());
        campaign.setBidShading(apiRequestCampaign.getBidShading());
        campaign.setDayPartingUtc(apiRequestCampaign.getDayPartingUtc());
        campaign.setCapspec(apiRequestCampaign.getCapspec());
        campaign.setCapcount(apiRequestCampaign.getCapcount());
        campaign.setCapexpire(apiRequestCampaign.getCapexpire());
        campaign.setCapunit(apiRequestCampaign.getCapunit());
        campaign.setLocation(apiRequestCampaign.getLocation());
        campaign.setExcludeAdsTxt(apiRequestCampaign.getExcludeAdsTxt());
        campaign.setForensiq(apiRequestCampaign.getForensiq());
        campaign.setDailyCost(apiRequestCampaign.getDailyCost());
        campaign.setUpdatedAt(apiRequestCampaign.getUpdatedAt());
        campaign.setCreatedAt(apiRequestCampaign.getCreatedAt());
        campaign.setDeletedAt(apiRequestCampaign.getDeletedAt());
        campaign.setHourlyCost(apiRequestCampaign.getHourlyCost());
        campaign.setExchanges(apiRequestCampaign.getExchanges());
        campaign.setRegions(apiRequestCampaign.getRegions());
        campaign.setTargetId(apiRequestCampaign.getTargetId());
        campaign.setSpendrate(apiRequestCampaign.getSpendrate());
        campaign.setPixels(apiRequestCampaign.getPixels());
        campaign.setWins(apiRequestCampaign.getWins());
        campaign.setBids(apiRequestCampaign.getBids());
        campaign.setName(apiRequestCampaign.getName());
        campaign.setStatus(apiRequestCampaign.getStatus());
        campaign.setConversionType(apiRequestCampaign.getConversionType());
        campaign.setTotalBudget(apiRequestCampaign.getTotalBudget());
        campaign.setBid(apiRequestCampaign.getBid());
        campaign.setShard(apiRequestCampaign.getShard());
        campaign.setTargetDirect(apiRequestCampaign.getTargetDirect());
        campaign.setOptMade(apiRequestCampaign.getOptMade());
        campaign.setOptSupply(apiRequestCampaign.getOptSupply());
        campaign.setAudioType(apiRequestCampaign.getAudioType());
        campaign.setPrice(apiRequestCampaign.getPrice());
        campaign.setIabCategory(apiRequestCampaign.getIabCategory());
        campaign.setCpmBid(apiRequestCampaign.getCpmBid());
        campaign.setFlightDate(apiRequestCampaign.getFlightDate());
        campaign.setNativeAds(apiRequestCampaign.getNativeAds());
        campaign.setUsebid(apiRequestCampaign.getUsebid());
        campaign.setCrossDevice(apiRequestCampaign.getCrossDevice());
        campaign.setAllTime(apiRequestCampaign.getAllTime());
        campaign.setImpressionCap(apiRequestCampaign.getImpressionCap());
        campaign.setFlightStartdate(apiRequestCampaign.getFlightStartdate());
        campaign.setFlightEnddate(apiRequestCampaign.getFlightEnddate());
        campaign.setServiceProvider(apiRequestCampaign.getServiceProvider());
        campaign.setOptimize(apiRequestCampaign.getOptimize());
        campaign.setDollarGoal(apiRequestCampaign.getDollarGoal());
        campaign.setDollarGoal1(apiRequestCampaign.getDollarGoal1());
        campaign.setGoalStatus(apiRequestCampaign.getGoalStatus());
        campaign.setPrimaryConversion(apiRequestCampaign.getPrimaryConversion());
        campaign.setTrackConversions(apiRequestCampaign.getTrackConversions());
        campaign.setClick_through_conversion(apiRequestCampaign.getClick_through_conversion());
        campaign.setView_through_conversion(apiRequestCampaign.getView_through_conversion());
        campaign.setLookBackWindow(apiRequestCampaign.getLookBackWindow());
        campaign.setLookBackWindow1(apiRequestCampaign.getLookBackWindow1());
        campaign.setOptimizeDomain(apiRequestCampaign.getOptimizeDomain());
        campaign.setOptimizationSettings(apiRequestCampaign.getOptimizationSettings());
        campaign.setMinimumBid(apiRequestCampaign.getMinimumBid());
        campaign.setBidStep(apiRequestCampaign.getBidStep());
        campaign.setImpressionThreshold(apiRequestCampaign.getImpressionThreshold());
        campaign.setSmartDisable(apiRequestCampaign.getSmartDisable());
        campaign.setLearnBudget(apiRequestCampaign.getLearnBudget());
        campaign.setSmartGoalType(apiRequestCampaign.getSmartGoalType());
        campaign.setConversionAt(apiRequestCampaign.getConversionAt());
        campaign.setChromePrivacy(apiRequestCampaign.getChromePrivacy());
        campaign.setSandboxAttribution(apiRequestCampaign.getSandboxAttribution());
        campaign.setCountConversion(apiRequestCampaign.getCountConversion());
        campaign.setConversionUser(apiRequestCampaign.getConversionUser());
        campaign.setMeasureViewability(apiRequestCampaign.getMeasureViewability());
        campaign.setProvider(apiRequestCampaign.getProvider());
        campaign.setStandard(apiRequestCampaign.getStandard());
        campaign.setSamplingRate(apiRequestCampaign.getSamplingRate());
        campaign.setAdvancedVideo(apiRequestCampaign.getAdvancedVideo());
        campaign.setAdvancedAudio(apiRequestCampaign.getAdvancedAudio());
        campaign.setPageFold(apiRequestCampaign.getPageFold());
        campaign.setImpressionType(apiRequestCampaign.getImpressionType());
        campaign.setBrandProduction(apiRequestCampaign.getBrandProduction());
        campaign.setCaptureClicks(apiRequestCampaign.getCaptureClicks());
        campaign.setCaptureConversion(apiRequestCampaign.getCaptureConversion());
        campaign.setAddOptimization(apiRequestCampaign.getAddOptimization());
        campaign.setGoalStr(apiRequestCampaign.getGoalStr());
        campaign.setEvalutionGroup(apiRequestCampaign.getEvalutionGroup());
        campaign.setEvalutionPeriod(apiRequestCampaign.getEvalutionPeriod());
        campaign.setSampleSizeValue(apiRequestCampaign.getSampleSizeValue());
        campaign.setSampleValue(apiRequestCampaign.getSampleValue());
        campaign.setControlGroupSize(apiRequestCampaign.getControlGroupSize());
        campaign.setControlGroupSov(apiRequestCampaign.getControlGroupSov());
        campaign.setNotes(apiRequestCampaign.getNotes());
        campaign.setComplete_25(apiRequestCampaign.getComplete_25());
        campaign.setComplete_50(apiRequestCampaign.getComplete_50());
        campaign.setComplete_75(apiRequestCampaign.getComplete_75());
        campaign.setComplete_100(apiRequestCampaign.getComplete_100());
        campaign.setConversion(apiRequestCampaign.getConversion());
        campaign.setBlockedCategory(apiRequestCampaign.getBlockedCategory());
        campaign.setBlockedAdvertiser(apiRequestCampaign.getBlockedAdvertiser());
        campaign.setBidshadingMultiplier(apiRequestCampaign.getBidshadingMultiplier());
        campaign.setBidMultiplier(apiRequestCampaign.getBidMultiplier());
        campaign.setMmpImpressionTrackingUrl(apiRequestCampaign.getMmpImpressionTrackingUrl());
        campaign.setMmpClickTrackingUrl(apiRequestCampaign.getMmpClickTrackingUrl());
        campaign.setDestinationUrl(apiRequestCampaign.getDestinationUrl());
        campaign.setImpressionTrackingUrl(apiRequestCampaign.getImpressionTrackingUrl());


        CampaignVideos campaignVideos = apiRequestCampaign.getCampaignVideos();
        if (campaignVideos != null)
        {
            CampaignVideos existingCampaignVideos=campaignVideosRepository.findByCampaignId(campaign.getId());
            if(existingCampaignVideos!=null)
            {
                existingCampaignVideos.setCampaign(campaign);
                existingCampaignVideos.setPlacementType(campaignVideos.getPlacementType());
                existingCampaignVideos.setRollPosition(campaignVideos.getRollPosition());
                existingCampaignVideos.setPlayerSize(campaignVideos.getPlayerSize());
                existingCampaignVideos.setSkippableAds(campaignVideos.getSkippableAds());
                existingCampaignVideos.setPlaybackMethod(campaignVideos.getPlaybackMethod());
                existingCampaignVideos.setRewardStatus(campaignVideos.getRewardStatus());
                existingCampaignVideos.setOrientationMatching(campaignVideos.getOrientationMatching());
                existingCampaignVideos.setAudienceCapture(campaignVideos.getAudienceCapture());
                existingCampaignVideos.setAudio(campaignVideos.getAudio());
                campaignVideosRepository.save(existingCampaignVideos);
            }
            else
            {
                campaignVideos.setCampaign(campaign);
                campaignVideosRepository.save(campaignVideos);
            }

        }

        CampaignTargetDevices campaignTargetDevices = apiRequestCampaign.getCampaignTargetDevices();

        if(campaignTargetDevices!=null)
        {
            CampaignTargetDevices existingCampaignTargetDevices=campaignTargetDevicesRepository.findByCampaignId(campaign.getId());
            if(existingCampaignTargetDevices!=null) {

                existingCampaignTargetDevices.setCampaign(campaign);
                existingCampaignTargetDevices.setCarrier(campaignTargetDevices.getCarrier());
                existingCampaignTargetDevices.setBrowserOption(campaignTargetDevices.getBrowserOption());
                existingCampaignTargetDevices.setBrowsers(campaignTargetDevices.getBrowsers());
                existingCampaignTargetDevices.setBrowserLanguageOption(campaignTargetDevices.getBrowserLanguageOption());
                existingCampaignTargetDevices.setBrowserLanguages(campaignTargetDevices.getBrowserLanguages());
                existingCampaignTargetDevices.setModelOption(campaignTargetDevices.getModelOption());
                existingCampaignTargetDevices.setDeviceType(campaignTargetDevices.getDeviceType());
                existingCampaignTargetDevices.setDesktop(campaignTargetDevices.getDesktop());
                existingCampaignTargetDevices.setPhone(campaignTargetDevices.getPhone());
                existingCampaignTargetDevices.setTablet(campaignTargetDevices.getTablet());
                existingCampaignTargetDevices.setConnectedTv(campaignTargetDevices.getConnectedTv());
                existingCampaignTargetDevices.setIabWhitelist(campaignTargetDevices.getIabWhitelist());
                existingCampaignTargetDevices.setDeviceTypeList(campaignTargetDevices.getDeviceTypeList());
                existingCampaignTargetDevices.setMake(campaignTargetDevices.getMake());
                existingCampaignTargetDevices.setAll_makes(campaignTargetDevices.getAll_makes());
                existingCampaignTargetDevices.setModel(campaignTargetDevices.getModel());
                campaignTargetDevicesRepository.save(existingCampaignTargetDevices);
            }
            else {
                campaignTargetDevices.setCampaign(campaign);
                campaignTargetDevicesRepository.save(campaignTargetDevices);
            }
        }

        Pacing pacing = apiRequestCampaign.getPacing();

        if(pacing != null)
        {
            Pacing existingPacing = pacingRepository.findByCampaignId(campaign.getId());

            if(existingPacing!=null) {

                existingPacing.setCampaign(campaign);
                existingPacing.setUpdatestatus(pacing.getUpdatestatus());
                existingPacing.setPacingstatus(pacing.getPacingstatus());
                existingPacing.setPacingtype(pacing.getPacingtype());
                existingPacing.setPacingMode(pacing.getPacingMode());
                existingPacing.setFlightDate(pacing.getFlightDate());
                existingPacing.setFlightStartDate(pacing.getFlightStartDate());
                existingPacing.setFlightEndDate(pacing.getFlightEndDate());
                pacingRepository.save(existingPacing);

            }
            else
            {
                pacing.setCampaign(campaign);
                pacingRepository.save(pacing);
            }

        }

        Set<CampaignInventory> campaignInventories=apiRequestCampaign.getCampaignInventories();

        if(campaignInventories!=null && !campaignInventories.isEmpty())
        {

            campaign.getCampaignInventories().clear();
            Set<CampaignInventory> campaignInventory=campaignInventories
                    .stream().map(req->{

                        CampaignInventory inventory=mapToCampaignInventory(req);
                        inventory.setCampaign(campaign);
                        return inventory;
                    }).collect(Collectors.toSet());
            campaignInventoryRepository.saveAll(campaignInventory);
        }

        Set<CampaignConversionEvent> campaignConversionEvent=apiRequestCampaign.getCampaignConversionEvents();
        campaign.getCampaignConversionEvents().clear();
        if(campaignConversionEvent!=null && !campaignConversionEvent.isEmpty())
        {
            Set<CampaignConversionEvent> campaignConversionEvents=campaignConversionEvent
                    .stream().map(req->{

                        CampaignConversionEvent event=mapToCampaignConversionEvent(req);
                        event.setCampaign(campaign);
                        return event;
                    }).collect(Collectors.toSet());
            campaignConversionEventRepository.saveAll(campaignConversionEvents);
        }

        Set<CampaignOsVersions> campaignOsVersions=apiRequestCampaign.getCampaignOsVersions();

        if(campaignOsVersions!=null && !campaignOsVersions.isEmpty())
        {
            campaign.getCampaignOsVersions().clear();

            Set<CampaignOsVersions> campaignOsVersionsSet=campaignOsVersions.stream()
                    .map(req->{

                        CampaignOsVersions osVersions=mapToCampaignOsVersions(req);
                        osVersions.setCampaign(campaign);
                        return osVersions;
                    }).collect(Collectors.toSet());
            campaignOsVersionsRepository.saveAll(campaignOsVersionsSet);
        }

        Set<CampaignDomain> campaignDomains=apiRequestCampaign.getCampaignDomains();

        if(campaignDomains!=null && !campaignDomains.isEmpty())
        {
            campaign.getCampaignDomains().clear();
            Set<CampaignDomain> campaignDomain=campaignDomains
                    .stream().map(req->{

                        CampaignDomain domain=mapToCampaignDomain(req);
                        domain.setCampaign(campaign);
                        return domain;
                    }).collect(Collectors.toSet());
            campaignDomainRepository.saveAll(campaignDomain);
        }

        Set<CampaignGeoLocations> campaignGeoLocations=apiRequestCampaign.getCampaignGeoLocations();

        if(campaignGeoLocations!=null && !campaignGeoLocations.isEmpty())
        {
            campaign.getCampaignGeoLocations().clear();
            Set<CampaignGeoLocations> campaignGeoLocation=campaignGeoLocations
                    .stream().map(req->{

                        CampaignGeoLocations location=mapToCampaignGeoLocations(req);
                        location.setCampaign(campaign);
                        return location;
                    }).collect(Collectors.toSet());
            campaignGeoLocationsRepository.saveAll(campaignGeoLocation);
        }

        Set<CampaignLocations> campaignLocations=apiRequestCampaign.getCampaignLocations();

        if(campaignLocations!=null && !campaignLocations.isEmpty())
        {
            campaign.getCampaignLocations().clear();
            Set<CampaignLocations> campaignLocation=campaignLocations
                    .stream().map(req->{

                        CampaignLocations location=mapToCampaignLocations(req);
                        location.setCampaign(campaign);
                        return location;
                    }).collect(Collectors.toSet());
            campaignLocationsRepository.saveAll(campaignLocation);
        }

        if(apiRequestCampaign.getCampaignGeoLocations()!=null && !apiRequestCampaign.getCampaignGeoLocations().isEmpty()) {
            campaignTargetGeoRepository.deleteByCampaignId(id);
            dataTransferToCampaignTargetGeoRepository(id);
        }

        if(apiRequestCampaign.getCreativeId()!=null && !apiRequestCampaign.getCreativeId().isEmpty())
        {
            creativesServiceImpl.linkToCampaign(new ApiRequestLinkToCampaign(new ArrayList<>(List.of(id)),apiRequestCampaign.getCreativeId()),request );

        }

        Campaign updatedCampaign=campaignRepository.save(campaign);

        auditLogServiceImpl.auditlogsave("campaign",updatedCampaign.getId(), Long.valueOf(request.getHeader("userId")),"campaign Update",apiRequestCampaign);


        return  buildResponse(200,Collections.singletonList(mapToInfo(updatedCampaign)),"Campaign updated successfully");

    }

    private CampaignDomain mapToCampaignDomain(CampaignDomain req) {

        CampaignDomain campaignDomain=new CampaignDomain();
        campaignDomain.setDomainListId(req.getDomainListId());
        campaignDomain.setName(req.getName());
        campaignDomain.setListType(req.getListType());
        campaignDomain.setDomainListCount(req.getDomainListCount());
        campaignDomain.setDomains(req.getDomains());
        campaignDomain.setFileData(req.getFileData());
        campaignDomain.setChecked(req.getChecked());
        return campaignDomain;
    }

    private CampaignInventory mapToCampaignInventory(CampaignInventory req) {

        CampaignInventory campaignInventory=new CampaignInventory();
        campaignInventory.setDomainappname(req.getDomainappname());
        campaignInventory.setDomainappid(req.getDomainappid());
        campaignInventory.setAppstorename(req.getAppstorename());
        campaignInventory.setCpmbidrange(req.getCpmbidrange());
        campaignInventory.setExchanges(req.getExchanges());
        return campaignInventory;
    }

    private CampaignLocations mapToCampaignLocations(CampaignLocations req) {

        CampaignLocations campaignLocations=new CampaignLocations();
        campaignLocations.setCountryId(req.getCountryId());
        campaignLocations.setSelectAll(req.getSelectAll());
        campaignLocations.setStates(req.getStates());
        campaignLocations.setCities(req.getCities());
        return campaignLocations;
    }


    private CampaignGeoLocations mapToCampaignGeoLocations(CampaignGeoLocations req) {

        CampaignGeoLocations campaignGeoLocations=new CampaignGeoLocations();
        campaignGeoLocations.setAddress(req.getAddress());
        campaignGeoLocations.setTarget(req.getTarget());
        campaignGeoLocations.setLatitude(req.getLatitude());
        campaignGeoLocations.setLongitude(req.getLongitude());
        campaignGeoLocations.setRadius(req.getRadius());

        return campaignGeoLocations;
    }

    private CampaignOsVersions mapToCampaignOsVersions(CampaignOsVersions req) {

        CampaignOsVersions campaignOsVersions = new CampaignOsVersions();
        campaignOsVersions.setMaxVersion(req.getMaxVersion());
        campaignOsVersions.setMinVersion(req.getMinVersion());
        campaignOsVersions.setOstype(req.getOstype());
        return campaignOsVersions;
    }

    @Override
    public Object updateStatus(UpdateStatusRequest request,HttpServletRequest httpServletRequest)
    {


        Campaign campaign=findByIdOrThrow(request.getAttributeId());


        String roleName=roleRepository.getRoleName(campaign.getCreatedUserId());

        if(roleName.equalsIgnoreCase("Advertiser"))
        {


            Billing billing=billingRepository.findByUserId(campaign.getCreatedUserId()).orElse(null);

            if(billing==null)
            {
                return buildResponse(404,List.of(),"Billing not found for the selected advertiser");
            }

            double availableFund= billing.getAvailableFund()-campaign.getTotalBudget();





           if(campaign.getBillingStatus()!=1) {

               if (availableFund > 0) {

                   campaign.setBillingStatus(1);
                   campaignRepository.save(campaign);

                   billing.setAvailableFund(availableFund);
                   billingRepository.save(billing);

                   BillingHistory billingHistory = new BillingHistory();
                   billingHistory.setUserId(billing.getUserId());
                   billingHistory.setCampaignName(campaign.getName());
                   billingHistory.setFundSub(campaign.getTotalBudget());
                   billingHistory.setAvailableFund(availableFund);
                   billingHistory.setUserName(userRepository.findUsersEmail(campaign.getCreatedUserId()));
                   billingHistory.setTotalFund(billing.getTotalFund());
                   billingHistory.setStatus(Status.APPROVED);
                   billingHistory.setCampaignId(campaign.getId());
                   billingHistoryRepository.save(billingHistory);


                   campaign.setPlatformFee(request.getPlatformFee());
                   campaign.setStatus(request.getStatus());
                   Campaign updatedStatus = campaignRepository.save(campaign);

                   List<Long> creativeIds = updatedStatus.getLinkedAds();

                   for (Long id : creativeIds) {
                       Creatives creative = findByIdOrThrowcreatives(id);
                       creative.setStatus("APPROVED");
                   }

                   return buildResponse(200, Collections.singletonList(mapToInfo(updatedStatus)), "Campaign updated successfully");
               } else {
                   Billing exitsBilling = billingRepository.findByUserId(campaign.getCreatedUserId()).orElse(null);

                   if (exitsBilling == null) {
                       return buildResponse(404, List.of(), "Billing not found for the selected advertiser");
                   }

                   exitsBilling.setStatus(Status.PENDING);
                   billingRepository.save(exitsBilling);
                   InformationCampaign informationCampaign = mapper.map(campaign, InformationCampaign.class);
                   informationCampaign.setAvailableFund(true);
                   return buildResponse(200, Collections.singletonList(informationCampaign), "The selected advertiser's campaign budget is insufficient to run. Please update the advertiser's fund.");
               }
           }

       }

       if(request.getStatus().equalsIgnoreCase("runnable"))
       {
           campaign.setBillingStatus(1);
           campaignRepository.save(campaign);
       }

        campaign.setPlatformFee(request.getPlatformFee());
        campaign.setStatus(request.getStatus());
        Campaign updatedStatus = campaignRepository.save(campaign);

        List<Long> creativeIds = updatedStatus.getLinkedAds();

        for(Long id:creativeIds){
            Creatives creative =  findByIdOrThrowcreatives(id);
            creative.setStatus("APPROVED");
        }

        auditLogServiceImpl.auditlogsave("campaign",request.getAttributeId(),request.getUserId(),"campaign status update",request);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedStatus)),"Campaign updated successfully");

    }

    @Override
    public Object createCampaign(ApiRequestCampaign apiRequestCampaign, HttpServletRequest request) {


        Campaign campaign=new Campaign();

        if(roleHelper.isAgency()) {

            campaign.setAgencyId(Long.parseLong(request.getHeader("userId")));
        }
        else if (roleHelper.isAdvertiser())
        {
            campaign.setAdvertiserId(Long.parseLong(request.getHeader("userId")));
            campaign.setAgencyId(Long.parseLong(request.getHeader("agencyId")));
        }
        else if (!roleHelper.isSystemRole()) {

            if (request.getHeader("advertiserId")!=null){
                campaign.setUserId(Long.parseLong(request.getHeader("userId")));
                campaign.setAgencyId(Long.parseLong(request.getHeader("agencyId")));
                campaign.setAdvertiserId(Long.parseLong(request.getHeader("advertiserId")));
            }
            else{
                campaign.setUserId(Long.parseLong(request.getHeader("userId")));
                campaign.setAgencyId(Long.parseLong(request.getHeader("agencyId")));

            }

        }

        campaign.setCreatedUserId(Long.parseLong(request.getHeader("userId")));




        campaign.setRadiusUnit(apiRequestCampaign.getRadiusUnit());
        campaign.setFileName(apiRequestCampaign.getFileName());
        campaign.setHyperlocalType(apiRequestCampaign.getHyperlocalType());
        campaign.setExterndName(apiRequestCampaign.getExterndName());
        campaign.setCampaignType(apiRequestCampaign.getCampaignType());
        campaign.setTargetCpc(apiRequestCampaign.getTargetCpc());
        campaign.setMmpName(apiRequestCampaign.getMmpName());
        campaign.setActualPrice(apiRequestCampaign.getActualPrice());
        campaign.setMmpId(apiRequestCampaign.getMmpId());
        campaign.setDeals(apiRequestCampaign.getDeals());
        campaign.setAppWebId(apiRequestCampaign.getAppWebId());
        campaign.setAppWebName(apiRequestCampaign.getAppWebName());
        campaign.setCustomerId(apiRequestCampaign.getCustomerId());
        campaign.setPagePosition(apiRequestCampaign.getPagePosition());
        campaign.setSubId(apiRequestCampaign.getSubId());
        campaign.setDeviceId(apiRequestCampaign.getDeviceId());
        campaign.setExcludeAdsTxt(apiRequestCampaign.getExcludeAdsTxt());
        campaign.setActivateTime(apiRequestCampaign.getActivateTime());
        campaign.setExpireTime(apiRequestCampaign.getExpireTime());
        campaign.setCost(apiRequestCampaign.getCost());
        campaign.setAdDomain(apiRequestCampaign.getAdDomain());
        campaign.setClicks(apiRequestCampaign.getClicks());
        campaign.setImpressionType(apiRequestCampaign.getImpressionType());
        campaign.setBanners(apiRequestCampaign.getBanners());
        campaign.setVideos(apiRequestCampaign.getVideos());
        campaign.setAudios(apiRequestCampaign.getAudios());
        campaign.setOsversionOption(apiRequestCampaign.getOsversionOption());
        campaign.setNatives(apiRequestCampaign.getNatives());
        campaign.setRules(apiRequestCampaign.getRules());
        campaign.setBidShading(apiRequestCampaign.getBidShading());
        campaign.setDayPartingUtc(apiRequestCampaign.getDayPartingUtc());
        campaign.setCapspec(apiRequestCampaign.getCapspec());
        campaign.setCapcount(apiRequestCampaign.getCapcount());
        campaign.setCapexpire(apiRequestCampaign.getCapexpire());
        campaign.setCapunit(apiRequestCampaign.getCapunit());
        campaign.setLocation(apiRequestCampaign.getLocation());
        campaign.setExcludeAdsTxt(apiRequestCampaign.getExcludeAdsTxt());
        campaign.setForensiq(apiRequestCampaign.getForensiq());
        campaign.setDailyCost(apiRequestCampaign.getDailyCost());
        campaign.setUpdatedAt(apiRequestCampaign.getUpdatedAt());
        campaign.setCreatedAt(apiRequestCampaign.getCreatedAt());
        campaign.setDeletedAt(apiRequestCampaign.getDeletedAt());
        campaign.setHourlyCost(apiRequestCampaign.getHourlyCost());
        campaign.setExchanges(apiRequestCampaign.getExchanges());
        campaign.setRegions(apiRequestCampaign.getRegions());
        campaign.setTargetId(apiRequestCampaign.getTargetId());
        campaign.setSpendrate(apiRequestCampaign.getSpendrate());
        campaign.setPixels(apiRequestCampaign.getPixels());
        campaign.setWins(apiRequestCampaign.getWins());
        campaign.setBids(apiRequestCampaign.getBids());
        campaign.setName(apiRequestCampaign.getName());
        campaign.setStatus(apiRequestCampaign.getStatus());
        campaign.setConversionType(apiRequestCampaign.getConversionType());
        campaign.setTotalBudget(apiRequestCampaign.getTotalBudget());
        campaign.setBid(apiRequestCampaign.getBid());
        campaign.setShard(apiRequestCampaign.getShard());
        campaign.setTargetDirect(apiRequestCampaign.getTargetDirect());
        campaign.setOptMade(apiRequestCampaign.getOptMade());
        campaign.setOptSupply(apiRequestCampaign.getOptSupply());
        campaign.setAudioType(apiRequestCampaign.getAudioType());
        campaign.setPrice(apiRequestCampaign.getPrice());
        campaign.setIabCategory(apiRequestCampaign.getIabCategory());
        campaign.setCpmBid(apiRequestCampaign.getCpmBid());
        campaign.setFlightDate(apiRequestCampaign.getFlightDate());
        campaign.setNativeAds(apiRequestCampaign.getNativeAds());
        campaign.setUsebid(apiRequestCampaign.getUsebid());
        campaign.setCrossDevice(apiRequestCampaign.getCrossDevice());
        campaign.setAllTime(apiRequestCampaign.getAllTime());
        campaign.setImpressionCap(apiRequestCampaign.getImpressionCap());
        campaign.setFlightStartdate(apiRequestCampaign.getFlightStartdate());
        campaign.setFlightEnddate(apiRequestCampaign.getFlightEnddate());
        campaign.setServiceProvider(apiRequestCampaign.getServiceProvider());
        campaign.setOptimize(apiRequestCampaign.getOptimize());
        campaign.setDollarGoal(apiRequestCampaign.getDollarGoal());
        campaign.setDollarGoal1(apiRequestCampaign.getDollarGoal1());
        campaign.setGoalStatus(apiRequestCampaign.getGoalStatus());
        campaign.setPrimaryConversion(apiRequestCampaign.getPrimaryConversion());
        campaign.setTrackConversions(apiRequestCampaign.getTrackConversions());
        campaign.setClick_through_conversion(apiRequestCampaign.getClick_through_conversion());
        campaign.setView_through_conversion(apiRequestCampaign.getView_through_conversion());
        campaign.setLookBackWindow(apiRequestCampaign.getLookBackWindow());
        campaign.setLookBackWindow1(apiRequestCampaign.getLookBackWindow1());
        campaign.setOptimizeDomain(apiRequestCampaign.getOptimizeDomain());
        campaign.setOptimizationSettings(apiRequestCampaign.getOptimizationSettings());
        campaign.setMinimumBid(apiRequestCampaign.getMinimumBid());
        campaign.setBidStep(apiRequestCampaign.getBidStep());
        campaign.setImpressionThreshold(apiRequestCampaign.getImpressionThreshold());
        campaign.setSmartDisable(apiRequestCampaign.getSmartDisable());
        campaign.setLearnBudget(apiRequestCampaign.getLearnBudget());
        campaign.setSmartGoalType(apiRequestCampaign.getSmartGoalType());
        campaign.setConversionAt(apiRequestCampaign.getConversionAt());
        campaign.setChromePrivacy(apiRequestCampaign.getChromePrivacy());
        campaign.setSandboxAttribution(apiRequestCampaign.getSandboxAttribution());
        campaign.setCountConversion(apiRequestCampaign.getCountConversion());
        campaign.setConversionUser(apiRequestCampaign.getConversionUser());
        campaign.setMeasureViewability(apiRequestCampaign.getMeasureViewability());
        campaign.setProvider(apiRequestCampaign.getProvider());
        campaign.setStandard(apiRequestCampaign.getStandard());
        campaign.setSamplingRate(apiRequestCampaign.getSamplingRate());
        campaign.setAdvancedVideo(apiRequestCampaign.getAdvancedVideo());
        campaign.setAdvancedAudio(apiRequestCampaign.getAdvancedAudio());
        campaign.setPageFold(apiRequestCampaign.getPageFold());
        campaign.setBrandProduction(apiRequestCampaign.getBrandProduction());
        campaign.setCaptureClicks(apiRequestCampaign.getCaptureClicks());
        campaign.setCaptureConversion(apiRequestCampaign.getCaptureConversion());
        campaign.setAddOptimization(apiRequestCampaign.getAddOptimization());
        campaign.setGoalStr(apiRequestCampaign.getGoalStr());
        campaign.setEvalutionGroup(apiRequestCampaign.getEvalutionGroup());
        campaign.setEvalutionPeriod(apiRequestCampaign.getEvalutionPeriod());
        campaign.setSampleSizeValue(apiRequestCampaign.getSampleSizeValue());
        campaign.setSampleValue(apiRequestCampaign.getSampleValue());
        campaign.setControlGroupSize(apiRequestCampaign.getControlGroupSize());
        campaign.setControlGroupSov(apiRequestCampaign.getControlGroupSov());
        campaign.setNotes(apiRequestCampaign.getNotes());
        campaign.setComplete_25(apiRequestCampaign.getComplete_25());
        campaign.setComplete_50(apiRequestCampaign.getComplete_50());
        campaign.setComplete_75(apiRequestCampaign.getComplete_75());
        campaign.setComplete_100(apiRequestCampaign.getComplete_100());
        campaign.setConversion(apiRequestCampaign.getConversion());
        campaign.setBlockedCategory(apiRequestCampaign.getBlockedCategory());
        campaign.setBlockedAdvertiser(apiRequestCampaign.getBlockedAdvertiser());
        campaign.setBidshadingMultiplier(apiRequestCampaign.getBidshadingMultiplier());
        campaign.setBidMultiplier(apiRequestCampaign.getBidMultiplier());
        campaign.setMmpImpressionTrackingUrl(apiRequestCampaign.getMmpImpressionTrackingUrl());
        campaign.setMmpClickTrackingUrl(apiRequestCampaign.getMmpClickTrackingUrl());
        campaign.setDestinationUrl(apiRequestCampaign.getDestinationUrl());
        campaign.setImpressionTrackingUrl(apiRequestCampaign.getImpressionTrackingUrl());
        Campaign savedCampaign=campaignRepository.save(campaign);


        CampaignVideos campaignVideos = apiRequestCampaign.getCampaignVideos();
        if (campaignVideos != null)
        {
            CampaignVideos newCampaignVideos = new CampaignVideos();

            newCampaignVideos.setCampaign(savedCampaign);
            newCampaignVideos.setPlacementType(campaignVideos.getPlacementType());
            newCampaignVideos.setRollPosition(campaignVideos.getRollPosition());
            newCampaignVideos.setPlayerSize(campaignVideos.getPlayerSize());
            newCampaignVideos.setSkippableAds(campaignVideos.getSkippableAds());
            newCampaignVideos.setPlaybackMethod(campaignVideos.getPlaybackMethod());
            newCampaignVideos.setRewardStatus(campaignVideos.getRewardStatus());
            newCampaignVideos.setOrientationMatching(campaignVideos.getOrientationMatching());
            newCampaignVideos.setAudienceCapture(campaignVideos.getAudienceCapture());
            newCampaignVideos.setAudio(campaignVideos.getAudio());
            CampaignVideos saved=campaignVideosRepository.save(newCampaignVideos);
            savedCampaign.setCampaignVideos(saved);

        }

        CampaignTargetDevices campaignTargetDevices = apiRequestCampaign.getCampaignTargetDevices();

        if(campaignTargetDevices!=null)
        {
            CampaignTargetDevices newCampaignTargetDevices=new CampaignTargetDevices();

            newCampaignTargetDevices.setCampaign(savedCampaign);
            newCampaignTargetDevices.setCarrier(campaignTargetDevices.getCarrier());
            newCampaignTargetDevices.setBrowserOption(campaignTargetDevices.getBrowserOption());
            newCampaignTargetDevices.setBrowsers(campaignTargetDevices.getBrowsers());
            newCampaignTargetDevices.setBrowserLanguageOption(campaignTargetDevices.getBrowserLanguageOption());
            newCampaignTargetDevices.setBrowserLanguages(campaignTargetDevices.getBrowserLanguages());
            newCampaignTargetDevices.setModelOption(campaignTargetDevices.getModelOption());
            newCampaignTargetDevices.setDeviceType(campaignTargetDevices.getDeviceType());
            newCampaignTargetDevices.setDesktop(campaignTargetDevices.getDesktop());
            newCampaignTargetDevices.setPhone(campaignTargetDevices.getPhone());
            newCampaignTargetDevices.setTablet(campaignTargetDevices.getTablet());
            newCampaignTargetDevices.setConnectedTv(campaignTargetDevices.getConnectedTv());
            newCampaignTargetDevices.setIabWhitelist(campaignTargetDevices.getIabWhitelist());
            newCampaignTargetDevices.setDeviceTypeList(campaignTargetDevices.getDeviceTypeList());
            newCampaignTargetDevices.setMake(campaignTargetDevices.getMake());
            newCampaignTargetDevices.setAll_makes(campaignTargetDevices.getAll_makes());
            newCampaignTargetDevices.setModel(campaignTargetDevices.getModel());
            CampaignTargetDevices saved=campaignTargetDevicesRepository.save(newCampaignTargetDevices);
            savedCampaign.setCampaignTargetDevices(saved);

        }

        Pacing pacing = apiRequestCampaign.getPacing();

        if(pacing != null)
        {
            Pacing newPacing = new Pacing();

            newPacing.setCampaign(savedCampaign);
            newPacing.setUpdatestatus(pacing.getUpdatestatus());
            newPacing.setPacingstatus(pacing.getPacingstatus());
            newPacing.setPacingtype(pacing.getPacingtype());
            newPacing.setPacingMode(pacing.getPacingMode());
            newPacing.setFlightDate(pacing.getFlightDate());
            newPacing.setFlightStartDate(pacing.getFlightStartDate());
            newPacing.setFlightEndDate(pacing.getFlightEndDate());
            Pacing saved=pacingRepository.save(newPacing);
            savedCampaign.setPacing(saved);

        }

        Set<CampaignInventory> campaignInventories=apiRequestCampaign.getCampaignInventories();

        if(campaignInventories!=null && !campaignInventories.isEmpty())
        {


            Set<CampaignInventory> campaignInventory=campaignInventories
                    .stream().map(req->{

                        CampaignInventory inventory=mapToCampaignInventory(req);
                        inventory.setCampaign(savedCampaign);
                        return inventory;
                    }).collect(Collectors.toSet());
            campaignInventoryRepository.saveAll(campaignInventory);
        }

        Set<CampaignConversionEvent> campaignConversionEvent=apiRequestCampaign.getCampaignConversionEvents();
        if(campaignConversionEvent!=null && !campaignConversionEvent.isEmpty())
        {
            Set<CampaignConversionEvent> campaignConversionEvents=campaignConversionEvent
                    .stream().map(req->{

                        CampaignConversionEvent event=mapToCampaignConversionEvent(req);
                        event.setCampaign(savedCampaign);
                        return event;
                    }).collect(Collectors.toSet());
            campaignConversionEventRepository.saveAll(campaignConversionEvents);
        }

        Set<CampaignOsVersions> campaignOsVersions=apiRequestCampaign.getCampaignOsVersions();

        if(campaignOsVersions!=null && !campaignOsVersions.isEmpty())
        {

            Set<CampaignOsVersions> campaignOsVersionsSet=campaignOsVersions.stream()
                    .map(req->{

                        CampaignOsVersions osVersions=mapToCampaignOsVersions(req);
                        osVersions.setCampaign(savedCampaign);
                        return osVersions;
                    }).collect(Collectors.toSet());
            campaignOsVersionsRepository.saveAll(campaignOsVersionsSet);
        }

        Set<CampaignDomain> campaignDomains=apiRequestCampaign.getCampaignDomains();

        if(campaignDomains!=null && !campaignDomains.isEmpty())
        {
            Set<CampaignDomain> campaignDomain=campaignDomains
                    .stream().map(req->{

                        CampaignDomain domain=mapToCampaignDomain(req);
                        domain.setCampaign(savedCampaign);
                        return domain;
                    }).collect(Collectors.toSet());
            campaignDomainRepository.saveAll(campaignDomain);
        }

        Set<CampaignGeoLocations> campaignGeoLocations=apiRequestCampaign.getCampaignGeoLocations();

        if(campaignGeoLocations!=null && !campaignGeoLocations.isEmpty())
        {
            Set<CampaignGeoLocations> campaignGeoLocation=campaignGeoLocations
                    .stream().map(req->{

                        CampaignGeoLocations location=mapToCampaignGeoLocations(req);
                        location.setCampaign(savedCampaign);
                        return location;
                    }).collect(Collectors.toSet());
            campaignGeoLocationsRepository.saveAll(campaignGeoLocation);
        }

        Set<CampaignLocations> campaignLocations=apiRequestCampaign.getCampaignLocations();

        if(campaignLocations!=null && !campaignLocations.isEmpty())
        {
            Set<CampaignLocations> campaignLocation=campaignLocations
                    .stream().map(req->{

                        CampaignLocations location=mapToCampaignLocations(req);
                        location.setCampaign(savedCampaign);
                        return location;
                    }).collect(Collectors.toSet());
            campaignLocationsRepository.saveAll(campaignLocation);
        }

        // end





        if(apiRequestCampaign.getCampaignGeoLocations()!=null && !apiRequestCampaign.getCampaignGeoLocations().isEmpty())
            dataTransferToCampaignTargetGeoRepository(savedCampaign.getId());


        if(apiRequestCampaign.getCreativeId()!=null && !apiRequestCampaign.getCreativeId().isEmpty())
        {

            creativesServiceImpl.linkToCampaign(new ApiRequestLinkToCampaign(new ArrayList<>(List.of(savedCampaign.getId())),apiRequestCampaign.getCreativeId()), request);
        }

        Campaign campaignData=campaignRepository.save(savedCampaign);

        //My try
        Pacing pacing1 = campaignData.getPacing();
        System.out.println("pacing1 = "+ pacing1);
        if(pacing1 != null && pacing1.getPacingstatus().equals("1")){

            System.out.println("inside the pacing if condition");

            LocalDateTime startDate = savedCampaign.getActivateTime();
            LocalDateTime endDate = savedCampaign.getExpireTime();

            long daysBetween = ChronoUnit.DAYS.between(startDate, endDate);

            if (daysBetween == 0) {
                daysBetween = 1;
            }

            Double campaignTotalBudget = savedCampaign.getTotalBudget();
            Double totalBudget = 0.0;
            Double dailyBudget = 0.0;
            Double hourlyBudget = 0.0;

            if(pacing1.getPacingMode().equals("1")){
                if(savedCampaign.getAllTime() != null && savedCampaign.getAllTime().equals("1") && pacing1.getFlightDate() != null && pacing1.getFlightDate().equals("1")){
                    System.out.println("inside the if condion : " + savedCampaign.getAllTime());
                    totalBudget = campaignTotalBudget * daysBetween;
                    dailyBudget = totalBudget;
                    hourlyBudget = dailyBudget/24;

                    savedCampaign.setTotalBudget(totalBudget);
                    savedCampaign.setBudgetLimitDaily(dailyBudget);
                    savedCampaign.setBudgetLimitHourly(hourlyBudget);
                    System.out.println("inside the if condion TotalBudget: " + hourlyBudget);
                    System.out.println("inside the if condion hourlyBudget: " + hourlyBudget);

                }
                else if(savedCampaign.getAllTime() != null && savedCampaign.getAllTime().equals("1") && pacing1.getFlightDate() != null && pacing1.getFlightDate().equals("0")){
                    savedCampaign.setTotalBudget(campaignTotalBudget);
                    savedCampaign.setBudgetLimitDaily(campaignTotalBudget);
                    hourlyBudget = campaignTotalBudget/24;
                    savedCampaign.setBudgetLimitHourly(hourlyBudget);
                }
                else if(savedCampaign.getAllTime() != null && savedCampaign.getAllTime().equals("0") && pacing1.getFlightDate() != null && pacing1.getFlightDate().equals("1")){
                    savedCampaign.setTotalBudget(campaignTotalBudget);
                    dailyBudget = campaignTotalBudget/daysBetween;
                    hourlyBudget = dailyBudget/24;

                    savedCampaign.setBudgetLimitDaily(dailyBudget);
                    savedCampaign.setBudgetLimitHourly(hourlyBudget);
                }
                else{
                    savedCampaign.setTotalBudget(campaignTotalBudget);
                    savedCampaign.setBudgetLimitDaily(campaignTotalBudget);
                    hourlyBudget = campaignTotalBudget/24;
                    savedCampaign.setBudgetLimitHourly(hourlyBudget);
                }
            }

        }


        Campaign savedCampaignByPacing=campaignRepository.save(campaign);
        Long userid = (long) Integer.parseInt(request.getHeader("userId"));
        auditLogServiceImpl.auditlogsave("campaign",savedCampaignByPacing.getId(),userid,"campaign creation",apiRequestCampaign);


        InformationCampaign response= mapper.map(savedCampaignByPacing,InformationCampaign.class);

        if (roleHelper.isAdvertiser())
        {
            Billing billing=billingRepository.findByUserId(Long.parseLong(request.getHeader("userId")))
                    .orElse(null);

            if(billing!=null) {


                if (billing.getAvailableFund() >= savedCampaignByPacing.getTotalBudget()) {

                    response.setAvailableFund(false);
                } else {
                    response.setAvailableFund(true);
                }
            }
            else
            {
                return "billing not found";
            }


        }



        return buildResponse(200,Collections.singletonList(response),"Campaign saved successfully");

    }

    private CampaignConversionEvent mapToCampaignConversionEvent(CampaignConversionEvent req) {

        return mapper.map(req, CampaignConversionEvent.class);
    }

    private void  dataTransferToCampaignTargetGeoRepository(Long campaignId)
    {


        List<CampaignGeoLocations> campaignGeoLocationsList =
                campaignGeoLocationsRepository.findAllByCampaignId(campaignId);
        String latitude = campaignGeoLocationsList.stream()
                .map(location -> String.valueOf(location.getLatitude()))
                .collect(Collectors.joining(","));

        String longitude = campaignGeoLocationsList.stream()
                .map(location -> String.valueOf(location.getLongitude()))
                .collect(Collectors.joining(","));

        String radius = campaignGeoLocationsList.stream()
                .map(location -> String.valueOf(location.getRadius()))
                .collect(Collectors.joining(","));

        CampaignTargetGeo campaignTargetGeo = new CampaignTargetGeo();
        campaignTargetGeo.setLatitude(latitude);
        campaignTargetGeo.setLongitude(longitude);
        campaignTargetGeo.setRange(radius);
        campaignTargetGeo.setCampaignId(Math.toIntExact(campaignId));
        campaignTargetGeoRepository.save(campaignTargetGeo);


    }

    @Override
    public ApiResponseCampaign deleteCampaignById(Long id,HttpServletRequest header) {



        if(roleHelper.isSuperAdmin())
        {
            Campaign campaign=findByIdOrThrow(id);
            campaignRepository.delete(campaign);
            auditLogServiceImpl.auditlogsave("campaign",id, Long.valueOf(header.getHeader("userId")),"campaigndelete",id);
            return buildResponse(200,Collections.singletonList(mapToInfo(campaign)),"Campaign deleted successfully");
        }
        else
        {
            throw new AccessDeniedException("Access is denied");
        }
    }

    @Override
    public Page<Object> getPostBackConversion(ApiRequestPostBackConversion request, HttpServletRequest httpServletRequest, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        if(roleHelper.isSuperAdmin())
        {
            if(request.isClickLog())
            {


                Page<Object[]> clickLogdata =  campaignRepository.findAllClickLog(request.getStartDate(),request.getEndDate(),pageable);
                List<ApiResponseClickLog> response = clickLogdata.getContent().stream()
                        .map(row -> new ApiResponseClickLog(
                                (Timestamp) row[0],      // timestamp
                                (String) row[1],      // appName
                                ((Integer) row[2]),
                                (String) row[3],
                                (String) row[4],
                                (String) row[5],
                                (String) row[6],
                                (String) row[7],
                                (String) row[8],
                                row[9] == null ? null : ((String) row[9]),
                                (String) row[10],
                                (String) row[11],
                                (String) row[12],
                                (String) row[13],
                                row[14] == null ? null : ((Integer) row[14]),
                                (String) row[15],
                                (String) row[16],
                                (String) row[17],
                                (String) row[18]
                        ))
                        .toList();


                return (Page<Object>) (Page<?>) new PageImpl<>(
                        response,
                        pageable,
                        clickLogdata.getTotalElements()
                );                }
            else if (request.isConversionLog())
            {
                Page<Object[]> conversionLogData =
                        campaignRepository.findAllConversionLog(
                                request.getStartDate(),
                                request.getEndDate(),
                                pageable
                        );

                List<ApiResponseConversionLog> response = conversionLogData.getContent()
                        .stream()
                        .map(row -> new ApiResponseConversionLog(

                                (Timestamp) row[0],                     // clickTime
                                (String) row[1],                        // eventType
                                ((Number) row[2]).intValue(),           // campaignId
                                (String) row[3],                        // eventRevenu
                                (String) row[4],                        // campaignName
                                (String) row[5],                        // appName
                                (String) row[6],                        // clickId
                                (String) row[7],                        // ip
                                (String) row[8],                        // externalCampaignId
                                (String) row[9],                        // impId
                                ((Number) row[10]).intValue(),          // creativeId
                                (String) row[11],                       // creativeName
                                (String) row[12],                       // creativeType
                                (String) row[13],                       // appId
                                (String) row[14]                        // osVersion
                        ))
                        .toList();

                return (Page<Object>) (Page<?>) new PageImpl<>(
                        response,
                        pageable,
                        conversionLogData.getTotalElements()
                );                }
            else if (request.isPostBackLog())
            {
                Page<Object[]> PostBackConversionLogdata =
                        campaignRepository.findAllPostBackConversionLog(
                                request.getStartDate(),
                                request.getEndDate(),
                                pageable
                        );

                List<ApiResponsePostBackConversionLog> response = PostBackConversionLogdata.getContent()
                        .stream()
                        .map(row -> new ApiResponsePostBackConversionLog(
                                (Timestamp) row[0],
                                (String) row[1],
                                ((Number) row[2]).intValue(),
                                (String) row[3],
                                (String) row[4]
                        ))
                        .toList();

                return (Page<Object>) (Page<?>) new PageImpl<>(
                        response,
                        pageable,
                        PostBackConversionLogdata.getTotalElements()
                );
            }
        }
        else if(roleHelper.isAgency())
        {
         long agencyId = Long.parseLong(httpServletRequest.getHeader("userId"));
           List<Long> campaignId =  campaignRepository.findAgencyCampaign(agencyId);

            System.out.println("agency id --------------------------------->"+campaignId);
            if(request.isClickLog())
            {
                Page<Object[]> clickLogdata =campaignRepository.findAllClickLogforAgency(request.getStartDate(),request.getEndDate(),campaignId,pageable);
                List<ApiResponseClickLog> response = clickLogdata.getContent().stream()
                        .map(row -> new ApiResponseClickLog(
                                (Timestamp) row[0],      // timestamp
                                (String) row[1],      // appName
                                ((Integer) row[2]),
                                (String) row[3],
                                (String) row[4],
                                (String) row[5],
                                (String) row[6],
                                (String) row[7],
                                (String) row[8],
                                row[9] == null ? null : ((String) row[9]),
                                (String) row[10],
                                (String) row[11],
                                (String) row[12],
                                (String) row[13],
                                row[14] == null ? null : ((Integer) row[14]),
                                (String) row[15],
                                (String) row[16],
                                (String) row[17],
                                (String) row[18]
                        ))
                        .toList();


                return (Page<Object>) (Page<?>) new PageImpl<>(
                        response,
                        pageable,
                        clickLogdata.getTotalElements()
                );
            }
            else if (request.isConversionLog())
            {
                Page<Object[]> conversionLogData = campaignRepository.findAllConversionLogforAgency(request.getStartDate(),request.getEndDate(),campaignId,pageable);

                List<ApiResponseConversionLog> response = conversionLogData.getContent()
                        .stream()
                        .map(row -> new ApiResponseConversionLog(

                                (Timestamp) row[0],                     // clickTime
                                (String) row[1],                        // eventType
                                ((Number) row[2]).intValue(),           // campaignId
                                (String) row[3],                        // eventRevenu
                                (String) row[4],                        // campaignName
                                (String) row[5],                        // appName
                                (String) row[6],                        // clickId
                                (String) row[7],                        // ip
                                (String) row[8],                        // externalCampaignId
                                (String) row[9],                        // impId
                                ((Number) row[10]).intValue(),          // creativeId
                                (String) row[11],                       // creativeName
                                (String) row[12],                       // creativeType
                                (String) row[13],                       // appId
                                (String) row[14]                        // osVersion
                        ))
                        .toList();

                return (Page<Object>) (Page<?>) new PageImpl<>(
                        response,
                        pageable,
                        conversionLogData.getTotalElements()
                );
            }
            else if (request.isPostBackLog())
            {

                Page<Object[]> PostBackConversionLogdata =campaignRepository.findAllPostBackConversionLogforAgency(request.getStartDate(),request.getEndDate(),campaignId,pageable);


                List<ApiResponsePostBackConversionLog> response = PostBackConversionLogdata.getContent()
                        .stream()
                        .map(row -> new ApiResponsePostBackConversionLog(
                                (Timestamp) row[0],
                                (String) row[1],
                                ((Number) row[2]).intValue(),
                                (String) row[3],
                                (String) row[4]
                        ))
                        .toList();

                return (Page<Object>) (Page<?>) new PageImpl<>(
                        response,
                        pageable,
                        PostBackConversionLogdata.getTotalElements()
                );
            }
        }

        else if(roleHelper.isAdvertiser())
        {
            long advertiserId = Long.parseLong(httpServletRequest.getHeader("userId"));
            List<Long> campaignId =  campaignRepository.findAdvertiserCampaign(advertiserId);

            if(request.isClickLog())
            {
                Page<Object[]> clickLogdata =campaignRepository.findAllClickLogforUser(request.getStartDate(),request.getEndDate(),campaignId,pageable);
                List<ApiResponseClickLog> response = clickLogdata.getContent().stream()
                        .map(row -> new ApiResponseClickLog(
                                (Timestamp) row[0],      // timestamp
                                (String) row[1],      // appName
                                ((Integer) row[2]),
                                (String) row[3],
                                (String) row[4],
                                (String) row[5],
                                (String) row[6],
                                (String) row[7],
                                (String) row[8],
                                row[9] == null ? null : ((String) row[9]),
                                (String) row[10],
                                (String) row[11],
                                (String) row[12],
                                (String) row[13],
                                row[14] == null ? null : ((Integer) row[14]),
                                (String) row[15],
                                (String) row[16],
                                (String) row[17],
                                (String) row[18]
                        ))
                        .toList();


                return (Page<Object>) (Page<?>) new PageImpl<>(
                        response,
                        pageable,
                        clickLogdata.getTotalElements()
                );
                //  return campaignRepository.findAllClickLogforUser(request.getStartDate(),request.getEndDate(),campaignId);
            }
            else if (request.isConversionLog())
            {
                Page<Object[]> conversionLogData = campaignRepository.findAllConversionLogforUser(request.getStartDate(),request.getEndDate(),campaignId,pageable);

                List<ApiResponseConversionLog> response = conversionLogData.getContent()
                        .stream()
                        .map(row -> new ApiResponseConversionLog(

                                (Timestamp) row[0],                     // clickTime
                                (String) row[1],                        // eventType
                                ((Number) row[2]).intValue(),           // campaignId
                                (String) row[3],                        // eventRevenu
                                (String) row[4],                        // campaignName
                                (String) row[5],                        // appName
                                (String) row[6],                        // clickId
                                (String) row[7],                        // ip
                                (String) row[8],                        // externalCampaignId
                                (String) row[9],                        // impId
                                ((Number) row[10]).intValue(),          // creativeId
                                (String) row[11],                       // creativeName
                                (String) row[12],                       // creativeType
                                (String) row[13],                       // appId
                                (String) row[14]                        // osVersion
                        ))
                        .toList();

                return (Page<Object>) (Page<?>) new PageImpl<>(
                        response,
                        pageable,
                        conversionLogData.getTotalElements()
                );

            }
            else if (request.isPostBackLog())
            {
                Page<Object[]> PostBackConversionLogdata =campaignRepository.findAllPostBackConversionLogforUser(request.getStartDate(),request.getEndDate(),campaignId,pageable);


                List<ApiResponsePostBackConversionLog> response = PostBackConversionLogdata.getContent()
                        .stream()
                        .map(row -> new ApiResponsePostBackConversionLog(
                                (Timestamp) row[0],
                                (String) row[1],
                                ((Number) row[2]).intValue(),
                                (String) row[3],
                                (String) row[4]
                        ))
                        .toList();

                return (Page<Object>) (Page<?>) new PageImpl<>(
                        response,
                        pageable,
                        PostBackConversionLogdata.getTotalElements()
                );

            }
        }
      

        else {

            long userId =
                    Long.parseLong(httpServletRequest.getHeader("userId"));

            List<Long> userCampaignId =
                    campaignRepository.findUserCampaign(userId);

            Set<Long> combinedCampaignIds = new HashSet<>();


            String agencyHeader =
                    httpServletRequest.getHeader("agencyId");

            String advertiserHeader = httpServletRequest.getHeader("advertiserId");

            if(agencyHeader != null && !agencyHeader.isBlank())
            {
                long agencyId =
                        Long.parseLong(httpServletRequest.getHeader("agencyId"));

                List<Long> agencyCampaignId =
                        campaignRepository.findAgencyCampaign(agencyId);

                if(agencyCampaignId != null)
                {
                    combinedCampaignIds.addAll(agencyCampaignId);
                }

            }

            if(advertiserHeader != null && !advertiserHeader.isBlank()){
                long advertiserId =
                        Long.parseLong(httpServletRequest.getHeader("advertiserId"));

                List<Long> advertiserCampaignId =
                        campaignRepository.findAgencyCampaign(advertiserId);

                if(advertiserCampaignId != null)
                {
                    combinedCampaignIds.addAll(advertiserCampaignId);
                }
            }

            if(userCampaignId != null)
            {
                combinedCampaignIds.addAll(userCampaignId);
            }

            List<Long> campaignIds =
                    new ArrayList<>(combinedCampaignIds);

            if(request.isClickLog())
            {
                Page<Object[]> clickLogdata =campaignRepository.findAllClickLogforUser(request.getStartDate(),request.getEndDate(),campaignIds,pageable);
                List<ApiResponseClickLog> response = clickLogdata.getContent().stream()
                        .map(row -> new ApiResponseClickLog(
                                (Timestamp) row[0],      // timestamp
                                (String) row[1],      // appName
                                ((Integer) row[2]),
                                (String) row[3],
                                (String) row[4],
                                (String) row[5],
                                (String) row[6],
                                (String) row[7],
                                (String) row[8],
                                row[9] == null ? null : ((String) row[9]),
                                (String) row[10],
                                (String) row[11],
                                (String) row[12],
                                (String) row[13],
                                row[14] == null ? null : ((Integer) row[14]),
                                (String) row[15],
                                (String) row[16],
                                (String) row[17],
                                (String) row[18]
                        ))
                        .toList();


                return (Page<Object>) (Page<?>) new PageImpl<>(
                        response,
                        pageable,
                        clickLogdata.getTotalElements()
                );
            }
            else if (request.isConversionLog())
            {
                Page<Object[]> conversionLogData = campaignRepository.findAllConversionLogforUser(request.getStartDate(),request.getEndDate(),campaignIds,pageable);

                List<ApiResponseConversionLog> response = conversionLogData.getContent()
                        .stream()
                        .map(row -> new ApiResponseConversionLog(

                                (Timestamp) row[0],                     // clickTime
                                (String) row[1],                        // eventType
                                ((Number) row[2]).intValue(),           // campaignId
                                (String) row[3],                        // eventRevenu
                                (String) row[4],                        // campaignName
                                (String) row[5],                        // appName
                                (String) row[6],                        // clickId
                                (String) row[7],                        // ip
                                (String) row[8],                        // externalCampaignId
                                (String) row[9],                        // impId
                                ((Number) row[10]).intValue(),          // creativeId
                                (String) row[11],                       // creativeName
                                (String) row[12],                       // creativeType
                                (String) row[13],                       // appId
                                (String) row[14]                        // osVersion
                        ))
                        .toList();

                return (Page<Object>) (Page<?>) new PageImpl<>(
                        response,
                        pageable,
                        conversionLogData.getTotalElements()
                );
            }
            else if (request.isPostBackLog())
            {
                Page<Object[]> PostBackConversionLogdata =campaignRepository.findAllPostBackConversionLogforUser(request.getStartDate(),request.getEndDate(),campaignIds,pageable);


                List<ApiResponsePostBackConversionLog> response = PostBackConversionLogdata.getContent()
                        .stream()
                        .map(row -> new ApiResponsePostBackConversionLog(
                                (Timestamp) row[0],
                                (String) row[1],
                                ((Number) row[2]).intValue(),
                                (String) row[3],
                                (String) row[4]
                        ))
                        .toList();

                return (Page<Object>) (Page<?>) new PageImpl<>(
                        response,
                        pageable,
                        PostBackConversionLogdata.getTotalElements()
                );
            }
        }

        return null;
    }

    private Campaign findByIdOrThrow(Long id)
    {
        return campaignRepository.findById(id).orElseThrow(()->new ResourceNotFoundException(404, ResourceType.CAMPAIGN,"campaign  not found"));
    }

    private InformationCampaign mapToInfo(Campaign campaign) {
        return mapper.map(campaign, InformationCampaign.class);
    }

    private ApiResponseCampaign buildResponse(int status, List<InformationCampaign> data,String message)
    {
        return new ApiResponseCampaign(status,new CampaignData(data==null? Collections.emptyList():data),message);
    }

    private ApiResponseCampaign buildResponse_postBackConversion(int status, List<InformationCampaign> data,String message)
    {
        return new ApiResponseCampaign(status,new CampaignData(data==null? Collections.emptyList():data),message);
    }

    private Creatives findByIdOrThrowcreatives(Long id)
    {
        return creativeRepository.findById(id).orElseThrow(()->new ResourceNotFoundException(404, ResourceType.CREATIVES,"Creative  not found"));
    }
}
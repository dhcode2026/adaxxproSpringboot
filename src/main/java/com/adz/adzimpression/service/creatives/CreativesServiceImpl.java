package com.adz.adzimpression.service.creatives;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.*;
import com.adz.adzimpression.payload.Campaign.CampaignReportDto;
import com.adz.adzimpression.payload.UpdateStatusRequest;
import com.adz.adzimpression.payload.creatives.ApiRequestCreatives;
import com.adz.adzimpression.payload.creatives.ApiResponseCreatives;
import com.adz.adzimpression.payload.creatives.CreativesData;
import com.adz.adzimpression.payload.creatives.InformationCreatives;
import com.adz.adzimpression.payload.linkedcampaigndetails.ApiResponseLinkedCampaignDetails;
import com.adz.adzimpression.payload.linkedcampaigndetails.LinkedCampaignDetails;
import com.adz.adzimpression.payload.linkedcampaigndetails.LinkedCampaignDetailsData;
import com.adz.adzimpression.payload.linktocampaign.ApiRequestLinkToCampaign;
import com.adz.adzimpression.repository.*;
import com.adz.adzimpression.security.service.SecurityRoleHelper;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import com.adz.adzimpression.service.cdn.Cdn77StorageService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class CreativesServiceImpl implements CreativesService {


    @Value("${creatives.main.domain}")
    private String creativesMainDomain;

    private final CreativesRepository creativesRepository;
    private final BrandRepository brandRepository;
    private final BannerAudioRepository bannerAudioRepository;
    private final ModelMapper mapper;
    private final BannerVideosRepository bannerVideosRepository;
    private final BannerNativeRepository bannerNativeRepository;
    private final BannerImageRepository bannerImageRepository;
    private final BannerSizeRepository bannerSizeRepository;
    private final Cdn77StorageService storageService;
    private final CampaignRepository campaignRepository;
    private final AuditLogServiceImpl auditLogServiceImpl;
    private final SecurityRoleHelper roleHelper;
    private final AdminRepository adminRepository;


    private final CreativesCreativesCompanionAdRepository creativesCompanionAdRepository;
    private final CreativesEventTrackingUrlRepository creativesEventTrackingUrlRepository;




    @Override
    public ApiResponseCreatives getAllCreatives(HttpServletRequest httpServletRequest) {


        if(roleHelper.isSuperAdmin())
        {
            List<InformationCreatives> informationCreatives=creativesRepository.findAll()
                    .stream().map(this::mapToInfo).toList();
            return buildResponse(200,informationCreatives,"Creatives data fetched successfully");
        }
        else if (roleHelper.isAgency())
        {
            List<InformationCreatives> informationCreatives=creativesRepository.findAllCreativeAgencyRecord(Long.valueOf(httpServletRequest.getHeader("userId")));
            return buildResponse(200,informationCreatives,"Creatives data fetched successfully");
        }
        else if (roleHelper.isAdvertiser())
        {
            List<InformationCreatives> informationCreatives=creativesRepository.findAllCreativeAdvertiserRecord(Long.valueOf(httpServletRequest.getHeader("userId")));
            return buildResponse(200,informationCreatives,"Creatives data fetched successfully");
        }
        else if(roleHelper.isAccountManager()){

            List<Long> advertiser_id =   adminRepository.findAdvertiserIdsByAccountManagerId(Long.valueOf(httpServletRequest.getHeader("userId")));
            List<Long> campaignIds =   campaignRepository.findCampaignIdsByAdvertiserIds(advertiser_id);

            List<InformationCreatives> informationCreatives=creativesRepository.findAllCreativeAccountmanagerRecord(campaignIds, Long.valueOf(httpServletRequest.getHeader("userId")));
            return buildResponse(200,informationCreatives,"Creatives data fetched successfully");
        }
        else
        {

            if(httpServletRequest.getHeader("advertiserId")!=null)
            {
                List<InformationCreatives> informationCreatives=creativesRepository.findAllCreativeWithUserAndAdvertiserRecord(Long.valueOf(httpServletRequest.getHeader("userId")),Long.valueOf(httpServletRequest.getHeader("advertiserId")));
                return buildResponse(200,informationCreatives,"Creatives data fetched successfully");
            }
            else
            {
                List<InformationCreatives> informationCreatives=creativesRepository.findAllCreativeWithUserAndAgencyRecord(Long.valueOf(httpServletRequest.getHeader("userId")),Long.valueOf(httpServletRequest.getHeader("agencyId")));
                return buildResponse(200,informationCreatives,"Creatives data fetched successfully");
            }
        }

    }

    @Override
    public ApiResponseCreatives createCreatives(ApiRequestCreatives apiRequestCreatives, Long brandId, HttpServletRequest httpServletRequest) {

        Brand brand=brandRepository.findById(brandId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.BRAND,"Brand Not Found"));

     String Creative_path = " ";

     switch (apiRequestCreatives.getType()) {


            case  "video": {

                String cdnUrl = storageService.uploadBase64File(
                        apiRequestCreatives.getVideo(),
                        apiRequestCreatives.getType(),
                        "mp4"
                );

                try {
                    byte[] fileBytes = Base64.getDecoder().decode(apiRequestCreatives.getVideo());
                    apiRequestCreatives.setVideo(cdnUrl);
                    String local_filename = UUID.randomUUID() + "." + "mp4";
                    Path folderPath = Paths.get("uploads", apiRequestCreatives.getType());
                    Files.createDirectories(folderPath);

                    Path filePath = folderPath.resolve(local_filename);
                    Files.write(filePath, fileBytes);


                }
                catch (Exception ex){
                    System.out.println("Error in saving video locally: " + ex.getMessage());
                }

            }
            break;

            case  "audio": {
                String cdnUrl = storageService.uploadBase64File(
                        apiRequestCreatives.getAudio(),
                        apiRequestCreatives.getType(),
                        "mp3"
                );
                try {
                    byte[] fileBytes = Base64.getDecoder().decode(apiRequestCreatives.getAudio());
                    apiRequestCreatives.setAudio(cdnUrl);
                    String local_filename = UUID.randomUUID() + "." + "mp3";
                    Path folderPath = Paths.get("uploads", apiRequestCreatives.getType());
                    Files.createDirectories(folderPath);

                    Path filePath = folderPath.resolve(local_filename);
                    Files.write(filePath, fileBytes);
                }
                catch (Exception ex){
                    System.out.println("Error in saving video locally: " + ex.getMessage());
                }
                apiRequestCreatives.setAudio(cdnUrl);
            }
            break;

            case "banner": {
                String cdnUrl = storageService.uploadBase64File(
                        apiRequestCreatives.getImage(),
                        apiRequestCreatives.getType(),
                        apiRequestCreatives.getContenttype().equals("image/gif") ?"gif":"png"
                );
                try {
                    byte[] fileBytes = Base64.getDecoder().decode(apiRequestCreatives.getImage());
                    apiRequestCreatives.setImage(cdnUrl);
                    String local_filename = UUID.randomUUID() + "." + "png";
                    Path folderPath = Paths.get("uploads", apiRequestCreatives.getType());
                    Files.createDirectories(folderPath);

                    Path filePath = folderPath.resolve(local_filename);
                    Files.write(filePath, fileBytes);
                    Creative_path = filePath.toAbsolutePath().toUri().toString();
                }
                catch (Exception ex){
                    System.out.println("Error in saving video locally: " + ex.getMessage());
                }

                apiRequestCreatives.setImage(cdnUrl);

            }
            break;

            case "native":
            {
                String cdnUrl = storageService.uploadBase64File(
                        apiRequestCreatives.getImage(),
                        apiRequestCreatives.getType(),
                        "png"
                );

                try {
                    byte[] fileBytes = Base64.getDecoder().decode(apiRequestCreatives.getImage());
                    apiRequestCreatives.setImage(cdnUrl);

                    String local_filename = UUID.randomUUID() + "." + "png";
                    Path folderPath = Paths.get("uploads", apiRequestCreatives.getType());
                    Files.createDirectories(folderPath);

                    Path filePath = folderPath.resolve(local_filename);
                    Files.write(filePath, fileBytes);
                }
                catch (Exception ex){
                    System.out.println("Error in saving video locally: " + ex.getMessage());
                }
                apiRequestCreatives.setImage(cdnUrl);
            }

            break;
        };






        Creatives creatives=mapper.map(apiRequestCreatives,Creatives.class);
        creatives.setBrands(brand);
     //   creatives.setCreativePath(Creative_path);

        if ("banner".equalsIgnoreCase(creatives.getType())) {
            saveBannerSizeIfNotExists(creatives.getWidth(), creatives.getHeight());
        }

        if(roleHelper.isAgency()) {

            creatives.setAgencyId(Long.valueOf(httpServletRequest.getHeader("userId")));
        }
        else if(roleHelper.isAdvertiser())
        {
            creatives.setAdvertiserId(Long.valueOf(httpServletRequest.getHeader("userId")));
            creatives.setAgencyId(Long.valueOf(httpServletRequest.getHeader("agencyId")));
        }
        else if (roleHelper.isAccountManager()) {
            creatives.setUserId(Long.valueOf(httpServletRequest.getHeader("userId")));
        }
        else if (!roleHelper.isSystemRole()) {

            if (httpServletRequest.getHeader("advertiserId")!=null){
                creatives.setUserId(Long.parseLong(httpServletRequest.getHeader("userId")));
                creatives.setAgencyId(Long.parseLong(httpServletRequest.getHeader("agencyId")));
                creatives.setAdvertiserId(Long.parseLong(httpServletRequest.getHeader("advertiserId")));
            }
            else{
                creatives.setUserId(Long.parseLong(httpServletRequest.getHeader("userId")));
                creatives.setAgencyId(Long.parseLong(httpServletRequest.getHeader("agencyId")));
            }

        }
        Creatives savedCreatives=creativesRepository.save(creatives);

        if ("video".equals(apiRequestCreatives.getType())) {



            if(apiRequestCreatives.getEventTrackingUrl()!=null && !apiRequestCreatives.getEventTrackingUrl().isEmpty()){
                CreativesEventTrackingUrl trackingUrl = new CreativesEventTrackingUrl();
                trackingUrl.setCreativesId(savedCreatives.getCreativesId());
                trackingUrl.setEventTrackingUrl(apiRequestCreatives.getEventTrackingUrl());

                creativesEventTrackingUrlRepository.save(trackingUrl);
            }


            if((apiRequestCreatives.getCompanionImage()!=null && !apiRequestCreatives.getCompanionImage().isBlank()) ||
                    (apiRequestCreatives.getCompanionDestinationUrl()!=null && !apiRequestCreatives.getCompanionDestinationUrl().isBlank()) ||
                    (apiRequestCreatives.getCompanionImpressionTrackingURL()!=null && !apiRequestCreatives.getCompanionImpressionTrackingURL().isEmpty())) {
                CreativesCompanionAd companionAd = new CreativesCompanionAd();
                companionAd.setCreativesId(savedCreatives.getCreativesId());

                String cdnUrl = storageService.uploadBase64File(
                        apiRequestCreatives.getCompanionImage(),
                        apiRequestCreatives.getType(),
                        apiRequestCreatives.getContenttype().equals("image/gif") ?"gif":"png"
                );

                companionAd.setCompanionImage(cdnUrl);

                    companionAd.setCompanionDestinationUrl(apiRequestCreatives.getCompanionDestinationUrl());

                    companionAd.setCompanionImpressionTrackingURL(apiRequestCreatives.getCompanionImpressionTrackingURL());

                creativesCompanionAdRepository.save(companionAd);
            }




        }



        auditLogServiceImpl.auditlogsave("creative",savedCreatives.getCreativesId(), Long.valueOf(httpServletRequest.getHeader("userId")),"creative created",savedCreatives);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedCreatives)),"Creatives data fetched successfully");
    }

    private void saveBannerSizeIfNotExists(Integer width, Integer height) {
        if (width == null || height == null) {
            return;
        }
        if (!bannerSizeRepository.existsByWidthAndHeight(width, height)) {
            BannerSize bannerSize = new BannerSize();
            bannerSize.setWidth(width);
            bannerSize.setHeight(height);
            bannerSizeRepository.save(bannerSize);
        }
    }

    @Override
    public String linkToCampaign(ApiRequestLinkToCampaign apiRequestLinkToCampaign , HttpServletRequest header) {

        List<Long> creativesList=apiRequestLinkToCampaign.getCreatives();
        List<Long> campaignList=apiRequestLinkToCampaign.getCampaignIds();

        for (Long creativeId : creativesList) {

            Creatives creatives=findByIdOrThrow(creativeId);
            creatives.setLinkToCampaign(true);
            creativesRepository.save(creatives);

        }


        for (Long campaignId : campaignList) {

            Campaign campaign= campaignRepository.findById(campaignId)
                    .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.CAMPAIGN,"Campaign Not Found"));


            if(campaign.getLinkedAds()!=null) {

                if(campaign.getLinkedAds().containsAll(creativesList))
                {
                    return "";
                }
                campaign.getLinkedAds().addAll(creativesList);
                campaignRepository.save(campaign);
            }
            else
            {
                campaign.setLinkedAds(creativesList);
                campaignRepository.save(campaign);
            }
            campaignRepository.save(campaign);
            for (Long creativeId : creativesList) {

                Creatives creatives=findByIdOrThrow(creativeId);

                String type=creatives.getType();

                if(Objects.equals(type, "video"))
                {
                    creatives.setVastXml(genarateVastXML(creatives,campaign,null));
                    BannerVideos bannerVideos=new BannerVideos(creatives.getCustomerId(),creatives.getSubId(),creatives.getType(),campaignId,creativeId,creatives.getIntervalStart(),creatives.getIntervalEnd(),creatives.getTotalBudget(),creatives.getVastVideoWidth(),creatives.getVastVideoHeight(),creatives.getVastVideoLinearity(),creatives.getBidEcpm(),creatives.getCur(),creatives.getVastVideoDuration(),creatives.getVastVideoType(),creatives.getVastVideoProtocol(),creatives.getBids(),creatives.getClicks(),creatives.getPixels(),creatives.getWins(),creatives.getTotalCost(),creatives.getDailyCost(),creatives.getDailyBudget(),creatives.getFrequencySpec(),creatives.getFrequencyExpire(),creatives.getFrequencyCount(),creatives.getCreatedAt(),creatives.getUpdatedAt(),creatives.getHourlyBudget(),creatives.getName(),creatives.getTargetId(),creatives.getHourlyCost(),creatives.getVastVideoBitrate(),creatives.getMimeType(),creatives.getDeals(),creatives.getWidthRange(),creatives.getHeightRange(),creatives.getWidthHeightList(),creatives.getRules(),creatives.getInterstitial(),creatives.getExtSpec(),creatives.getAttr(),creatives.getVideo(),creatives.getDestinationUrl(),creatives.getImpressionTrackingUrl(),creatives.getBrandName(),creatives.getVideoUrl(),creatives.getVideoUpload(),creatives.getContenttype(),creatives.getPosition(),creatives.getVastXml(),creatives.getStatus(),creatives.getBrands(),creatives.getBrandCategory(),creatives.getCreativeAttributes());
                    bannerVideosRepository.save(bannerVideos);
                }
                else if(Objects.equals(type, "audio"))
                {
                    BannerAudio bannerAudio=new BannerAudio(creatives.getCustomerId(),creatives.getSubId(),creatives.getType(),campaignId,creativeId,creatives.getIntervalStart(),creatives.getIntervalEnd(),creatives.getTotalBudget(),creatives.getBidEcpm(),creatives.getCur(),creatives.getTotalCost(),creatives.getHtmltemplate(),creatives.getBids(),creatives.getClicks(),creatives.getPixels(),creatives.getWins(),creatives.getDailyBudget(),creatives.getHourlyBudget(),creatives.getDailyCost(),creatives.getCreatedAt(),creatives.getUpdatedAt(),creatives.getName(),creatives.getHourlyCost(),creatives.getDeals(),creatives.getAudioDuration(),creatives.getAudioBitrate(),creatives.getAudioProtocol(),creatives.getAudioApi(),creatives.getRules(),creatives.getInterstitial(),creatives.getWidthRange(),creatives.getHeightRange(),creatives.getWidthHeightList(),creatives.getExtSpec(),creatives.getAttr(),creatives.getAudio(),creatives.getAudioUrl(),creatives.getImpressionTrackingUrl(),creatives.getBrandName(),creatives.getDestinationUrl(),creatives.getContenttype(),creatives.getAudioUpload(),creatives.getPosition(),creatives.getStatus(),creatives.getBrands(),creatives.getBrandCategory(),creatives.getCreativeAttributes());
                    bannerAudioRepository.save(bannerAudio);
                }
                else if (Objects.equals(type, "native"))
                {
                    BannerNative bannerNative=new BannerNative(creatives.getCustomerId(),creatives.getSubId(),creatives.getType(),campaignId,creativeId,creatives.getIntervalStart(),creatives.getIntervalEnd(),creatives.getTotalBudget(),creatives.getBidEcpm(),creatives.getCur(),creatives.getTotalCost(),creatives.getHtmltemplate(),creatives.getBids(),creatives.getClicks(),creatives.getPixels(),creatives.getWins(),creatives.getDailyBudget(),creatives.getHourlyBudget(),creatives.getDailyCost(),creatives.getCreatedAt(),creatives.getUpdatedAt(),creatives.getName(),creatives.getHourlyCost(),creatives.getDeals(),creatives.getRules(),creatives.getInterstitial(),creatives.getWidthRange(),creatives.getHeightRange(),creatives.getWidthHeightList(),creatives.getNativeAssets(),creatives.getNativeLink(),creatives.getNativeTrkUrls(),creatives.getNativeJsTracker(),creatives.getNativeContext(),creatives.getNativeContextsubtyp(),creatives.getNativePlcmttype(),creatives.getNativePlcmtct(),creatives.getExtSpec(),creatives.getAttr(),creatives.getCur(),creatives.getImageUrl(),creatives.getDestinationUrl(),creatives.getImpressionTrackingUrl(),creatives.getBrandDomain(),creatives.getDestinationUrl(),creatives.getHeadLine(),creatives.getBrandDomain(),creatives.getCtaText(),creatives.getSponsoredLabel(),creatives.getMediaType(),creatives.getVideo(),creatives.getIconLogo(),creatives.getContenttype(),creatives.getIconType(),creatives.getPosition(),creatives.getLink(),creatives.getStatus(),creatives.getBrands(),creatives.getBrandCategory(),creatives.getCreativeAttributes());
                    bannerNativeRepository.save(bannerNative);

                }
                else if (Objects.equals(type, "banner"))
                {

                    Integer width = creatives.getWidth();
                    String destinationUrl=creatives.getDestinationUrl();
                    Integer height =creatives.getHeight() ;
                    String cdnUrl=creatives.getImage();

                    String mmpClickTrackingUrl = campaign.getMmpClickTrackingUrl();
                    String mmpImpressionTrackingUrl = campaign.getMmpImpressionTrackingUrl();

                    String html =
                            "<img src=\"{impression_url}\" "
                                    + "width=\"1\" height=\"1\" style=\"display:none;\" />\n"
                                    + "<img src=\"" + campaign.getImpressionTrackingUrl() + "\" "
                                    + "width=\"1\" height=\"1\" style=\"display:none;\" />\n"
                                    + "<a href=\"{click_url}&redirect="+campaign.getDestinationUrl()+"\" target=\"_blank\">\n"
                                    + "  <img src=\"" + cdnUrl + "\" "
                                    + "width=\"" + width + "\" "
                                    + "height=\"" + height + "\" "
                                    + "border=\"0\" />\n"
                                    + "</a>";

                    creatives.setHtmltemplate(html);
                    BannerImage bannerImage=new BannerImage(creatives.getCustomerId(),campaignId,creativeId,creatives.getSubId(),creatives.getType(),creatives.getIntervalStart(),creatives.getIntervalEnd(),creatives.getTotalBudget(),creatives.getWidth(),creatives.getHeight(),creatives.getBidEcpm(),creatives.getCur(),creatives.getTotalCost(),creatives.getContenttype(),creatives.getImageUrl(),creatives.getHtmltemplate(),creatives.getBids(),creatives.getClicks(),creatives.getPixels(),creatives.getWins(),creatives.getDailyBudget(),creatives.getHourlyBudget(),creatives.getDailyCost(),creatives.getTargetId(),creatives.getCreatedAt(),creatives.getUpdatedAt(),creatives.getName(),creatives.getFrequencySpec(),creatives.getFrequencyExpire(),creatives.getFrequencyCount(),creatives.getHourlyCost(),creatives.getDeals(),creatives.getWidthRange(),creatives.getHeightRange(),creatives.getWidthHeightList(),creatives.getRules(),creatives.getPosition(),creatives.getInterstitial(),creatives.getExtSpec(),creatives.getAttr(),creatives.getImage(),creatives.getBannerSize(),creatives.getImpressionTrackingUrl(),creatives.getBrandName(),creatives.getImageUpload(),creatives.getDestinationUrl(),creatives.getStatus(),creatives.getBrands(),creatives.getBrandCategory(),creatives.getCreativeAttributes());
                    bannerImageRepository.save(bannerImage);
                }
            }
        }

        auditLogServiceImpl.auditlogsave("link To Campaign(creative)",Long.valueOf(0), Long.valueOf(header.getHeader("userId")),"link to campaign",apiRequestLinkToCampaign);

        return "linkToCampaign success";
    }

    private String genarateVastXML(Creatives creatives, Campaign campaign,Long campaignId) {
        String video = creatives.getVideo();
        String destinationUrl = creatives.getDestinationUrl();
        String impressionTrackingUrl = creatives.getImpressionTrackingUrl();
        Integer vastVideoWidth = creatives.getVastVideoWidth();
        Integer vastVideoHeight = creatives.getVastVideoHeight();
        Integer vastVideoDuration = creatives.getVastVideoDuration();

        String mmpImpressionTrackingUrl=null;
        String mmpClickTrackingUrl=null;

        if(campaign.getMmpImpressionTrackingUrl()!=null)
        {
             mmpImpressionTrackingUrl= campaign.getMmpImpressionTrackingUrl();

        }

        if(campaign.getMmpClickTrackingUrl()!=null)
        {
             mmpClickTrackingUrl = campaign.getMmpClickTrackingUrl();

        }
        return
                "{"
                        + "  \"VAST\": {"
                        + "    \"version\": \"3.0\","
                        + "    \"Ad\": {"
                        + "      \"id\": \""+creatives.getCreativesId()+"\","
                        + "      \"InLine\": {"
                        + "        \"AdSystem\": \"video\","
                        + "        \"AdTitle\": \""+creatives.getName()+"\","
//                        + "        <Impression><![CDATA[{impression_url}]]></Impression>"
//                        + "        <Impression><![CDATA[" + creatives.getImpressionTrackingUrl() + "]]></Impression>"
                        + "        \"Impression\": ["
                        + "          \"{impression_url}\","
                        + "          \"" + campaign.getImpressionTrackingUrl() + "\""
                        + "        ],"
                        + "        \"Creatives\": ["
                        + "          {"
                        + "            \"Creative\": {"
                        + "              \"Linear\": {"
                        + "                \"Duration\": \"" + vastVideoDuration + "\","
                        + "                \"TrackingEvents\": ["
                        + "                  {\"event\": \"start\", \"url\": \""+creativesMainDomain+"track?adid=" + campaignId + "&crid="+creatives.getCreativesId()+"&event=start\"},"
                        + "                  {\"event\": \"firstQuartile\", \"url\": \""+creativesMainDomain+"track?adid=" + campaignId + "&crid="+creatives.getCreativesId()+"&event=25\"},"
                        + "                  {\"event\": \"midpoint\", \"url\": \""+creativesMainDomain+"track?adid=" + campaignId + "&crid="+creatives.getCreativesId()+"&event=50\"},"
                        + "                  {\"event\": \"thirdQuartile\", \"url\": \""+creativesMainDomain+"track?adid=" + campaignId + "&crid="+creatives.getCreativesId()+"&event=75\"},"
                        + "                  {\"event\": \"complete\", \"url\": \""+creativesMainDomain+"track?adid=" + campaignId + "&crid="+creatives.getCreativesId()+"&event=100\"},"
                        + "                  {\"event\": \"mute\", \"url\": \""+creativesMainDomain+"track?adid=" + campaignId + "&crid="+creatives.getCreativesId()+"&event=mute\"},"
                        + "                  {\"event\": \"unmute\", \"url\": \""+creativesMainDomain+"track?adid=" + campaignId + "&crid="+creatives.getCreativesId()+"&event=unmute\"},"
                        + "                  {\"event\": \"pause\", \"url\": \""+creativesMainDomain+"track?adid=" + campaignId + "&crid="+creatives.getCreativesId()+"&event=pause\"},"
                        + "                  {\"event\": \"resume\", \"url\": \""+creativesMainDomain+"track?adid=" + campaignId + "&crid="+creatives.getCreativesId()+"&event=resume\"},"
                        + "                  {\"event\": \"fullscreen\", \"url\": \""+creativesMainDomain+"track?adid=" + campaignId + "&crid="+creatives.getCreativesId()+"&event=fullscreen\"}"
                        + "                ],"
                        + "                \"VideoClicks\": {"
                        + "                  \"ClickThrough\": \"{click_url}&redirect="+campaign.getDestinationUrl()
                        + "                 \""
                        + "                },"
                        + "                \"MediaFiles\": ["
                        + "                  {"
                        + "                    \"delivery\": \"progressive\","
                        + "                    \"type\": \"video/mp4\","
                        + "                    \"width\": " + vastVideoWidth + ","
                        + "                    \"height\": " + vastVideoHeight + ","
                        + "                    \"bitrate\": 800,"
                        + "                    \"url\": \"" + video + "\""
                        + "                  }"
                        + "                ]"
                        + "              }"
                        + "            }"
                        + "          }"
                        + "        ]"
                        + "      }"
                        + "    }"
                        + "  }"
                        + "}";
    }

    @Override
    public ApiResponseCreatives getCreativesById(Long creativesId) {

        Creatives creatives=findByIdOrThrow(creativesId);
        return buildResponse(200,Collections.singletonList(mapToInfo(creatives))," creatives fetched successfully");
    }

    @Override
    public ApiResponseCreatives updateCreativesById(Long creativesId, ApiRequestCreatives apiRequestCreatives,HttpServletRequest header) {

        Creatives creatives=findByIdOrThrow(creativesId);
        String type=creatives.getType();


        if(creatives.getLinkToCampaign())
        {
            switch (type) {
                case "banner" -> {

                    if(!apiRequestCreatives.getImage().startsWith("https://")) {
                        String cdnUrl = storageService.uploadBase64File(
                                apiRequestCreatives.getImage(),
                                apiRequestCreatives.getType(),
                                "png"
                        );

                        creatives.setImage(cdnUrl);

                    }
                    else
                    {
                        creatives.setImage(apiRequestCreatives.getImage());

                    }

                    creatives.setCustomerId(apiRequestCreatives.getCustomerId());
                    creatives.setSubId(apiRequestCreatives.getSubId());
                    creatives.setType(apiRequestCreatives.getType());
                    creatives.setBrandCategory(apiRequestCreatives.getBrandCategory());
                    creatives.setIntervalStart(apiRequestCreatives.getIntervalStart());
                    creatives.setIntervalEnd(apiRequestCreatives.getIntervalEnd());
                    creatives.setTotalBudget(apiRequestCreatives.getTotalBudget());
                    creatives.setWidth(apiRequestCreatives.getWidth());
                    creatives.setHeight(apiRequestCreatives.getHeight());
                    creatives.setBidEcpm(apiRequestCreatives.getBidEcpm());
                    creatives.setCur(apiRequestCreatives.getCur());
                    creatives.setTotalCost(apiRequestCreatives.getTotalCost());
                    creatives.setContenttype(apiRequestCreatives.getContenttype());
                    creatives.setImageUrl(apiRequestCreatives.getImageUrl());
                    creatives.setHtmltemplate(apiRequestCreatives.getHtmltemplate());
                    creatives.setBids(apiRequestCreatives.getBids());
                    creatives.setClicks(apiRequestCreatives.getClicks());
                    creatives.setPixels(apiRequestCreatives.getPixels());
                    creatives.setWins(apiRequestCreatives.getWins());
                    creatives.setDailyBudget(apiRequestCreatives.getDailyBudget());
                    creatives.setHourlyBudget(apiRequestCreatives.getHourlyBudget());
                    creatives.setDailyCost(apiRequestCreatives.getDailyCost());
                    creatives.setTargetId(apiRequestCreatives.getTargetId());
                    creatives.setCreatedAt(apiRequestCreatives.getCreatedAt());
                    creatives.setUpdatedAt(apiRequestCreatives.getUpdatedAt());
                    creatives.setName(apiRequestCreatives.getName());
                    creatives.setFrequencySpec(apiRequestCreatives.getFrequencySpec());
                    creatives.setFrequencyExpire(apiRequestCreatives.getFrequencyExpire());
                    creatives.setFrequencyCount(apiRequestCreatives.getFrequencyCount());
                    creatives.setHourlyCost(apiRequestCreatives.getHourlyCost());
                    creatives.setDeals(apiRequestCreatives.getDeals());
                    creatives.setWidthRange(apiRequestCreatives.getWidthRange());
                    creatives.setHeightRange(apiRequestCreatives.getHeightRange());
                    creatives.setWidthHeightList(apiRequestCreatives.getWidthHeightList());
                    creatives.setRules(apiRequestCreatives.getRules());
                    creatives.setPosition(apiRequestCreatives.getPosition());
                    creatives.setInterstitial(apiRequestCreatives.getInterstitial());
                    creatives.setExtSpec(apiRequestCreatives.getExtSpec());
                    creatives.setAttr(apiRequestCreatives.getAttr());
                    creatives.setBannerSize(apiRequestCreatives.getBannerSize());
                    creatives.setImpressionTrackingUrl(apiRequestCreatives.getImpressionTrackingUrl());
                    creatives.setBrandName(apiRequestCreatives.getBrandName());
                    creatives.setImageUpload(apiRequestCreatives.getImageUpload());
                    creatives.setDestinationUrl(apiRequestCreatives.getDestinationUrl());
                    creatives.setCreativeAttributes(apiRequestCreatives.getCreativeAttributes());
                    Creatives updatedCreatives =creativesRepository.save(creatives);


                    BannerImage bannerImage=bannerImageRepository.findByCreativesId(creativesId);


                    if(!apiRequestCreatives.getImage().startsWith("https://")) {
                        String cdnUrl = storageService.uploadBase64File(
                                apiRequestCreatives.getImage(),
                                apiRequestCreatives.getType(),
                                "png"
                        );

                        bannerImage.setImage(cdnUrl);

                    }
                    else
                    {
                        bannerImage.setImage(apiRequestCreatives.getImage());

                    }

                    Campaign campaign= campaignRepository.findById(bannerImage.getCampaignId())
                            .orElseThrow(()->new ResourceNotFoundException(404,ResourceType.CAMPAIGN,"campaign not found"));

                    Integer width = updatedCreatives.getWidth();
                    String destinationUrl=updatedCreatives.getDestinationUrl();
                    Integer height =updatedCreatives.getHeight() ;
                    String mmpClickTrackingUrl = campaign.getMmpClickTrackingUrl();
                    String mmpImpressionTrackingUrl = campaign.getMmpImpressionTrackingUrl();
                    String cdnUrl=updatedCreatives.getImage();


                    String html =
                            "<img src=\"{impression_url}\" "
                                    + "width=\"1\" height=\"1\" style=\"display:none;\" />\n"
                                    + "<img src=\"" + campaign.getImpressionTrackingUrl() + "\" "
                                    + "width=\"1\" height=\"1\" style=\"display:none;\" />\n"
                                    + "<a href=\"{click_url}&redirect="+campaign.getDestinationUrl()+"\" target=\"_blank\">\n"
                                    + "  <img src=\"" + cdnUrl + "\" "
                                    + "width=\"" + width + "\" "
                                    + "height=\"" + height + "\" "
                                    + "border=\"0\" />\n"
                                    + "</a>";


                    bannerImage.setHtmltemplate(html);

                    bannerImage.setCustomerId(apiRequestCreatives.getCustomerId());
                    bannerImage.setSubId(apiRequestCreatives.getSubId());
                    bannerImage.setType(apiRequestCreatives.getType());
                    bannerImage.setBrandCategory(apiRequestCreatives.getBrandCategory());
                    bannerImage.setIntervalStart(apiRequestCreatives.getIntervalStart());
                    bannerImage.setIntervalEnd(apiRequestCreatives.getIntervalEnd());
                    bannerImage.setTotalBudget(apiRequestCreatives.getTotalBudget());
                    bannerImage.setWidth(apiRequestCreatives.getWidth());
                    bannerImage.setHeight(apiRequestCreatives.getHeight());
                    bannerImage.setBidEcpm(apiRequestCreatives.getBidEcpm());
                    bannerImage.setCur(apiRequestCreatives.getCur());
                    bannerImage.setTotalCost(apiRequestCreatives.getTotalCost());
                    bannerImage.setContenttype(apiRequestCreatives.getContenttype());
                    bannerImage.setImageUrl(apiRequestCreatives.getImageUrl());
                    bannerImage.setBids(apiRequestCreatives.getBids());
                    bannerImage.setClicks(apiRequestCreatives.getClicks());
                    bannerImage.setPixels(apiRequestCreatives.getPixels());
                    bannerImage.setWins(apiRequestCreatives.getWins());
                    bannerImage.setDailyBudget(apiRequestCreatives.getDailyBudget());
                    bannerImage.setHourlyBudget(apiRequestCreatives.getHourlyBudget());
                    bannerImage.setDailyCost(apiRequestCreatives.getDailyCost());
                    bannerImage.setTargetId(apiRequestCreatives.getTargetId());
                    bannerImage.setCreatedAt(apiRequestCreatives.getCreatedAt());
                    bannerImage.setUpdatedAt(apiRequestCreatives.getUpdatedAt());
                    bannerImage.setName(apiRequestCreatives.getName());
                    bannerImage.setFrequencySpec(apiRequestCreatives.getFrequencySpec());
                    bannerImage.setFrequencyExpire(apiRequestCreatives.getFrequencyExpire());
                    bannerImage.setFrequencyCount(apiRequestCreatives.getFrequencyCount());
                    bannerImage.setHourlyCost(apiRequestCreatives.getHourlyCost());
                    bannerImage.setDeals(apiRequestCreatives.getDeals());
                    bannerImage.setWidthRange(apiRequestCreatives.getWidthRange());
                    bannerImage.setHeightRange(apiRequestCreatives.getHeightRange());
                    bannerImage.setWidthHeightList(apiRequestCreatives.getWidthHeightList());
                    bannerImage.setRules(apiRequestCreatives.getRules());
                    bannerImage.setPosition(apiRequestCreatives.getPosition());
                    bannerImage.setInterstitial(apiRequestCreatives.getInterstitial());
                    bannerImage.setExtSpec(apiRequestCreatives.getExtSpec());
                    bannerImage.setAttr(apiRequestCreatives.getAttr());
                    bannerImage.setBannerSize(apiRequestCreatives.getBannerSize());
                    bannerImage.setImpressionTrackingUrl(apiRequestCreatives.getImpressionTrackingUrl());
                    bannerImage.setBrandName(apiRequestCreatives.getBrandName());
                    bannerImage.setImageUpload(apiRequestCreatives.getImageUpload());
                    bannerImage.setDestinationUrl(apiRequestCreatives.getDestinationUrl());
                    bannerImage.setCreativeAttributes(apiRequestCreatives.getCreativeAttributes());
                    bannerImageRepository.save(bannerImage);

                    auditLogServiceImpl.auditlogsave("creative",creativesId, Long.valueOf(header.getHeader("userId")),"Creative Banner update",apiRequestCreatives);

                    return buildResponse(200,Collections.singletonList(mapToInfo(updatedCreatives)),"creatives updated successfully");

                }
                case "audio" -> {

                    if(!apiRequestCreatives.getAudio().startsWith("https://"))
                    {

                        String cdnUrl = storageService.uploadBase64File(
                                apiRequestCreatives.getAudio(),
                                apiRequestCreatives.getType(),
                                "mp3"
                        );

                        creatives.setAudio(cdnUrl);
                    }
                    else
                    {
                        creatives.setAudio(apiRequestCreatives.getAudio());
                    }

                    creatives.setCustomerId(apiRequestCreatives.getCustomerId());
                    creatives.setSubId(apiRequestCreatives.getSubId());
                    creatives.setBrandCategory(apiRequestCreatives.getBrandCategory());
                    creatives.setIntervalStart(apiRequestCreatives.getIntervalStart());
                    creatives.setIntervalEnd(apiRequestCreatives.getIntervalEnd());
                    creatives.setTotalBudget(apiRequestCreatives.getTotalBudget());
                    creatives.setBidEcpm(apiRequestCreatives.getBidEcpm());
                    creatives.setCur(apiRequestCreatives.getCur());
                    creatives.setTotalCost(apiRequestCreatives.getTotalCost());
                    creatives.setHtmltemplate(apiRequestCreatives.getHtmltemplate());
                    creatives.setBids(apiRequestCreatives.getBids());
                    creatives.setClicks(apiRequestCreatives.getClicks());
                    creatives.setPixels(apiRequestCreatives.getPixels());
                    creatives.setWins(apiRequestCreatives.getWins());
                    creatives.setDailyBudget(apiRequestCreatives.getDailyBudget());
                    creatives.setHourlyBudget(apiRequestCreatives.getHourlyBudget());
                    creatives.setDailyCost(apiRequestCreatives.getDailyCost());
                    creatives.setCreatedAt(apiRequestCreatives.getCreatedAt());
                    creatives.setUpdatedAt(apiRequestCreatives.getUpdatedAt());
                    creatives.setName(apiRequestCreatives.getName());
                    creatives.setHourlyCost(apiRequestCreatives.getHourlyCost());
                    creatives.setDeals(apiRequestCreatives.getDeals());
                    creatives.setAudioDuration(apiRequestCreatives.getAudioDuration());
                    creatives.setAudioBitrate(apiRequestCreatives.getAudioBitrate());
                    creatives.setAudioProtocol(apiRequestCreatives.getAudioProtocol());
                    creatives.setAudioApi(apiRequestCreatives.getAudioApi());
                    creatives.setRules(apiRequestCreatives.getRules());
                    creatives.setInterstitial(apiRequestCreatives.getInterstitial());
                    creatives.setWidthRange(apiRequestCreatives.getWidthRange());
                    creatives.setHeightRange(apiRequestCreatives.getHeightRange());
                    creatives.setWidthHeightList(apiRequestCreatives.getWidthHeightList());
                    creatives.setExtSpec(apiRequestCreatives.getExtSpec());
                    creatives.setAttr(apiRequestCreatives.getAttr());
                    creatives.setAudioUrl(apiRequestCreatives.getAudioUrl());
                    creatives.setImpressionTrackingUrl(apiRequestCreatives.getImpressionTrackingUrl());
                    creatives.setBrandName(apiRequestCreatives.getBrandName());
                    creatives.setDestinationUrl(apiRequestCreatives.getDestinationUrl());
                    creatives.setContenttype(apiRequestCreatives.getContenttype());
                    creatives.setAudioUpload(apiRequestCreatives.getAudioUpload());
                    creatives.setPosition(apiRequestCreatives.getPosition());
                    creatives.setCreativeAttributes(apiRequestCreatives.getCreativeAttributes());

                    Creatives updatedCreatives =creativesRepository.save(creatives);

                    BannerAudio bannerAudio=bannerAudioRepository.findByCreativesId(creativesId);


                    if(!apiRequestCreatives.getAudio().startsWith("https://"))
                    {

                        String cdnUrl = storageService.uploadBase64File(
                                apiRequestCreatives.getAudio(),
                                apiRequestCreatives.getType(),
                                "mp3"
                        );

                        bannerAudio.setAudio(cdnUrl);
                    }
                    else
                    {
                        bannerAudio.setAudio(apiRequestCreatives.getAudio());
                    }

                    bannerAudio.setCustomerId(apiRequestCreatives.getCustomerId());
                    bannerAudio.setSubId(apiRequestCreatives.getSubId());
                    bannerAudio.setBrandCategory(apiRequestCreatives.getBrandCategory());
                    bannerAudio.setIntervalStart(apiRequestCreatives.getIntervalStart());
                    bannerAudio.setIntervalEnd(apiRequestCreatives.getIntervalEnd());
                    bannerAudio.setTotalBudget(apiRequestCreatives.getTotalBudget());
                    bannerAudio.setBidEcpm(apiRequestCreatives.getBidEcpm());
                    bannerAudio.setCur(apiRequestCreatives.getCur());
                    bannerAudio.setTotalCost(apiRequestCreatives.getTotalCost());
                    bannerAudio.setHtmltemplate(apiRequestCreatives.getHtmltemplate());
                    bannerAudio.setBids(apiRequestCreatives.getBids());
                    bannerAudio.setClicks(apiRequestCreatives.getClicks());
                    bannerAudio.setPixels(apiRequestCreatives.getPixels());
                    bannerAudio.setWins(apiRequestCreatives.getWins());
                    bannerAudio.setDailyBudget(apiRequestCreatives.getDailyBudget());
                    bannerAudio.setHourlyBudget(apiRequestCreatives.getHourlyBudget());
                    bannerAudio.setDailyCost(apiRequestCreatives.getDailyCost());
                    bannerAudio.setCreatedAt(apiRequestCreatives.getCreatedAt());
                    bannerAudio.setUpdatedAt(apiRequestCreatives.getUpdatedAt());
                    bannerAudio.setName(apiRequestCreatives.getName());
                    bannerAudio.setHourlyCost(apiRequestCreatives.getHourlyCost());
                    bannerAudio.setDeals(apiRequestCreatives.getDeals());
                    bannerAudio.setAudioDuration(apiRequestCreatives.getAudioDuration());
                    bannerAudio.setAudioBitrate(apiRequestCreatives.getAudioBitrate());
                    bannerAudio.setAudioProtocol(apiRequestCreatives.getAudioProtocol());
                    bannerAudio.setAudioApi(apiRequestCreatives.getAudioApi());
                    bannerAudio.setRules(apiRequestCreatives.getRules());
                    bannerAudio.setInterstitial(apiRequestCreatives.getInterstitial());
                    bannerAudio.setWidthRange(apiRequestCreatives.getWidthRange());
                    bannerAudio.setHeightRange(apiRequestCreatives.getHeightRange());
                    bannerAudio.setWidthHeightList(apiRequestCreatives.getWidthHeightList());
                    bannerAudio.setExtSpec(apiRequestCreatives.getExtSpec());
                    bannerAudio.setAttr(apiRequestCreatives.getAttr());
                    bannerAudio.setAudioUrl(apiRequestCreatives.getAudioUrl());
                    bannerAudio.setImpressionTrackingUrl(apiRequestCreatives.getImpressionTrackingUrl());
                    bannerAudio.setBrandName(apiRequestCreatives.getBrandName());
                    bannerAudio.setDestinationUrl(apiRequestCreatives.getDestinationUrl());
                    bannerAudio.setContenttype(apiRequestCreatives.getContenttype());
                    bannerAudio.setAudioUpload(apiRequestCreatives.getAudioUpload());
                    bannerAudio.setPosition(apiRequestCreatives.getPosition());
                    bannerAudio.setCreativeAttributes(apiRequestCreatives.getCreativeAttributes());
                    bannerAudioRepository.save(bannerAudio);
                    auditLogServiceImpl.auditlogsave("creative",creativesId, Long.valueOf(header.getHeader("userId")),"Creative Audio update",apiRequestCreatives);
                    return buildResponse(200,Collections.singletonList(mapToInfo(updatedCreatives)),"creatives updated successfully");
                }
                case "native" -> {



                    if(!apiRequestCreatives.getImage().startsWith("https://"))
                    {
                        String cdnUrl = storageService.uploadBase64File(
                                apiRequestCreatives.getImage(),
                                apiRequestCreatives.getType(),
                                "png"
                        );

                        creatives.setImage(cdnUrl);

                    }
                    else
                    {
                        creatives.setImage(apiRequestCreatives.getImage());
                    }


                    creatives.setCustomerId(apiRequestCreatives.getCustomerId());
                    creatives.setSubId(apiRequestCreatives.getSubId());
                    creatives.setBrandCategory(apiRequestCreatives.getBrandCategory());
                    creatives.setIntervalStart(apiRequestCreatives.getIntervalStart());
                    creatives.setIntervalEnd(apiRequestCreatives.getIntervalEnd());
                    creatives.setTotalBudget(apiRequestCreatives.getTotalBudget());
                    creatives.setBidEcpm(apiRequestCreatives.getBidEcpm());
                    creatives.setCur(apiRequestCreatives.getCur());
                    creatives.setTotalCost(apiRequestCreatives.getTotalCost());
                    creatives.setHtmltemplate(apiRequestCreatives.getHtmltemplate());
                    creatives.setBids(apiRequestCreatives.getBids());
                    creatives.setClicks(apiRequestCreatives.getClicks());
                    creatives.setPixels(apiRequestCreatives.getPixels());
                    creatives.setWins(apiRequestCreatives.getWins());
                    creatives.setDailyBudget(apiRequestCreatives.getDailyBudget());
                    creatives.setHourlyBudget(apiRequestCreatives.getHourlyBudget());
                    creatives.setDailyCost(apiRequestCreatives.getDailyCost());
                    creatives.setCreatedAt(apiRequestCreatives.getCreatedAt());
                    creatives.setUpdatedAt(apiRequestCreatives.getUpdatedAt());
                    creatives.setName(apiRequestCreatives.getName());
                    creatives.setHourlyCost(apiRequestCreatives.getHourlyCost());
                    creatives.setDeals(apiRequestCreatives.getDeals());
                    creatives.setRules(apiRequestCreatives.getRules());
                    creatives.setInterstitial(apiRequestCreatives.getInterstitial());
                    creatives.setWidthRange(apiRequestCreatives.getWidthRange());
                    creatives.setHeightRange(apiRequestCreatives.getHeightRange());
                    creatives.setWidthHeightList(apiRequestCreatives.getWidthHeightList());
                    creatives.setNativeAssets(apiRequestCreatives.getNativeAssets());
                    creatives.setNativeLink(apiRequestCreatives.getNativeLink());
                    creatives.setNativeTrkUrls(apiRequestCreatives.getNativeTrkUrls());
                    creatives.setNativeJsTracker(apiRequestCreatives.getNativeJsTracker());
                    creatives.setNativeContext(apiRequestCreatives.getNativeContext());
                    creatives.setNativeContextsubtyp(apiRequestCreatives.getNativeContextsubtyp());
                    creatives.setNativePlcmttype(apiRequestCreatives.getNativePlcmttype());
                    creatives.setNativePlcmtct(apiRequestCreatives.getNativePlcmtct());
                    creatives.setExtSpec(apiRequestCreatives.getExtSpec());
                    creatives.setAttr(apiRequestCreatives.getAttr());
                    creatives.setImageUrl(apiRequestCreatives.getImageUrl());
                    creatives.setDestinationUrl(apiRequestCreatives.getDestinationUrl());
                    creatives.setImpressionTrackingUrl(apiRequestCreatives.getImpressionTrackingUrl());
                    creatives.setBrandDomain(apiRequestCreatives.getBrandDomain());
                    creatives.setBody(apiRequestCreatives.getBody());
                    creatives.setHeadLine(apiRequestCreatives.getHeadLine());
                    creatives.setBrand(apiRequestCreatives.getBrand());
                    creatives.setCtaText(apiRequestCreatives.getCtaText());
                    creatives.setSponsoredLabel(apiRequestCreatives.getSponsoredLabel());
                    creatives.setMediaType(apiRequestCreatives.getMediaType());
                    creatives.setVideo(apiRequestCreatives.getVideo());
                    creatives.setIconLogo(apiRequestCreatives.getIconLogo());
                    creatives.setContenttype(apiRequestCreatives.getContenttype());
                    creatives.setIconType(apiRequestCreatives.getIconType());
                    creatives.setPosition(apiRequestCreatives.getPosition());
                    creatives.setLink(apiRequestCreatives.getLink());
                    creatives.setCreativeAttributes(apiRequestCreatives.getCreativeAttributes());
                    Creatives updatedCreatives =creativesRepository.save(creatives);

                    BannerNative bannerNative=bannerNativeRepository.findByCreativesId(creativesId);

                    if(!apiRequestCreatives.getImage().startsWith("https://"))
                    {
                        String cdnUrl = storageService.uploadBase64File(
                                apiRequestCreatives.getImage(),
                                apiRequestCreatives.getType(),
                                "png"
                        );

                        bannerNative.setImage(cdnUrl);

                    }
                    else
                    {
                        bannerNative.setImage(apiRequestCreatives.getImage());
                    }

                    bannerNative.setCustomerId(apiRequestCreatives.getCustomerId());
                    bannerNative.setSubId(apiRequestCreatives.getSubId());
                    bannerNative.setBrandCategory(apiRequestCreatives.getBrandCategory());
                    bannerNative.setIntervalStart(apiRequestCreatives.getIntervalStart());
                    bannerNative.setIntervalEnd(apiRequestCreatives.getIntervalEnd());
                    bannerNative.setTotalBudget(apiRequestCreatives.getTotalBudget());
                    bannerNative.setBidEcpm(apiRequestCreatives.getBidEcpm());
                    bannerNative.setCur(apiRequestCreatives.getCur());
                    bannerNative.setTotalCost(apiRequestCreatives.getTotalCost());
                    bannerNative.setHtmltemplate(apiRequestCreatives.getHtmltemplate());
                    bannerNative.setBids(apiRequestCreatives.getBids());
                    bannerNative.setClicks(apiRequestCreatives.getClicks());
                    bannerNative.setPixels(apiRequestCreatives.getPixels());
                    bannerNative.setWins(apiRequestCreatives.getWins());
                    bannerNative.setDailyBudget(apiRequestCreatives.getDailyBudget());
                    bannerNative.setHourlyBudget(apiRequestCreatives.getHourlyBudget());
                    bannerNative.setDailyCost(apiRequestCreatives.getDailyCost());
                    bannerNative.setCreatedAt(apiRequestCreatives.getCreatedAt());
                    bannerNative.setUpdatedAt(apiRequestCreatives.getUpdatedAt());
                    bannerNative.setName(apiRequestCreatives.getName());
                    bannerNative.setHourlyCost(apiRequestCreatives.getHourlyCost());
                    bannerNative.setDeals(apiRequestCreatives.getDeals());
                    bannerNative.setRules(apiRequestCreatives.getRules());
                    bannerNative.setInterstitial(apiRequestCreatives.getInterstitial());
                    bannerNative.setWidthRange(apiRequestCreatives.getWidthRange());
                    bannerNative.setHeightRange(apiRequestCreatives.getHeightRange());
                    bannerNative.setWidthHeightList(apiRequestCreatives.getWidthHeightList());
                    bannerNative.setNativeAssets(apiRequestCreatives.getNativeAssets());
                    bannerNative.setNativeLink(apiRequestCreatives.getNativeLink());
                    bannerNative.setNativeTrkUrls(apiRequestCreatives.getNativeTrkUrls());
                    bannerNative.setNativeJsTracker(apiRequestCreatives.getNativeJsTracker());
                    bannerNative.setNativeContext(apiRequestCreatives.getNativeContext());
                    bannerNative.setNativeContextsubtyp(apiRequestCreatives.getNativeContextsubtyp());
                    bannerNative.setNativePlcmttype(apiRequestCreatives.getNativePlcmttype());
                    bannerNative.setNativePlcmtct(apiRequestCreatives.getNativePlcmtct());
                    bannerNative.setExtSpec(apiRequestCreatives.getExtSpec());
                    bannerNative.setAttr(apiRequestCreatives.getAttr());
                    bannerNative.setImageUrl(apiRequestCreatives.getImageUrl());
                    bannerNative.setDestinationUrl(apiRequestCreatives.getDestinationUrl());
                    bannerNative.setImpressionTrackingUrl(apiRequestCreatives.getImpressionTrackingUrl());
                    bannerNative.setBrandDomain(apiRequestCreatives.getBrandDomain());
                    bannerNative.setBody(apiRequestCreatives.getBody());
                    bannerNative.setHeadLine(apiRequestCreatives.getHeadLine());
                    bannerNative.setBrand(apiRequestCreatives.getBrand());
                    bannerNative.setCtaText(apiRequestCreatives.getCtaText());
                    bannerNative.setSponsoredLabel(apiRequestCreatives.getSponsoredLabel());
                    bannerNative.setMediaType(apiRequestCreatives.getMediaType());
                    bannerNative.setVideo(apiRequestCreatives.getVideo());
                    bannerNative.setIconLogo(apiRequestCreatives.getIconLogo());
                    bannerNative.setContenttype(apiRequestCreatives.getContenttype());
                    bannerNative.setIconType(apiRequestCreatives.getIconType());
                    bannerNative.setPosition(apiRequestCreatives.getPosition());
                    bannerNative.setLink(apiRequestCreatives.getLink());
                    bannerNative.setCreativeAttributes(apiRequestCreatives.getCreativeAttributes());
                    bannerNativeRepository.save(bannerNative);
                    auditLogServiceImpl.auditlogsave("creative",creativesId, Long.valueOf(header.getHeader("userId")),"Creative Native update",apiRequestCreatives);
                    return buildResponse(200,Collections.singletonList(mapToInfo(updatedCreatives)),"creatives updated successfully");

                }
                case "video" -> {

                    if(!apiRequestCreatives.getVideo().startsWith("https://"))
                    {
                        String cdnUrl = storageService.uploadBase64File(
                                apiRequestCreatives.getVideo(),
                                apiRequestCreatives.getType(),
                                "mp4"
                        );

                        creatives.setVideo(cdnUrl);

                    }
                    else
                    {
                        creatives.setVideo(apiRequestCreatives.getVideo());
                    }


                    creatives.setCustomerId(apiRequestCreatives.getCustomerId());
                    creatives.setSubId(apiRequestCreatives.getSubId());
                    creatives.setBrandCategory(apiRequestCreatives.getBrandCategory());
                    creatives.setIntervalStart(apiRequestCreatives.getIntervalStart());
                    creatives.setIntervalEnd(apiRequestCreatives.getIntervalEnd());
                    creatives.setTotalBudget(apiRequestCreatives.getTotalBudget());
                    creatives.setVastVideoWidth(apiRequestCreatives.getVastVideoWidth());
                    creatives.setVastVideoHeight(apiRequestCreatives.getVastVideoHeight());
                    creatives.setVastVideoLinearity(apiRequestCreatives.getVastVideoLinearity());
                    creatives.setBidEcpm(apiRequestCreatives.getBidEcpm());
                    creatives.setCur(apiRequestCreatives.getCur());
                    creatives.setVastVideoDuration(apiRequestCreatives.getVastVideoDuration());
                    creatives.setVastVideoType(apiRequestCreatives.getVastVideoType());
                    creatives.setVastVideoProtocol(apiRequestCreatives.getVastVideoProtocol());
                    creatives.setBids(apiRequestCreatives.getBids());
                    creatives.setClicks(apiRequestCreatives.getClicks());
                    creatives.setPixels(apiRequestCreatives.getPixels());
                    creatives.setWins(apiRequestCreatives.getWins());
                    creatives.setTotalCost(apiRequestCreatives.getTotalCost());
                    creatives.setDailyCost(apiRequestCreatives.getDailyCost());
                    creatives.setDailyBudget(apiRequestCreatives.getDailyBudget());
                    creatives.setFrequencySpec(apiRequestCreatives.getFrequencySpec());
                    creatives.setFrequencyExpire(apiRequestCreatives.getFrequencyExpire());
                    creatives.setFrequencyCount(apiRequestCreatives.getFrequencyCount());
                    creatives.setCreatedAt(apiRequestCreatives.getCreatedAt());
                    creatives.setUpdatedAt(apiRequestCreatives.getUpdatedAt());
                    creatives.setHourlyBudget(apiRequestCreatives.getHourlyBudget());
                    creatives.setName(apiRequestCreatives.getName());
                    creatives.setTargetId(apiRequestCreatives.getTargetId());
                    creatives.setHourlyCost(apiRequestCreatives.getHourlyCost());
                    creatives.setVastVideoBitrate(apiRequestCreatives.getVastVideoBitrate());
                    creatives.setMimeType(apiRequestCreatives.getMimeType());
                    creatives.setDeals(apiRequestCreatives.getDeals());
                    creatives.setWidthRange(apiRequestCreatives.getWidthRange());
                    creatives.setHeightRange(apiRequestCreatives.getHeightRange());
                    creatives.setWidthHeightList(apiRequestCreatives.getWidthHeightList());
                    creatives.setRules(apiRequestCreatives.getRules());
                    creatives.setInterstitial(apiRequestCreatives.getInterstitial());
                    creatives.setExtSpec(apiRequestCreatives.getExtSpec());
                    creatives.setAttr(apiRequestCreatives.getAttr());
                    creatives.setDestinationUrl(apiRequestCreatives.getDestinationUrl());
                    creatives.setImpressionTrackingUrl(apiRequestCreatives.getImpressionTrackingUrl());
                    creatives.setBrandName(apiRequestCreatives.getBrandName());
                    creatives.setVideoUrl(apiRequestCreatives.getVideoUrl());
                    creatives.setVideoUpload(apiRequestCreatives.getVideoUpload());
                    creatives.setContenttype(apiRequestCreatives.getContenttype());
                    creatives.setPosition(apiRequestCreatives.getPosition());
                    creatives.setVastXml(apiRequestCreatives.getVastXml());
                    creatives.setCreativeAttributes(apiRequestCreatives.getCreativeAttributes());

                    Creatives updatedCreatives =creativesRepository.save(creatives);

                    BannerVideos bannerVideos=bannerVideosRepository.findByCreativesId(creativesId);

                    if(!apiRequestCreatives.getVideo().startsWith("https://"))
                    {
                        String cdnUrl = storageService.uploadBase64File(
                                apiRequestCreatives.getVideo(),
                                apiRequestCreatives.getType(),
                                "mp4"
                        );

                        bannerVideos.setVideo(cdnUrl);

                    }
                    else
                    {
                        bannerVideos.setVideo(apiRequestCreatives.getVideo());
                    }
                    bannerVideos.setVastXml(genarateVastXML(updatedCreatives,campaignRepository.findById(bannerVideos.getCampaignId()).orElse(null),bannerVideos.getCampaignId()));
                    bannerVideos.setCustomerId(apiRequestCreatives.getCustomerId());
                    bannerVideos.setSubId(apiRequestCreatives.getSubId());
                    bannerVideos.setBrandCategory(apiRequestCreatives.getBrandCategory());
                    bannerVideos.setIntervalStart(apiRequestCreatives.getIntervalStart());
                    bannerVideos.setIntervalEnd(apiRequestCreatives.getIntervalEnd());
                    bannerVideos.setTotalBudget(apiRequestCreatives.getTotalBudget());
                    bannerVideos.setVastVideoWidth(apiRequestCreatives.getVastVideoWidth());
                    bannerVideos.setVastVideoHeight(apiRequestCreatives.getVastVideoHeight());
                    bannerVideos.setVastVideoLinearity(apiRequestCreatives.getVastVideoLinearity());
                    bannerVideos.setBidEcpm(apiRequestCreatives.getBidEcpm());
                    bannerVideos.setCur(apiRequestCreatives.getCur());
                    bannerVideos.setVastVideoDuration(apiRequestCreatives.getVastVideoDuration());
                    bannerVideos.setVastVideoType(apiRequestCreatives.getVastVideoType());
                    bannerVideos.setVastVideoProtocol(apiRequestCreatives.getVastVideoProtocol());
                    bannerVideos.setBids(apiRequestCreatives.getBids());
                    bannerVideos.setClicks(apiRequestCreatives.getClicks());
                    bannerVideos.setPixels(apiRequestCreatives.getPixels());
                    bannerVideos.setWins(apiRequestCreatives.getWins());
                    bannerVideos.setTotalCost(apiRequestCreatives.getTotalCost());
                    bannerVideos.setDailyCost(apiRequestCreatives.getDailyCost());
                    bannerVideos.setDailyBudget(apiRequestCreatives.getDailyBudget());
                    bannerVideos.setFrequencySpec(apiRequestCreatives.getFrequencySpec());
                    bannerVideos.setFrequencyExpire(apiRequestCreatives.getFrequencyExpire());
                    bannerVideos.setFrequencyCount(apiRequestCreatives.getFrequencyCount());
                    bannerVideos.setCreatedAt(apiRequestCreatives.getCreatedAt());
                    bannerVideos.setUpdatedAt(apiRequestCreatives.getUpdatedAt());
                    bannerVideos.setHourlyBudget(apiRequestCreatives.getHourlyBudget());
                    bannerVideos.setName(apiRequestCreatives.getName());
                    bannerVideos.setTargetId(apiRequestCreatives.getTargetId());
                    bannerVideos.setHourlyCost(apiRequestCreatives.getHourlyCost());
                    bannerVideos.setVastVideoBitrate(apiRequestCreatives.getVastVideoBitrate());
                    bannerVideos.setMimeType(apiRequestCreatives.getMimeType());
                    bannerVideos.setDeals(apiRequestCreatives.getDeals());
                    bannerVideos.setWidthRange(apiRequestCreatives.getWidthRange());
                    bannerVideos.setHeightRange(apiRequestCreatives.getHeightRange());
                    bannerVideos.setWidthHeightList(apiRequestCreatives.getWidthHeightList());
                    bannerVideos.setRules(apiRequestCreatives.getRules());
                    bannerVideos.setInterstitial(apiRequestCreatives.getInterstitial());
                    bannerVideos.setExtSpec(apiRequestCreatives.getExtSpec());
                    bannerVideos.setAttr(apiRequestCreatives.getAttr());
                    bannerVideos.setDestinationUrl(apiRequestCreatives.getDestinationUrl());
                    bannerVideos.setImpressionTrackingUrl(apiRequestCreatives.getImpressionTrackingUrl());
                    bannerVideos.setBrandName(apiRequestCreatives.getBrandName());
                    bannerVideos.setVideoUrl(apiRequestCreatives.getVideoUrl());
                    bannerVideos.setVideoUpload(apiRequestCreatives.getVideoUpload());
                    bannerVideos.setContenttype(apiRequestCreatives.getContenttype());
                    bannerVideos.setPosition(apiRequestCreatives.getPosition());
                    bannerVideos.setCreativeAttributes(apiRequestCreatives.getCreativeAttributes());
                    bannerVideosRepository.save(bannerVideos);


                    if ("video".equals(apiRequestCreatives.getType())) {

                        CreativesEventTrackingUrl trackingUrl =
                                creativesEventTrackingUrlRepository.findByCreativesId(creativesId);


                        trackingUrl.setEventTrackingUrl(apiRequestCreatives.getEventTrackingUrl());

                        CreativesCompanionAd companionAd =
                                creativesCompanionAdRepository.findByCreativesId(creativesId);


                        companionAd.setCompanionImage(apiRequestCreatives.getCompanionImage());
                        companionAd.setCompanionDestinationUrl(apiRequestCreatives.getCompanionDestinationUrl());
                        companionAd.setCompanionImpressionTrackingURL(
                                apiRequestCreatives.getCompanionImpressionTrackingURL());

                        creativesEventTrackingUrlRepository.save(trackingUrl);
                        creativesCompanionAdRepository.save(companionAd);
                    }


                    auditLogServiceImpl.auditlogsave("creative",creativesId, Long.valueOf(header.getHeader("userId")),"Creative Video update",apiRequestCreatives);

                    return buildResponse(200,Collections.singletonList(mapToInfo(updatedCreatives)),"creatives updated successfully");

                }
            }
        }
        else
        {
            switch (type)
            {
                case "audio"->
                {

                    if(!apiRequestCreatives.getAudio().startsWith("https://"))
                    {

                        String cdnUrl = storageService.uploadBase64File(
                                apiRequestCreatives.getAudio(),
                                apiRequestCreatives.getType(),
                                "mp3"
                        );

                        creatives.setAudio(cdnUrl);
                    }
                    else
                    {
                        creatives.setAudio(apiRequestCreatives.getAudio());
                    }

                    creatives.setCustomerId(apiRequestCreatives.getCustomerId());
                    creatives.setSubId(apiRequestCreatives.getSubId());
                    creatives.setBrandCategory(apiRequestCreatives.getBrandCategory());
                    creatives.setIntervalStart(apiRequestCreatives.getIntervalStart());
                    creatives.setIntervalEnd(apiRequestCreatives.getIntervalEnd());
                    creatives.setTotalBudget(apiRequestCreatives.getTotalBudget());
                    creatives.setBidEcpm(apiRequestCreatives.getBidEcpm());
                    creatives.setCur(apiRequestCreatives.getCur());
                    creatives.setTotalCost(apiRequestCreatives.getTotalCost());
                    creatives.setHtmltemplate(apiRequestCreatives.getHtmltemplate());
                    creatives.setBids(apiRequestCreatives.getBids());
                    creatives.setClicks(apiRequestCreatives.getClicks());
                    creatives.setPixels(apiRequestCreatives.getPixels());
                    creatives.setWins(apiRequestCreatives.getWins());
                    creatives.setDailyBudget(apiRequestCreatives.getDailyBudget());
                    creatives.setHourlyBudget(apiRequestCreatives.getHourlyBudget());
                    creatives.setDailyCost(apiRequestCreatives.getDailyCost());
                    creatives.setCreatedAt(apiRequestCreatives.getCreatedAt());
                    creatives.setUpdatedAt(apiRequestCreatives.getUpdatedAt());
                    creatives.setName(apiRequestCreatives.getName());
                    creatives.setHourlyCost(apiRequestCreatives.getHourlyCost());
                    creatives.setDeals(apiRequestCreatives.getDeals());
                    creatives.setAudioDuration(apiRequestCreatives.getAudioDuration());
                    creatives.setAudioBitrate(apiRequestCreatives.getAudioBitrate());
                    creatives.setAudioProtocol(apiRequestCreatives.getAudioProtocol());
                    creatives.setAudioApi(apiRequestCreatives.getAudioApi());
                    creatives.setRules(apiRequestCreatives.getRules());
                    creatives.setInterstitial(apiRequestCreatives.getInterstitial());
                    creatives.setWidthRange(apiRequestCreatives.getWidthRange());
                    creatives.setHeightRange(apiRequestCreatives.getHeightRange());
                    creatives.setWidthHeightList(apiRequestCreatives.getWidthHeightList());
                    creatives.setExtSpec(apiRequestCreatives.getExtSpec());
                    creatives.setAttr(apiRequestCreatives.getAttr());
                    creatives.setAudioUrl(apiRequestCreatives.getAudioUrl());
                    creatives.setImpressionTrackingUrl(apiRequestCreatives.getImpressionTrackingUrl());
                    creatives.setBrandName(apiRequestCreatives.getBrandName());
                    creatives.setDestinationUrl(apiRequestCreatives.getDestinationUrl());
                    creatives.setContenttype(apiRequestCreatives.getContenttype());
                    creatives.setAudioUpload(apiRequestCreatives.getAudioUpload());
                    creatives.setPosition(apiRequestCreatives.getPosition());
                    creatives.setCreativeAttributes(apiRequestCreatives.getCreativeAttributes());
                    Creatives updatedCreatives =creativesRepository.save(creatives);
                    auditLogServiceImpl.auditlogsave("creative",creativesId, Long.valueOf(header.getHeader("userId")),"Creative Audio update",apiRequestCreatives);

                    return buildResponse(200,Collections.singletonList(mapToInfo(updatedCreatives))," creatives updated successfully");

                }

                case "video" ->
                {

                    if(!apiRequestCreatives.getVideo().startsWith("https://"))
                    {
                        String cdnUrl = storageService.uploadBase64File(
                                apiRequestCreatives.getVideo(),
                                apiRequestCreatives.getType(),
                                "mp4"
                        );

                        creatives.setVideo(cdnUrl);

                    }
                    else
                    {
                        creatives.setVideo(apiRequestCreatives.getVideo());
                    }

                    creatives.setCustomerId(apiRequestCreatives.getCustomerId());
                    creatives.setSubId(apiRequestCreatives.getSubId());
                    creatives.setBrandCategory(apiRequestCreatives.getBrandCategory());
                    creatives.setIntervalStart(apiRequestCreatives.getIntervalStart());
                    creatives.setIntervalEnd(apiRequestCreatives.getIntervalEnd());
                    creatives.setTotalBudget(apiRequestCreatives.getTotalBudget());
                    creatives.setVastVideoWidth(apiRequestCreatives.getVastVideoWidth());
                    creatives.setVastVideoHeight(apiRequestCreatives.getVastVideoHeight());
                    creatives.setVastVideoLinearity(apiRequestCreatives.getVastVideoLinearity());
                    creatives.setBidEcpm(apiRequestCreatives.getBidEcpm());
                    creatives.setCur(apiRequestCreatives.getCur());
                    creatives.setVastVideoDuration(apiRequestCreatives.getVastVideoDuration());
                    creatives.setVastVideoType(apiRequestCreatives.getVastVideoType());
                    creatives.setVastVideoProtocol(apiRequestCreatives.getVastVideoProtocol());
                    creatives.setBids(apiRequestCreatives.getBids());
                    creatives.setClicks(apiRequestCreatives.getClicks());
                    creatives.setPixels(apiRequestCreatives.getPixels());
                    creatives.setWins(apiRequestCreatives.getWins());
                    creatives.setTotalCost(apiRequestCreatives.getTotalCost());
                    creatives.setDailyCost(apiRequestCreatives.getDailyCost());
                    creatives.setDailyBudget(apiRequestCreatives.getDailyBudget());
                    creatives.setFrequencySpec(apiRequestCreatives.getFrequencySpec());
                    creatives.setFrequencyExpire(apiRequestCreatives.getFrequencyExpire());
                    creatives.setFrequencyCount(apiRequestCreatives.getFrequencyCount());
                    creatives.setCreatedAt(apiRequestCreatives.getCreatedAt());
                    creatives.setUpdatedAt(apiRequestCreatives.getUpdatedAt());
                    creatives.setHourlyBudget(apiRequestCreatives.getHourlyBudget());
                    creatives.setName(apiRequestCreatives.getName());
                    creatives.setTargetId(apiRequestCreatives.getTargetId());
                    creatives.setHourlyCost(apiRequestCreatives.getHourlyCost());
                    creatives.setVastVideoBitrate(apiRequestCreatives.getVastVideoBitrate());
                    creatives.setMimeType(apiRequestCreatives.getMimeType());
                    creatives.setDeals(apiRequestCreatives.getDeals());
                    creatives.setWidthRange(apiRequestCreatives.getWidthRange());
                    creatives.setHeightRange(apiRequestCreatives.getHeightRange());
                    creatives.setWidthHeightList(apiRequestCreatives.getWidthHeightList());
                    creatives.setRules(apiRequestCreatives.getRules());
                    creatives.setInterstitial(apiRequestCreatives.getInterstitial());
                    creatives.setExtSpec(apiRequestCreatives.getExtSpec());
                    creatives.setAttr(apiRequestCreatives.getAttr());
                    creatives.setDestinationUrl(apiRequestCreatives.getDestinationUrl());
                    creatives.setImpressionTrackingUrl(apiRequestCreatives.getImpressionTrackingUrl());
                    creatives.setBrandName(apiRequestCreatives.getBrandName());
                    creatives.setVideoUrl(apiRequestCreatives.getVideoUrl());
                    creatives.setVideoUpload(apiRequestCreatives.getVideoUpload());
                    creatives.setContenttype(apiRequestCreatives.getContenttype());
                    creatives.setPosition(apiRequestCreatives.getPosition());
                    creatives.setVastXml(apiRequestCreatives.getVastXml());
                    creatives.setCreativeAttributes(apiRequestCreatives.getCreativeAttributes());
                    Creatives updatedCreatives =creativesRepository.save(creatives);

                    if ("video".equals(apiRequestCreatives.getType())) {

                        CreativesEventTrackingUrl trackingUrl =
                                creativesEventTrackingUrlRepository.findByCreativesId(creativesId);


                        trackingUrl.setEventTrackingUrl(apiRequestCreatives.getEventTrackingUrl());

                        CreativesCompanionAd companionAd =
                                creativesCompanionAdRepository.findByCreativesId(creativesId);


                        companionAd.setCompanionImage(apiRequestCreatives.getCompanionImage());
                        companionAd.setCompanionDestinationUrl(apiRequestCreatives.getCompanionDestinationUrl());
                        companionAd.setCompanionImpressionTrackingURL(
                                apiRequestCreatives.getCompanionImpressionTrackingURL());

                        creativesEventTrackingUrlRepository.save(trackingUrl);
                        creativesCompanionAdRepository.save(companionAd);
                    }


                    auditLogServiceImpl.auditlogsave("creative",creativesId, Long.valueOf(header.getHeader("userId")),"Creative Video update",apiRequestCreatives);
                    return buildResponse(200,Collections.singletonList(mapToInfo(updatedCreatives))," creatives updated successfully");

                }

                case "native"->
                {

                    if(!apiRequestCreatives.getImage().startsWith("https://"))
                    {
                        String cdnUrl = storageService.uploadBase64File(
                                apiRequestCreatives.getImage(),
                                apiRequestCreatives.getType(),
                                "png"
                        );

                        creatives.setImage(cdnUrl);

                    }
                    else
                    {
                        creatives.setImage(apiRequestCreatives.getImage());
                    }


                    creatives.setCustomerId(apiRequestCreatives.getCustomerId());
                    creatives.setSubId(apiRequestCreatives.getSubId());
                    creatives.setBrandCategory(apiRequestCreatives.getBrandCategory());
                    creatives.setIntervalStart(apiRequestCreatives.getIntervalStart());
                    creatives.setIntervalEnd(apiRequestCreatives.getIntervalEnd());
                    creatives.setTotalBudget(apiRequestCreatives.getTotalBudget());
                    creatives.setBidEcpm(apiRequestCreatives.getBidEcpm());
                    creatives.setCur(apiRequestCreatives.getCur());
                    creatives.setTotalCost(apiRequestCreatives.getTotalCost());
                    creatives.setHtmltemplate(apiRequestCreatives.getHtmltemplate());
                    creatives.setBids(apiRequestCreatives.getBids());
                    creatives.setClicks(apiRequestCreatives.getClicks());
                    creatives.setPixels(apiRequestCreatives.getPixels());
                    creatives.setWins(apiRequestCreatives.getWins());
                    creatives.setDailyBudget(apiRequestCreatives.getDailyBudget());
                    creatives.setHourlyBudget(apiRequestCreatives.getHourlyBudget());
                    creatives.setDailyCost(apiRequestCreatives.getDailyCost());
                    creatives.setCreatedAt(apiRequestCreatives.getCreatedAt());
                    creatives.setUpdatedAt(apiRequestCreatives.getUpdatedAt());
                    creatives.setName(apiRequestCreatives.getName());
                    creatives.setHourlyCost(apiRequestCreatives.getHourlyCost());
                    creatives.setDeals(apiRequestCreatives.getDeals());
                    creatives.setRules(apiRequestCreatives.getRules());
                    creatives.setInterstitial(apiRequestCreatives.getInterstitial());
                    creatives.setWidthRange(apiRequestCreatives.getWidthRange());
                    creatives.setHeightRange(apiRequestCreatives.getHeightRange());
                    creatives.setWidthHeightList(apiRequestCreatives.getWidthHeightList());
                    creatives.setNativeAssets(apiRequestCreatives.getNativeAssets());
                    creatives.setNativeLink(apiRequestCreatives.getNativeLink());
                    creatives.setNativeTrkUrls(apiRequestCreatives.getNativeTrkUrls());
                    creatives.setNativeJsTracker(apiRequestCreatives.getNativeJsTracker());
                    creatives.setNativeContext(apiRequestCreatives.getNativeContext());
                    creatives.setNativeContextsubtyp(apiRequestCreatives.getNativeContextsubtyp());
                    creatives.setNativePlcmttype(apiRequestCreatives.getNativePlcmttype());
                    creatives.setNativePlcmtct(apiRequestCreatives.getNativePlcmtct());
                    creatives.setExtSpec(apiRequestCreatives.getExtSpec());
                    creatives.setAttr(apiRequestCreatives.getAttr());
                    creatives.setImageUrl(apiRequestCreatives.getImageUrl());
                    creatives.setDestinationUrl(apiRequestCreatives.getDestinationUrl());
                    creatives.setImpressionTrackingUrl(apiRequestCreatives.getImpressionTrackingUrl());
                    creatives.setBrandDomain(apiRequestCreatives.getBrandDomain());
                    creatives.setBody(apiRequestCreatives.getBody());
                    creatives.setHeadLine(apiRequestCreatives.getHeadLine());
                    creatives.setBrand(apiRequestCreatives.getBrand());
                    creatives.setCtaText(apiRequestCreatives.getCtaText());
                    creatives.setSponsoredLabel(apiRequestCreatives.getSponsoredLabel());
                    creatives.setMediaType(apiRequestCreatives.getMediaType());
                    creatives.setVideo(apiRequestCreatives.getVideo());
                    creatives.setIconLogo(apiRequestCreatives.getIconLogo());
                    creatives.setContenttype(apiRequestCreatives.getContenttype());
                    creatives.setIconType(apiRequestCreatives.getIconType());
                    creatives.setPosition(apiRequestCreatives.getPosition());
                    creatives.setLink(apiRequestCreatives.getLink());
                    creatives.setCreativeAttributes(apiRequestCreatives.getCreativeAttributes());
                    Creatives updatedCreatives =creativesRepository.save(creatives);
                    auditLogServiceImpl.auditlogsave("creative",creativesId, Long.valueOf(header.getHeader("userId")),"Creative Native update",apiRequestCreatives);

                    return buildResponse(200,Collections.singletonList(mapToInfo(updatedCreatives))," creatives updated successfully");

                }

                case "banner" ->
                {

                    if(!apiRequestCreatives.getImage().startsWith("https://")) {
                        String cdnUrl = storageService.uploadBase64File(
                                apiRequestCreatives.getImage(),
                                apiRequestCreatives.getType(),
                                "png"
                        );

                        creatives.setImage(cdnUrl);

                    }
                    else
                    {
                        creatives.setImage(apiRequestCreatives.getImage());

                    }

                    creatives.setCustomerId(apiRequestCreatives.getCustomerId());
                    creatives.setSubId(apiRequestCreatives.getSubId());
                    creatives.setType(apiRequestCreatives.getType());
                    creatives.setBrandCategory(apiRequestCreatives.getBrandCategory());
                    creatives.setIntervalStart(apiRequestCreatives.getIntervalStart());
                    creatives.setIntervalEnd(apiRequestCreatives.getIntervalEnd());
                    creatives.setTotalBudget(apiRequestCreatives.getTotalBudget());
                    creatives.setWidth(apiRequestCreatives.getWidth());
                    creatives.setHeight(apiRequestCreatives.getHeight());
                    creatives.setBidEcpm(apiRequestCreatives.getBidEcpm());
                    creatives.setCur(apiRequestCreatives.getCur());
                    creatives.setTotalCost(apiRequestCreatives.getTotalCost());
                    creatives.setContenttype(apiRequestCreatives.getContenttype());
                    creatives.setImageUrl(apiRequestCreatives.getImageUrl());
                    creatives.setHtmltemplate(apiRequestCreatives.getHtmltemplate());
                    creatives.setBids(apiRequestCreatives.getBids());
                    creatives.setClicks(apiRequestCreatives.getClicks());
                    creatives.setPixels(apiRequestCreatives.getPixels());
                    creatives.setWins(apiRequestCreatives.getWins());
                    creatives.setDailyBudget(apiRequestCreatives.getDailyBudget());
                    creatives.setHourlyBudget(apiRequestCreatives.getHourlyBudget());
                    creatives.setDailyCost(apiRequestCreatives.getDailyCost());
                    creatives.setTargetId(apiRequestCreatives.getTargetId());
                    creatives.setCreatedAt(apiRequestCreatives.getCreatedAt());
                    creatives.setUpdatedAt(apiRequestCreatives.getUpdatedAt());
                    creatives.setName(apiRequestCreatives.getName());
                    creatives.setFrequencySpec(apiRequestCreatives.getFrequencySpec());
                    creatives.setFrequencyExpire(apiRequestCreatives.getFrequencyExpire());
                    creatives.setFrequencyCount(apiRequestCreatives.getFrequencyCount());
                    creatives.setHourlyCost(apiRequestCreatives.getHourlyCost());
                    creatives.setDeals(apiRequestCreatives.getDeals());
                    creatives.setWidthRange(apiRequestCreatives.getWidthRange());
                    creatives.setHeightRange(apiRequestCreatives.getHeightRange());
                    creatives.setWidthHeightList(apiRequestCreatives.getWidthHeightList());
                    creatives.setRules(apiRequestCreatives.getRules());
                    creatives.setPosition(apiRequestCreatives.getPosition());
                    creatives.setInterstitial(apiRequestCreatives.getInterstitial());
                    creatives.setExtSpec(apiRequestCreatives.getExtSpec());
                    creatives.setAttr(apiRequestCreatives.getAttr());
                    creatives.setBannerSize(apiRequestCreatives.getBannerSize());
                    creatives.setImpressionTrackingUrl(apiRequestCreatives.getImpressionTrackingUrl());
                    creatives.setBrandName(apiRequestCreatives.getBrandName());
                    creatives.setImageUpload(apiRequestCreatives.getImageUpload());
                    creatives.setDestinationUrl(apiRequestCreatives.getDestinationUrl());
                    creatives.setCreativeAttributes(apiRequestCreatives.getCreativeAttributes());
                    Creatives updatedCreatives =creativesRepository.save(creatives);
                    auditLogServiceImpl.auditlogsave("creative",creativesId, Long.valueOf(header.getHeader("userId")),"Creative Banner update",apiRequestCreatives);

                    return buildResponse(200,Collections.singletonList(mapToInfo(updatedCreatives))," creatives updated successfully");

                }
            }
        }

        auditLogServiceImpl.auditlogsave("creative",creativesId, Long.valueOf(header.getHeader("userId")),"creative update",Collections.emptyList());
        return buildResponse(200,Collections.emptyList()," creatives updated successfully");
    }

    @Override
    public ApiResponseCreatives getCreativesByBrandId(Long brandId) {

        List<InformationCreatives> informationCreatives=creativesRepository.findByBrands_BrandId(brandId)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationCreatives," creatives found successfully");
    }

    @Override
    public ApiResponseCreatives updateStatus(UpdateStatusRequest request) {
        if(roleHelper.isSuperAdmin()) {
            Creatives creatives=findByIdOrThrow(request.getAttributeId());

            if(creatives.getLinkToCampaign())
            {
                throw new RuntimeException("Please unlink the creative and update its status to **Rejected**.");
            }

            creatives.setStatus(request.getStatus());
            Creatives updatedStatus=creativesRepository.save(creatives);
            String type=creatives.getType();

            if(creatives.getLinkToCampaign())
            {
                switch (type)
                {
                    case "banner" ->
                    {
                        BannerImage bannerImage=bannerImageRepository.findByCreativesId(request.getAttributeId());
                        bannerImage.setStatus(request.getStatus());
                        bannerImageRepository.save(bannerImage);
                    }
                    case "audio" ->
                    {
                        BannerAudio bannerAudio=bannerAudioRepository.findByCreativesId(request.getAttributeId());
                        bannerAudio.setStatus(request.getStatus());
                        bannerAudioRepository.save(bannerAudio);
                    }

                    case "video" ->
                    {

                        BannerVideos bannerVideos=bannerVideosRepository.findByCreativesId(request.getAttributeId());
                        bannerVideos.setStatus(request.getStatus());
                        bannerVideosRepository.save(bannerVideos);
                    }

                    case "native" ->

                    {
                        BannerNative bannerNative=bannerNativeRepository.findByCreativesId(request.getAttributeId());
                        bannerNative.setStatus(request.getStatus());
                        bannerNativeRepository.save(bannerNative);
                    }
                }



            }
            auditLogServiceImpl.auditlogsave("creative",request.getAttributeId(),request.getUserId(),request.getStatus(),request);
            return buildResponse(200,Collections.singletonList(mapToInfo(updatedStatus))," creatives status  updated successfully");

        }
        else if(roleHelper.isAgency()){
            Creatives creatives=findByIdOrThrow(request.getAttributeId());

            if(creatives.getLinkToCampaign())
            {
                throw new RuntimeException("Please unlink the creative and update its status to **Rejected**.");
            }

            creatives.setStatus(request.getStatus());
            Creatives updatedStatus=creativesRepository.save(creatives);
            String type=creatives.getType();

            if(creatives.getLinkToCampaign())
            {
                switch (type)
                {
                    case "banner" ->
                    {
                        BannerImage bannerImage=bannerImageRepository.findByCreativesId(request.getAttributeId());
                        bannerImage.setStatus(request.getStatus());
                        bannerImageRepository.save(bannerImage);
                    }
                    case "audio" ->
                    {
                        BannerAudio bannerAudio=bannerAudioRepository.findByCreativesId(request.getAttributeId());
                        bannerAudio.setStatus(request.getStatus());
                        bannerAudioRepository.save(bannerAudio);
                    }

                    case "video" ->
                    {

                        BannerVideos bannerVideos=bannerVideosRepository.findByCreativesId(request.getAttributeId());
                        bannerVideos.setStatus(request.getStatus());
                        bannerVideosRepository.save(bannerVideos);
                    }

                    case "native" ->

                    {
                        BannerNative bannerNative=bannerNativeRepository.findByCreativesId(request.getAttributeId());
                        bannerNative.setStatus(request.getStatus());
                        bannerNativeRepository.save(bannerNative);
                    }
                }



            }
            auditLogServiceImpl.auditlogsave("Creative",request.getAttributeId(),request.getUserId(),request.getStatus(),request);
            return buildResponse(200,Collections.singletonList(mapToInfo(updatedStatus))," creatives status  updated successfully");

        }
        throw new AccessDeniedException("Access denied");

    }

    @Override
    public ApiResponseCreatives filterCreatives(String status, String type, LocalDateTime startDate, LocalDateTime endDate,Long brandId) {

        Specification<Creatives> spec = CreativesSpecification.filterCreatives(
                status, type, brandId, startDate, endDate
        );

        List<InformationCreatives> informationCreatives=creativesRepository.findAll(spec)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationCreatives," creatives found successfully");
    }

    @Override
    public ApiResponseLinkedCampaignDetails getLinkedCampaignDetails(Long creativesId) {

        Creatives creatives=findByIdOrThrow(creativesId);


        if(!creatives.getLinkToCampaign())
        {
            return new ApiResponseLinkedCampaignDetails(200,new LinkedCampaignDetailsData(Collections.emptyList()),"LinkedCampaignDetails are fetched success fully");
        }

        switch(creatives.getType())
        {
            case "audio" ->
            {
                List<LinkedCampaignDetails> list=new ArrayList<>();
                List<BannerAudio> bannerAudio=bannerAudioRepository.findAllByCreativesId(creativesId);

                for (BannerAudio audio : bannerAudio) {
                    Campaign campaign = campaignRepository.findById(audio.getCampaignId())
                            .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.CAMPAIGN, "campaign not found"));
                    LinkedCampaignDetails linkedCampaignDetails = new LinkedCampaignDetails(campaign.getId(), campaign.getName(), campaign.getActivateTime(), campaign.getExpireTime());
                    list.add(linkedCampaignDetails);
                }
                return new ApiResponseLinkedCampaignDetails(200,new LinkedCampaignDetailsData(list),"LinkedCampaignDetails are fetched success fully");
            }
            case "video"->
            {
                List<LinkedCampaignDetails> list=new ArrayList<>();
                List<BannerVideos> bannerVideos=bannerVideosRepository.findAllByCreativesId(creativesId);

                for (BannerVideos videos : bannerVideos) {
                    Campaign campaign = campaignRepository.findById(videos.getCampaignId())
                            .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.CAMPAIGN, "campaign not found"));
                    LinkedCampaignDetails linkedCampaignDetails = new LinkedCampaignDetails(campaign.getId(), campaign.getName(), campaign.getActivateTime(), campaign.getExpireTime());
                    list.add(linkedCampaignDetails);
                }
                return new ApiResponseLinkedCampaignDetails(200,new LinkedCampaignDetailsData(list),"LinkedCampaignDetails are fetched success fully");

            }
            case "native"->
            {

                List<LinkedCampaignDetails> list=new ArrayList<>();
                List<BannerNative> bannerNatives=bannerNativeRepository.findAllByCreativesId(creativesId);

                for (BannerNative bannerNative : bannerNatives) {
                    Campaign campaign = campaignRepository.findById(bannerNative.getCampaignId())
                            .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.CAMPAIGN, "campaign not found"));
                    LinkedCampaignDetails linkedCampaignDetails = new LinkedCampaignDetails(campaign.getId(), campaign.getName(),campaign.getActivateTime(), campaign.getExpireTime());
                    list.add(linkedCampaignDetails);
                }
                return new ApiResponseLinkedCampaignDetails(200,new LinkedCampaignDetailsData(list),"LinkedCampaignDetails are fetched success fully");

            }
            case "banner"->
            {
                List<LinkedCampaignDetails> list=new ArrayList<>();
                List<BannerImage> bannerImages=bannerImageRepository.findAllByCreativesId(creativesId);

                for (BannerImage image : bannerImages) {
                    Campaign campaign = campaignRepository.findById(image.getCampaignId())
                            .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.CAMPAIGN, "campaign not found"));
                    LinkedCampaignDetails linkedCampaignDetails = new LinkedCampaignDetails(campaign.getId(), campaign.getName(),  campaign.getActivateTime(), campaign.getExpireTime());
                    list.add(linkedCampaignDetails);
                }
                return new ApiResponseLinkedCampaignDetails(200,new LinkedCampaignDetailsData(list),"LinkedCampaignDetails are fetched success fully");

            }


        }

        return new ApiResponseLinkedCampaignDetails();
    }

    @Override
    public String unlinkToCampaign(Long creativesId, List<Long> campaignId,HttpServletRequest header) {

        Creatives creatives=findByIdOrThrow(creativesId);

        for (Long id : campaignId) {

            Campaign campaign = campaignRepository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.CAMPAIGN, "campaign not found"));
            if (campaign.getLinkedAds() != null) {
                campaign.getLinkedAds().remove(creativesId);
            }
        }

        switch (creatives.getType())
        {
            case "audio" ->
            {
                List<BannerAudio> bannerAudio=bannerAudioRepository.findAllByCreativesId(creativesId);

                List<BannerAudio> toRemove=bannerAudio.stream()
                        .filter(audio->campaignId.contains(audio.getCampaignId())).toList();
                bannerAudioRepository.deleteAll(toRemove);

                if(bannerAudio.size() -toRemove.size()==0)
                {
                    creatives.setLinkToCampaign(false);
                    creativesRepository.save(creatives);
                }

            }

            case "banner"->
            {
                List<BannerImage> bannerImages=bannerImageRepository.findAllByCreativesId(creativesId);

                List<BannerImage> toRemove=bannerImages.stream()
                        .filter(audio->campaignId.contains(audio.getCampaignId())).toList();
                bannerImageRepository.deleteAll(toRemove);

                if(bannerImages.size() -toRemove.size()==0)
                {
                    creatives.setLinkToCampaign(false);
                    creativesRepository.save(creatives);
                }

            }

            case "native" ->
            {

                List<BannerNative> bannerNatives=bannerNativeRepository.findAllByCreativesId(creativesId);

                List<BannerNative> toRemove=bannerNatives.stream()
                        .filter(audio->campaignId.contains(audio.getCampaignId())).toList();
                bannerNativeRepository.deleteAll(toRemove);

                if(bannerNatives.size() -toRemove.size()==0)
                {
                    creatives.setLinkToCampaign(false);
                    creativesRepository.save(creatives);
                }

            }

            case "video" ->
            {

                List<BannerVideos> bannerVideos=bannerVideosRepository.findAllByCreativesId(creativesId);

                List<BannerVideos> toRemove=bannerVideos.stream()
                        .filter(audio->campaignId.contains(audio.getCampaignId())).toList();
                bannerVideosRepository.deleteAll(toRemove);

                if(bannerVideos.size() -toRemove.size()==0)
                {
                    creatives.setLinkToCampaign(false);
                    creativesRepository.save(creatives);
                }

            }
        }
        auditLogServiceImpl.auditlogsave("Unlink To Campaign(creative)",creativesId, Long.valueOf(header.getHeader("userId")),"Unlink to campaign",campaignId);

        return "unlinked successfully";
    }

    private InformationCreatives mapToInfo(Creatives creatives)
    {

        if ("video".equalsIgnoreCase(creatives.getType())) {
            InformationCreatives info = mapper.map(creatives, InformationCreatives.class);


            CreativesEventTrackingUrl tracking =
                    creativesEventTrackingUrlRepository
                            .findByCreativesId(creatives.getCreativesId());

            if (tracking != null) {
                info.setEventTrackingUrl(tracking.getEventTrackingUrl());
            }

            CreativesCompanionAd companion =
                    creativesCompanionAdRepository
                            .findByCreativesId(creatives.getCreativesId());

            if (companion != null) {
                info.setCompanionImage(companion.getCompanionImage());
                info.setCompanionDestinationUrl(companion.getCompanionDestinationUrl());
                info.setCompanionImpressionTrackingURL(
                        companion.getCompanionImpressionTrackingURL());
            }
            return info;
        }

        return mapper.map(creatives, InformationCreatives.class);

    }

    private ApiResponseCreatives buildResponse(int status, List<InformationCreatives> data,String message)
    {
        return new ApiResponseCreatives(status,new CreativesData(data==null? Collections.emptyList():data),message);




    }

    private Creatives findByIdOrThrow(Long creativesId)
    {
        return creativesRepository.findById(creativesId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.CREATIVES,"Creative Not Found"));
    }
}


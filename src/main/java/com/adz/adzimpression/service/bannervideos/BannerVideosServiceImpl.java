package com.adz.adzimpression.service.bannervideos;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.BannerVideos;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.bannervideos.ApiRequestBannerVideos;
import com.adz.adzimpression.payload.bannervideos.ApiResponseBannerVideos;
import com.adz.adzimpression.payload.bannervideos.BannerVideosData;
import com.adz.adzimpression.payload.bannervideos.InformationBannerVideos;
import com.adz.adzimpression.repository.BannerVideosRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BannerVideosServiceImpl implements  BannerVideosService {


    private final BannerVideosRepository bannerVideosRepository;
    private final ModelMapper mapper;
    private final AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseBannerVideos getAllBannerVideos() {

        List<InformationBannerVideos> informationBannerVideos=bannerVideosRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return  buildResponse(200,informationBannerVideos,"Banner Videos fetched successfully");
    }

    @Override
    public ApiResponseBannerVideos updateBannerVideosById(Long id, ApiRequestBannerVideos apiRequestBannerVideos, HttpServletRequest header) {

        BannerVideos bannerVideos=findByIdOrThrow(id);
        bannerVideos.setCustomerId(apiRequestBannerVideos.getCustomerId());
        bannerVideos.setSubId(apiRequestBannerVideos.getSubId());
        bannerVideos.setType(apiRequestBannerVideos.getType());
        bannerVideos.setCampaignId(apiRequestBannerVideos.getCampaignId());
        bannerVideos.setInterstitial(apiRequestBannerVideos.getInterstitial());
        bannerVideos.setIntervalEnd(apiRequestBannerVideos.getIntervalEnd());
        bannerVideos.setTotalBudget(apiRequestBannerVideos.getTotalBudget());
        bannerVideos.setVastVideoWidth(apiRequestBannerVideos.getVastVideoWidth());
        bannerVideos.setVastVideoHeight(apiRequestBannerVideos.getVastVideoHeight());
        bannerVideos.setVastVideoLinearity(apiRequestBannerVideos.getVastVideoLinearity());
        bannerVideos.setBidEcpm(apiRequestBannerVideos.getBidEcpm());
        bannerVideos.setCur(apiRequestBannerVideos.getCur());
        bannerVideos.setVastVideoDuration(apiRequestBannerVideos.getVastVideoDuration());
        bannerVideos.setVastVideoType(apiRequestBannerVideos.getVastVideoType());
        bannerVideos.setVastVideoProtocol(apiRequestBannerVideos.getVastVideoProtocol());
        bannerVideos.setBids(apiRequestBannerVideos.getBids());
        bannerVideos.setClicks(apiRequestBannerVideos.getClicks());
        bannerVideos.setPixels(apiRequestBannerVideos.getPixels());
        bannerVideos.setWins(apiRequestBannerVideos.getWins());
        bannerVideos.setTotalCost(apiRequestBannerVideos.getTotalCost());
        bannerVideos.setDailyCost(apiRequestBannerVideos.getDailyCost());
        bannerVideos.setDailyBudget(apiRequestBannerVideos.getDailyBudget());
        bannerVideos.setIntervalStart(apiRequestBannerVideos.getIntervalStart());
        bannerVideos.setFrequencySpec(apiRequestBannerVideos.getFrequencySpec());
        bannerVideos.setFrequencyExpire(apiRequestBannerVideos.getFrequencyExpire());
        bannerVideos.setFrequencyCount(apiRequestBannerVideos.getFrequencyCount());
        bannerVideos.setCreatedAt(apiRequestBannerVideos.getCreatedAt());
        bannerVideos.setUpdatedAt(apiRequestBannerVideos.getUpdatedAt());
        bannerVideos.setHourlyBudget(apiRequestBannerVideos.getHourlyBudget());
        bannerVideos.setName(apiRequestBannerVideos.getName());
        bannerVideos.setTargetId(apiRequestBannerVideos.getTargetId());
        bannerVideos.setHourlyCost(apiRequestBannerVideos.getHourlyCost());
        bannerVideos.setVastVideoBitrate(apiRequestBannerVideos.getVastVideoBitrate());
        bannerVideos.setMimeType(apiRequestBannerVideos.getMimeType());
        bannerVideos.setDeals(apiRequestBannerVideos.getDeals());
        bannerVideos.setWidthRange(apiRequestBannerVideos.getWidthRange());
        bannerVideos.setHeightRange(apiRequestBannerVideos.getHeightRange());
        bannerVideos.setWidthHeightList(apiRequestBannerVideos.getWidthHeightList());
        bannerVideos.setRules(apiRequestBannerVideos.getRules());
        bannerVideos.setInterstitial(apiRequestBannerVideos.getInterstitial());
        bannerVideos.setExtSpec(apiRequestBannerVideos.getExtSpec());
        bannerVideos.setAttr(apiRequestBannerVideos.getAttr());
        bannerVideos.setVideo(apiRequestBannerVideos.getVideo());
        bannerVideos.setDestinationUrl(apiRequestBannerVideos.getDestinationUrl());
        bannerVideos.setImpressionTrackingUrl(apiRequestBannerVideos.getImpressionTrackingUrl());
        bannerVideos.setBrandName(apiRequestBannerVideos.getBrandName());
        bannerVideos.setVideoUrl(apiRequestBannerVideos.getVideoUrl());
        bannerVideos.setVideoUpload(apiRequestBannerVideos.getVideoUpload());
        bannerVideos.setContenttype(apiRequestBannerVideos.getContenttype());
        bannerVideos.setPosition(apiRequestBannerVideos.getPosition());
        bannerVideos.setVastXml(apiRequestBannerVideos.getVastXml());
        bannerVideos.setStatus(apiRequestBannerVideos.getStatus());

        BannerVideos updatedBannerVideos=bannerVideosRepository.save(bannerVideos);

        auditLogService.auditlogsave("BannerVideo",id, Long.valueOf(header.getHeader("userId")),"Updated",apiRequestBannerVideos);
        return buildResponse(200,Collections.singletonList(mapToInfo(updatedBannerVideos)),"banner videos updated successfully");

    }

    @Override
    public ApiResponseBannerVideos getBannerVideosById(Long id) {

        BannerVideos bannerVideos=findByIdOrThrow(id);
        return buildResponse(200,Collections.singletonList(mapToInfo(bannerVideos)),"banner videos fetched successfully");
    }

    private  ApiResponseBannerVideos buildResponse(int status, List<InformationBannerVideos> data,String message)
    {
        return new ApiResponseBannerVideos(status,new BannerVideosData(data==null? Collections.emptyList():data),message);
    }

    private BannerVideos findByIdOrThrow(Long id)
    {
        return bannerVideosRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.BANNERVIDEOS,"banner image not found"));
    }

    private InformationBannerVideos mapToInfo(BannerVideos bannerVideos)
    {
        return mapper.map(bannerVideos, InformationBannerVideos.class);
    }
}

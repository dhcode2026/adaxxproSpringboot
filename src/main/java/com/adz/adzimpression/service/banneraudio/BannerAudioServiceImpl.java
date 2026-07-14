package com.adz.adzimpression.service.banneraudio;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.BannerAudio;
import com.adz.adzimpression.model.Brand;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.banneraudio.ApiRequestBannerAudio;
import com.adz.adzimpression.payload.banneraudio.ApiResponseBannerAudio;
import com.adz.adzimpression.payload.banneraudio.BannerAudioData;
import com.adz.adzimpression.payload.banneraudio.InformationBannerAudio;
import com.adz.adzimpression.repository.BannerAudioRepository;
import com.adz.adzimpression.repository.BrandRepository;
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
public class BannerAudioServiceImpl implements BannerAudioService {

    private final BannerAudioRepository bannerAudioRepository;
    private final ModelMapper mapper;
    private final AuditLogServiceImpl auditLogService;

    @Override
//    @Cacheable(value = "bannerAudio", key = "'ALL'")
    public ApiResponseBannerAudio getAllBannerAudio() {

        List<InformationBannerAudio> informationBannerAudios=bannerAudioRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationBannerAudios,"All Banner Audio Retrieved Successfully");
    }

    @Override
//    @Caching(evict = {
//            @CacheEvict(value = "bannerAudio",allEntries = true),
//            @CacheEvict(value = "banners",allEntries = true)
//
//    })
    public ApiResponseBannerAudio updateBannerAudio(Long id, ApiRequestBannerAudio apiRequestBannerAudio, HttpServletRequest header) {

        BannerAudio bannerAudio=findByIdOrThrow(id);
        bannerAudio.setCustomerId(apiRequestBannerAudio.getCustomerId());
        bannerAudio.setSubId(apiRequestBannerAudio.getSubId());
        bannerAudio.setType(apiRequestBannerAudio.getType());
        bannerAudio.setCampaignId(apiRequestBannerAudio.getCampaignId());
        bannerAudio.setIntervalStart(apiRequestBannerAudio.getIntervalStart());
        bannerAudio.setIntervalEnd(apiRequestBannerAudio.getIntervalEnd());
        bannerAudio.setTotalBudget(apiRequestBannerAudio.getTotalBudget());
        bannerAudio.setBidEcpm(apiRequestBannerAudio.getBidEcpm());
        bannerAudio.setCur(apiRequestBannerAudio.getCur());
        bannerAudio.setTotalCost(apiRequestBannerAudio.getTotalCost());
        bannerAudio.setHtmltemplate(apiRequestBannerAudio.getHtmltemplate());
        bannerAudio.setBids(apiRequestBannerAudio.getBids());
        bannerAudio.setClicks(apiRequestBannerAudio.getClicks());
        bannerAudio.setPixels(apiRequestBannerAudio.getPixels());
        bannerAudio.setWins(apiRequestBannerAudio.getWins());
        bannerAudio.setDailyBudget(apiRequestBannerAudio.getDailyBudget());
        bannerAudio.setHourlyBudget(apiRequestBannerAudio.getHourlyBudget());
        bannerAudio.setDailyCost(apiRequestBannerAudio.getDailyCost());
        bannerAudio.setCreatedAt(apiRequestBannerAudio.getCreatedAt());
        bannerAudio.setUpdatedAt(apiRequestBannerAudio.getUpdatedAt());
        bannerAudio.setName(apiRequestBannerAudio.getName());
        bannerAudio.setHourlyCost(apiRequestBannerAudio.getHourlyCost());
        bannerAudio.setDeals(apiRequestBannerAudio.getDeals());
        bannerAudio.setAudioDuration(apiRequestBannerAudio.getAudioDuration());
        bannerAudio.setAudioBitrate(apiRequestBannerAudio.getAudioBitrate());
        bannerAudio.setAudioProtocol(apiRequestBannerAudio.getAudioProtocol());
        bannerAudio.setAudioApi(apiRequestBannerAudio.getAudioApi());
        bannerAudio.setRules(apiRequestBannerAudio.getRules());
        bannerAudio.setInterstitial(apiRequestBannerAudio.getInterstitial());
        bannerAudio.setWidthRange(apiRequestBannerAudio.getWidthRange());
        bannerAudio.setHeightRange(apiRequestBannerAudio.getHeightRange());
        bannerAudio.setWidthHeightList(apiRequestBannerAudio.getWidthHeightList());
        bannerAudio.setExtSpec(apiRequestBannerAudio.getExtSpec());
        bannerAudio.setAttr(apiRequestBannerAudio.getAttr());
        bannerAudio.setAudio(apiRequestBannerAudio.getAudio());
        bannerAudio.setAudioUrl(apiRequestBannerAudio.getAudioUrl());
        bannerAudio.setImpressionTrackingUrl(apiRequestBannerAudio.getImpressionTrackingUrl());
        bannerAudio.setBrandName(apiRequestBannerAudio.getBrandName());
        bannerAudio.setDestinationUrl(apiRequestBannerAudio.getDestinationUrl());
        bannerAudio.setContenttype(apiRequestBannerAudio.getContenttype());
        bannerAudio.setAudioUrl(apiRequestBannerAudio.getAudioUrl());
        bannerAudio.setPosition(apiRequestBannerAudio.getPosition());
        bannerAudio.setStatus(apiRequestBannerAudio.getStatus());

        BannerAudio updateBannerAudio=bannerAudioRepository.save(bannerAudio);

        auditLogService.auditlogsave("Banner",id, Long.valueOf(header.getHeader("userId")),"Updated",apiRequestBannerAudio);
        return buildResponse(200,Collections.singletonList(mapToInfo(updateBannerAudio)),"banner audio updated successfully");
    }

    @Override
//    @Cacheable(value = "bannerAudio",key = "#id")
    public ApiResponseBannerAudio getBannerAudioById(Long id) {

        BannerAudio bannerAudio=findByIdOrThrow(id);
        return buildResponse(200,Collections.singletonList(mapToInfo(bannerAudio)),"Banner Audio fetched successfully");
    }


    private InformationBannerAudio mapToInfo(BannerAudio bannerAudio)
    {
        return mapper.map(bannerAudio,InformationBannerAudio.class);
    }

    private BannerAudio findByIdOrThrow(Long id)
    {
        return bannerAudioRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException(404,ResourceType.BANNERAUDIO,"banner audio not found"));
    }

    private ApiResponseBannerAudio buildResponse(int status, List<InformationBannerAudio> data,String message)
    {
        return new ApiResponseBannerAudio(status,new BannerAudioData(data==null?Collections.emptyList():data),message);
    }
}

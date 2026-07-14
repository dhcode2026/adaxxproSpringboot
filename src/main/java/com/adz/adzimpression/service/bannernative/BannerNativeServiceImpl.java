package com.adz.adzimpression.service.bannernative;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.BannerNative;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.bannernative.ApiRequestBannerNative;
import com.adz.adzimpression.payload.bannernative.ApiResponseBannerNative;
import com.adz.adzimpression.payload.bannernative.BannerNativeData;
import com.adz.adzimpression.payload.bannernative.InformationBannerNative;
import com.adz.adzimpression.repository.BannerNativeRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.boot.Banner;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BannerNativeServiceImpl implements BannerNativeService {

    private final BannerNativeRepository bannerNativeRepository;
    private final ModelMapper mapper;
    private final AuditLogServiceImpl auditLogService;

    @Override
//    @Cacheable(value = "bannerNative", key = "'ALL'")
    public ApiResponseBannerNative getAllBannerNative() {

        List<InformationBannerNative> informationBannerNatives=bannerNativeRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationBannerNatives,"bannerNative data fetched successfully");

    }

    @Override
//    @Caching(evict = {
//            @CacheEvict(value = "bannerNative",allEntries = true),
//            @CacheEvict(value = "banners",allEntries = true)
//
//    })
    public ApiResponseBannerNative updateBannerNative(Long id, ApiRequestBannerNative apiRequestBannerNative, HttpServletRequest header) {

        BannerNative bannerNative=findByIdOrThrow(id);
        bannerNative.setCustomerId(apiRequestBannerNative.getCustomerId());
        bannerNative.setSubId(apiRequestBannerNative.getSubId());
        bannerNative.setType(apiRequestBannerNative.getType());
        bannerNative.setCampaignId(apiRequestBannerNative.getCampaignId());
        bannerNative.setInterstitial(apiRequestBannerNative.getInterstitial());
        bannerNative.setIntervalEnd(apiRequestBannerNative.getIntervalEnd());
        bannerNative.setTotalBudget(apiRequestBannerNative.getTotalBudget());
        bannerNative.setBids(apiRequestBannerNative.getBids());
        bannerNative.setCur(apiRequestBannerNative.getCur());
        bannerNative.setTotalCost(apiRequestBannerNative.getTotalCost());
        bannerNative.setHtmltemplate(apiRequestBannerNative.getHtmltemplate());
        bannerNative.setBids(apiRequestBannerNative.getBids());
        bannerNative.setClicks(apiRequestBannerNative.getClicks());
        bannerNative.setPixels(apiRequestBannerNative.getPixels());
        bannerNative.setWins(apiRequestBannerNative.getWins());
        bannerNative.setDailyBudget(apiRequestBannerNative.getDailyBudget());
        bannerNative.setHourlyBudget(apiRequestBannerNative.getHourlyBudget());
        bannerNative.setDailyCost(apiRequestBannerNative.getDailyCost());
        bannerNative.setCreatedAt(apiRequestBannerNative.getCreatedAt());
        bannerNative.setUpdatedAt(apiRequestBannerNative.getUpdatedAt());
        bannerNative.setName(apiRequestBannerNative.getName());
        bannerNative.setHourlyCost(apiRequestBannerNative.getHourlyCost());
        bannerNative.setDeals(apiRequestBannerNative.getDeals());
        bannerNative.setRules(apiRequestBannerNative.getRules());
        bannerNative.setInterstitial(apiRequestBannerNative.getInterstitial());
        bannerNative.setWidthRange(apiRequestBannerNative.getWidthRange());
        bannerNative.setHeightRange(apiRequestBannerNative.getHeightRange());
        bannerNative.setWidthHeightList(apiRequestBannerNative.getWidthHeightList());
        bannerNative.setNativeAssets(apiRequestBannerNative.getNativeAssets());
        bannerNative.setNativeLink(apiRequestBannerNative.getNativeLink());
        bannerNative.setNativeTrkUrls(apiRequestBannerNative.getNativeTrkUrls());
        bannerNative.setNativeJsTracker(apiRequestBannerNative.getNativeJsTracker());
        bannerNative.setNativeContext(apiRequestBannerNative.getNativeContext());
        bannerNative.setNativeContextsubtyp(apiRequestBannerNative.getNativeContextsubtyp());
        bannerNative.setNativePlcmtct(apiRequestBannerNative.getNativePlcmtct());
        bannerNative.setExtSpec(apiRequestBannerNative.getExtSpec());
        bannerNative.setAttr(apiRequestBannerNative.getAttr());
        bannerNative.setImage(apiRequestBannerNative.getImage());
        bannerNative.setImageUrl(apiRequestBannerNative.getImageUrl());
        bannerNative.setDestinationUrl(apiRequestBannerNative.getDestinationUrl());
        bannerNative.setImpressionTrackingUrl(apiRequestBannerNative.getImpressionTrackingUrl());
        bannerNative.setBrandDomain(apiRequestBannerNative.getBrandDomain());
        bannerNative.setBody(apiRequestBannerNative.getBody());
        bannerNative.setHeadLine(apiRequestBannerNative.getHeadLine());
        bannerNative.setBrand(apiRequestBannerNative.getBrand());
        bannerNative.setCtaText(apiRequestBannerNative.getCtaText());
        bannerNative.setSponsoredLabel(apiRequestBannerNative.getSponsoredLabel());
        bannerNative.setMediaType(apiRequestBannerNative.getMediaType());
        bannerNative.setVideo(apiRequestBannerNative.getVideo());
        bannerNative.setIconLogo(apiRequestBannerNative.getIconLogo());
        bannerNative.setContenttype(apiRequestBannerNative.getContenttype());
        bannerNative.setIconType(apiRequestBannerNative.getIconType());
        bannerNative.setPosition(apiRequestBannerNative.getPosition());
        bannerNative.setLink(apiRequestBannerNative.getLink());

        BannerNative updatedBannerNative=bannerNativeRepository.save(bannerNative);
        auditLogService.auditlogsave("Banner Native",id, Long.valueOf(header.getHeader("userId")),"Updated",apiRequestBannerNative);
        return buildResponse(200,Collections.singletonList(mapToInfo(updatedBannerNative)),"banner native fetched successfully");
    }

    @Override
//    @Cacheable(value = "bannerNative",key = "#id")
    public ApiResponseBannerNative getBannerNativeById(Long id) {

        BannerNative bannerNative=findByIdOrThrow(id);
        return buildResponse(200,Collections.singletonList(mapToInfo(bannerNative)),"banner native fetched successfully");
    }

    private ApiResponseBannerNative buildResponse(int status, List<InformationBannerNative> data,String message)
    {
        return new ApiResponseBannerNative(status,new BannerNativeData(data==null? Collections.emptyList():data),message);
    }

    private BannerNative findByIdOrThrow(Long id)
    {
        return bannerNativeRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.BANNERNATIVE,"banner native not found"));
    }

    private InformationBannerNative mapToInfo(BannerNative bannerNative)
    {
        return mapper.map(bannerNative, InformationBannerNative.class);
    }
}

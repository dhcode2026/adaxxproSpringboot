package com.adz.adzimpression.service.bannerimage;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.*;
import com.adz.adzimpression.payload.bannerimage.ApiRequestBannerImage;
import com.adz.adzimpression.payload.bannerimage.ApiResponseBannerImage;
import com.adz.adzimpression.payload.bannerimage.BannerImageData;
import com.adz.adzimpression.payload.bannerimage.InformationBannerImage;
import com.adz.adzimpression.payload.banners.ApiResponseBanners;
import com.adz.adzimpression.payload.banners.BannersData;
import com.adz.adzimpression.payload.banners.InformationBanners;
import com.adz.adzimpression.repository.BannerAudioRepository;
import com.adz.adzimpression.repository.BannerImageRepository;
import com.adz.adzimpression.repository.BannerNativeRepository;
import com.adz.adzimpression.repository.BannerVideosRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BannerImageServiceImpl implements BannerImageService {

    private final BannerImageRepository bannerImageRepository;
    private final BannerVideosRepository bannerVideosRepository;
    private final BannerAudioRepository bannerAudioRepository;
    private final BannerNativeRepository bannerNativeRepository;
    private final ModelMapper mapper;
    private final AuditLogServiceImpl auditLogService;


    @Override
//    @Cacheable(value = "bannerImage", key = "'ALL'")
    public ApiResponseBannerImage getAllBannerImage() {

        List<InformationBannerImage> informationBannerImages=bannerImageRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationBannerImages,"bannerImage fetched successfully");
    }

    @Override
//    @Cacheable(value = "banners", key = "#brandId")
    public ApiResponseBanners getAllBanners(Long brandId) {

        List<BannerImage> bannerImage=bannerImageRepository.findByBrand_BrandId(brandId);
        List<BannerAudio> bannerAudio=bannerAudioRepository.findByBrand_BrandId(brandId);
        List<BannerNative> bannerNative=bannerNativeRepository.findAllByBrandIdNative(brandId);
        List<BannerVideos> bannerVideos=bannerVideosRepository.findByBrand_BrandId(brandId);

         InformationBanners  informationBanner=new InformationBanners(bannerImage,bannerNative,bannerAudio,bannerVideos);
        return new ApiResponseBanners(200,new BannersData(Collections.singletonList(informationBanner)),"banners fetched successfully");
    }

    @Override
//    @Caching(evict = {
//            @CacheEvict(value = "bannerImage",allEntries = true),
//            @CacheEvict(value = "banners",allEntries = true)
//
//    })
    public ApiResponseBannerImage updateBannerImage(Long id, ApiRequestBannerImage apiRequestBannerImage, HttpServletRequest header) {

        BannerImage bannerImage=findByIdOrThrow(id);
        bannerImage.setCustomerId(apiRequestBannerImage.getCustomerId());
        bannerImage.setCampaignId(apiRequestBannerImage.getCampaignId());
        bannerImage.setSubId(apiRequestBannerImage.getSubId());
        bannerImage.setType(apiRequestBannerImage.getType());
        bannerImage.setInterstitial(apiRequestBannerImage.getInterstitial());
        bannerImage.setIntervalEnd(apiRequestBannerImage.getIntervalEnd());
        bannerImage.setIntervalStart(apiRequestBannerImage.getIntervalStart());
        bannerImage.setTotalBudget(apiRequestBannerImage.getTotalBudget());
        bannerImage.setWidth(apiRequestBannerImage.getWidth());
        bannerImage.setHeight(apiRequestBannerImage.getHeight());
        bannerImage.setBids(apiRequestBannerImage.getBids());
        bannerImage.setCur(apiRequestBannerImage.getCur());
        bannerImage.setTotalCost(apiRequestBannerImage.getTotalCost());
        bannerImage.setContenttype(apiRequestBannerImage.getContenttype());
        bannerImage.setImageUrl(apiRequestBannerImage.getImageUrl());
        bannerImage.setHtmltemplate(apiRequestBannerImage.getHtmltemplate());
        bannerImage.setBids(apiRequestBannerImage.getBids());
        bannerImage.setClicks(apiRequestBannerImage.getClicks());
        bannerImage.setPixels(apiRequestBannerImage.getPixels());
        bannerImage.setWins(apiRequestBannerImage.getWins());
        bannerImage.setDailyBudget(apiRequestBannerImage.getDailyBudget());
        bannerImage.setHourlyBudget(apiRequestBannerImage.getHourlyBudget());
        bannerImage.setDailyCost(apiRequestBannerImage.getDailyCost());
        bannerImage.setTargetId(apiRequestBannerImage.getTargetId());
        bannerImage.setCreatedAt(apiRequestBannerImage.getCreatedAt());
        bannerImage.setUpdatedAt(apiRequestBannerImage.getUpdatedAt());
        bannerImage.setName(apiRequestBannerImage.getName());
        bannerImage.setFrequencyCount(apiRequestBannerImage.getFrequencyCount());
        bannerImage.setFrequencySpec(apiRequestBannerImage.getFrequencySpec());
        bannerImage.setFrequencyExpire(apiRequestBannerImage.getFrequencyExpire());
        bannerImage.setHourlyCost(apiRequestBannerImage.getHourlyCost());
        bannerImage.setDeals(apiRequestBannerImage.getDeals());
        bannerImage.setWidthRange(apiRequestBannerImage.getWidthRange());
        bannerImage.setHeightRange(apiRequestBannerImage.getHeightRange());
        bannerImage.setWidthHeightList(apiRequestBannerImage.getWidthHeightList());
        bannerImage.setRules(apiRequestBannerImage.getRules());
        bannerImage.setPosition(apiRequestBannerImage.getPosition());
        bannerImage.setInterstitial(apiRequestBannerImage.getInterstitial());
        bannerImage.setExtSpec(apiRequestBannerImage.getExtSpec());
        bannerImage.setAttr(apiRequestBannerImage.getAttr());
        bannerImage.setImage(apiRequestBannerImage.getImage());
        bannerImage.setBannerSize(apiRequestBannerImage.getBannerSize());
        bannerImage.setImpressionTrackingUrl(apiRequestBannerImage.getImpressionTrackingUrl());
        bannerImage.setBrandName(apiRequestBannerImage.getBrandName());
        bannerImage.setImageUpload(apiRequestBannerImage.getImageUpload());
        bannerImage.setDestinationUrl(apiRequestBannerImage.getDestinationUrl());
        bannerImage.setStatus(apiRequestBannerImage.getStatus());

        BannerImage updateBannerImage=bannerImageRepository.save(bannerImage);

        auditLogService.auditlogsave("BannerImage",updateBannerImage.getId(), Long.valueOf(header.getHeader("userId")),"updated",apiRequestBannerImage);
        return buildResponse(200,Collections.singletonList(mapToInfo(updateBannerImage)),"banner image updated successfully");

    }

    @Override
//    @Cacheable(value = "bannerImage",key = "#id")
    public ApiResponseBannerImage getBannerImageById(Long id) {

        BannerImage bannerImage=findByIdOrThrow(id);
        return buildResponse(200,Collections.singletonList(mapToInfo(bannerImage)),"banner image fetched successfully");
    }

    @Override
    public ApiResponseBanners getFilter(String status, String type, LocalDate minCreatedDate, LocalDate maxCreatedDate) {

        List<BannerAudio> bannerAudios=bannerAudioRepository.findByStatusAndTypeAndCreatedAtBetween(status,type,minCreatedDate,maxCreatedDate);
        List<BannerVideos> bannerVideos=bannerVideosRepository.findByStatusAndTypeAndCreatedAtBetween(status,type,minCreatedDate,maxCreatedDate);
        List<BannerNative> bannerNatives=bannerNativeRepository.findByStatusAndTypeAndCreatedAtBetween(status,type,minCreatedDate,maxCreatedDate);
        List<BannerImage> bannerImages=bannerImageRepository.findByStatusAndTypeAndCreatedAtBetween(status,type,minCreatedDate,maxCreatedDate);
        InformationBanners informationBanners=new InformationBanners(bannerImages,bannerNatives,bannerAudios,bannerVideos);
        return new ApiResponseBanners(200,new BannersData(Collections.singletonList(informationBanners)),"banners fetched successfully");

    }

    private ApiResponseBannerImage buildResponse(int status, List<InformationBannerImage> data,String message)
    {
        return new ApiResponseBannerImage(status,new BannerImageData(data==null? Collections.emptyList():data),message);
    }

    private InformationBannerImage mapToInfo(BannerImage bannerImage)
    {
        return mapper.map(bannerImage,InformationBannerImage.class);
    }

    private BannerImage findByIdOrThrow(Long id)
    {
        return bannerImageRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.BANNERIMAGE,"banner image not found"));
    }
}

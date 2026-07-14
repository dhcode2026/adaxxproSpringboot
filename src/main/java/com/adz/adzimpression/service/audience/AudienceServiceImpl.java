package com.adz.adzimpression.service.audience;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Audience;
import com.adz.adzimpression.model.Brand;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.audience.ApiRequestAudience;
import com.adz.adzimpression.payload.audience.ApiResponseAudience;
import com.adz.adzimpression.payload.audience.AudienceData;
import com.adz.adzimpression.payload.audience.InformationAudience;
import com.adz.adzimpression.repository.AudienceRepository;
import com.adz.adzimpression.repository.BrandRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.*;

@Service
@AllArgsConstructor
public class AudienceServiceImpl implements AudienceService {

    private  ModelMapper mapper;
    private  AudienceRepository audienceRepository;
    private  BrandRepository brandRepository;
    private  AuditLogServiceImpl auditLogService;

    @Override
    @Cacheable(value = "audience",key = "'ALL'")
    public ApiResponseAudience getAllAudience() {

        List<Audience> audienceList = audienceRepository.findAll();
        List<InformationAudience> informationAudienceList=audienceList
                .stream().map(audience -> mapper.map(audience, InformationAudience.class)).toList();
        return new ApiResponseAudience(200,new AudienceData(informationAudienceList),"Audience list retrieved successfully.");
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "audience",allEntries = true),
            @CacheEvict(value = "brand",allEntries = true)

    })
    @Transactional
    public ApiResponseAudience createAudience(Long brandId, ApiRequestAudience apiRequestAudience, HttpServletRequest header) {

        Brand brand=brandRepository.findById(brandId)
                .orElseThrow(()->new ResourceNotFoundException(404,ResourceType.BRAND,"Brand Not Found"));
        Audience audience=mapper.map(apiRequestAudience, Audience.class);
        audience.setBrand(brand);
        Audience savedAudience=audienceRepository.save(audience);
        Map<String, Object> auditData = new HashMap<>();
        auditData.put("brandId", brandId);
        auditData.put("audienceData", apiRequestAudience);

        auditLogService.auditlogsave("Audience",savedAudience.getAudienceId(), Long.valueOf(header.getHeader("userId")),"Created",auditData);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedAudience)),"Audience created successfully.");
    }

    @Override
    @Cacheable(value = "audience",key = "#audienceId")
    public ApiResponseAudience getAudienceById(Long audienceId) {

        Audience audience=findByIdOrThrow(audienceId);

//        if (!brandAccess.check(audience.getBrand().getBrandId())) {
//            throw new AccessDeniedException("No access to this brand");
//        }

        return buildResponse(200,Collections.singletonList(mapToInfo(audience)),"Audience retrieved successfully.");
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "audience",allEntries = true),
            @CacheEvict(value = "brand",allEntries = true)
    })
    @Transactional
    public ApiResponseAudience updateAudienceById(Long audienceId, ApiRequestAudience apiRequestAudience,HttpServletRequest header) {

        Audience audience=findByIdOrThrow(audienceId);

//        if (!brandAccess.check(audience.getBrand().getBrandId())) {
//            throw new AccessDeniedException("No access to this brand");
//        }

        audience.setName(apiRequestAudience.getName());
        audience.setNotes(apiRequestAudience.getNotes());
        Audience updatedAudience=audienceRepository.save(audience);


        auditLogService.auditlogsave("Audience",audienceId, Long.valueOf(header.getHeader("userId")),"Updated",apiRequestAudience);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedAudience)),"Audience updated successfully.");
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "audience",allEntries = true),
            @CacheEvict(value = "brand",allEntries = true)
    })
    @Transactional
    public ApiResponseAudience deleteAudienceById(Long audienceId,HttpServletRequest header) {

        Audience audience=findByIdOrThrow(audienceId);
        audienceRepository.delete(audience);
        auditLogService.auditlogsave("Audience",audienceId, Long.valueOf(header.getHeader("userId")),"Deleted",audienceId);

        return buildResponse(200,Collections.singletonList(mapToInfo(audience)),"Audience deleted successfully.");
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "audience",allEntries = true),
            @CacheEvict(value = "brand",allEntries = true)
    })
    @Transactional
    public ApiResponseAudience updateStatus(Long audienceId,Integer status,HttpServletRequest header) {

        Audience audience=findByIdOrThrow(audienceId);

//        if (!brandAccess.check(audience.getBrand().getBrandId())) {
//            throw new AccessDeniedException("No access to this brand");
//        }

        audience.setStatus(status);
        Audience updatedStatus=audienceRepository.save(audience);

        auditLogService.auditlogsave("Audience",audienceId, Long.valueOf(header.getHeader("userId")),"Status Updated",status);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedStatus)),"Audience status updated successfully.");
    }

    @Override
    @Cacheable(
            value = "audience",
            key = "'STATUS::' + #status"
    )
    public ApiResponseAudience getStatus(Integer status) {

        List<InformationAudience> informationAudiences=audienceRepository.findByStatus(status)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationAudiences,"Audience retrieved successfully.");
    }

    @Override
    @Cacheable(
            value = "audience",
            key = "T(java.util.Objects).toString(#brandId, '') + '::' +" +
                    "T(java.util.Objects).toString(#range, '') + '::' +" +
                    "T(java.util.Objects).toString(#startDate, '') + '::' +" +
                    "T(java.util.Objects).toString(#endDate, '')"
    )
    public ApiResponseAudience getBYDateRange(Long brandId,String range, Date startDate, Date endDate) {

        Date fromDate;
        Date toDate;

        ZoneId zoneId = ZoneId.systemDefault();

        if (range != null && !range.isEmpty()) {

            LocalDate today = LocalDate.now();

            switch (range.toUpperCase()) {

                case "TODAY":
                    fromDate = Date.from(
                            today.atStartOfDay(zoneId).toInstant()
                    );
                    toDate = Date.from(
                            today.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
                    );
                    break;

                case "YESTERDAY":
                    LocalDate yesterday = today.minusDays(1);
                    fromDate = Date.from(
                            yesterday.atStartOfDay(zoneId).toInstant()
                    );
                    toDate = Date.from(
                            yesterday.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
                    );
                    break;

                case "LAST_2_DAYS":
                    fromDate = Date.from(
                            today.minusDays(2).atStartOfDay(zoneId).toInstant()
                    );
                    toDate = Date.from(
                            today.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
                    );
                    break;

                case "LAST_7_DAYS":
                    fromDate = Date.from(
                            today.minusDays(7).atStartOfDay(zoneId).toInstant()
                    );
                    toDate = Date.from(
                            today.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
                    );
                    break;

                case "LAST_30_DAYS":
                    fromDate = Date.from(
                            today.minusDays(30).atStartOfDay(zoneId).toInstant()
                    );
                    toDate = Date.from(
                            today.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
                    );
                    break;

                default:
                    throw new RuntimeException("Invalid range value");
            }

        }

        else {

            if (startDate == null || endDate == null) {
                throw new RuntimeException("startDate and endDate are required");
            }

            LocalDate startLocalDate = startDate.toInstant()
                    .atZone(zoneId)
                    .toLocalDate();

            LocalDate endLocalDate = endDate.toInstant()
                    .atZone(zoneId)
                    .toLocalDate()
                    .minusDays(1);

            fromDate = Date.from(
                    startLocalDate.atStartOfDay(zoneId).toInstant()
            );

            toDate = Date.from(
                    endLocalDate.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
            );
        }

        List<InformationAudience> informationAudiences =
                audienceRepository.findByBrand_BrandIdAndCreatedAtBetween(brandId,fromDate, toDate)
                        .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationAudiences,"Data fetched successfully");

    }

    @Override
    @Cacheable(
            value = "audience",
            key = "'SEARCH::' + #name.toLowerCase()"
    )
    public ApiResponseAudience searchAudience(String name) {

        List<InformationAudience> informationAudiences=audienceRepository.findByNameContainingIgnoreCase(name)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationAudiences,"Data fetched successfully");
    }

    @Override
    @Cacheable(
            value = "audience",
            key = "'BRAND::' + #brandId"
    )
    public ApiResponseAudience getAudienceByBrandId(Long brandId) {

        Brand brand=brandRepository.findById(brandId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.BRAND,"Brand Not Found"));

        List<InformationAudience> informationAudiences = audienceRepository.findByBrandIdExcludeStatus3(brandId)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200, informationAudiences, "Data fetched successfully");
    }

    @Override
    @Cacheable(
            value = "audience",
            key = "'STATUS_NOT_ACHIEVED'"
    )
    public ApiResponseAudience getStatusNotAchieved() {

        List<InformationAudience> informationAudiences=audienceRepository.findByStatusNotAchieved()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationAudiences,"Data fetched successfully");

    }

    private InformationAudience mapToInfo(Audience audience)
    {
        return mapper.map(audience, InformationAudience.class);
    }

    private Audience findByIdOrThrow(Long audienceId)
    {
        return audienceRepository.findById(audienceId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.AUDIENCE,"audience not found"));
    }

    private ApiResponseAudience buildResponse(int statusCode, List<InformationAudience> data, String message)
    {
        return new ApiResponseAudience(statusCode,new AudienceData(data==null?Collections.emptyList():data),message);
    }

}

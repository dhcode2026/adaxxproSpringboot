package com.adz.adzimpression.service.universalpixels;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.*;
import com.adz.adzimpression.payload.addrule.ApiRequestAddRule;
import com.adz.adzimpression.payload.newruleset.ApiRequestNewRuleSet;
import com.adz.adzimpression.payload.universalpixels.ApiRequestUniversalPixels;
import com.adz.adzimpression.payload.universalpixels.ApiResponseUniversalPixels;
import com.adz.adzimpression.payload.universalpixels.InformationUniversalPixels;
import com.adz.adzimpression.payload.universalpixels.UniversalPixelsData;
import com.adz.adzimpression.repository.BrandRepository;
import com.adz.adzimpression.repository.UniversalPixelsRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UniversalPixelsServiceImpl implements UniversalPixelsService {


    private final UniversalPixelsRepository universalPixelsRepository;
    private final BrandRepository brandRepository;
    private final ModelMapper mapper;
    private  final AuditLogServiceImpl auditLogService;

    @Override
    @Cacheable(value = "UniversalPixels",key = "'ALL'")
    public ApiResponseUniversalPixels getAllUniversalPixels() {

        List<InformationUniversalPixels> universalPixels = universalPixelsRepository.findAllWithNewRuleSetAndAddRule()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200, universalPixels, "All UniversalPixels fetched successfully");
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "UniversalPixels",allEntries = true),
            @CacheEvict(value = "brand",allEntries = true)
    })
    @Transactional
    public ApiResponseUniversalPixels createUniversalPixels(Long brandId,ApiRequestUniversalPixels apiRequestUniversalPixels, HttpServletRequest header) {

        Brand brand=brandRepository.findById(brandId)
                .orElseThrow(()->new ResourceNotFoundException(404,ResourceType.BRAND,"Brand Not Found"));

        UniversalPixels universalPixels = new UniversalPixels();
        universalPixels.setBrand(brand);
        universalPixels.setName(apiRequestUniversalPixels.getName());

        Set<ApiRequestNewRuleSet> requestRuleSets = apiRequestUniversalPixels.getNewRuleSet();

        if (requestRuleSets != null && !requestRuleSets.isEmpty()) {
            Set<NewRuleSet> ruleSetEntities = requestRuleSets.stream()
                    .map(req -> {
                        NewRuleSet rs = mapToNewRuleSetEntity(req);

                        rs.setUniversalPixels(universalPixels);

                        if(rs.getAddRules() != null && !rs.getAddRules().isEmpty())
                        {
                            rs.getAddRules().forEach(addRule -> {
                                addRule.setNewRuleSet(rs);
                            });
                        }

                        return rs;
                    })
                    .collect(Collectors.toSet());

            universalPixels.setNewRuleSets(ruleSetEntities);
        }
        UniversalPixels saveUniversalPixels=universalPixelsRepository.save(universalPixels);
        auditLogService.auditlogsave("Universalpixel",saveUniversalPixels.getUniversalPixelsId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestUniversalPixels);
        return buildResponse(201,Collections.singletonList(mapToInfo(saveUniversalPixels)),"UniversalPixels created successfully");
    }

    @Override
    @Cacheable(value = "UniversalPixels",key = "#universalPixelsId")
    public ApiResponseUniversalPixels getUniversalPixelsById(Long universalPixelsId) {

        UniversalPixels universalPixels=universalPixelsRepository.findByWithNewRuleSetAndAddRuleWhereUid(universalPixelsId)
                .orElseThrow(()->new ResourceNotFoundException(404,ResourceType.UNIVERSALPIXELS,"UniversalPixels not found"));

//        if (!brandAccess.check(universalPixels.getBrand().getBrandId())) {
//            throw new AccessDeniedException("No access to this brand");
//        }
        return buildResponse(200,Collections.singletonList(mapToInfo(universalPixels)),"UniversalPixels fetched successfully");
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "UniversalPixels",allEntries = true),
            @CacheEvict(value = "brand",allEntries = true)
    })
    @Transactional
    public ApiResponseUniversalPixels updateUniversalPixelsById(Long universalPixelsId, ApiRequestUniversalPixels apiRequestUniversalPixels,HttpServletRequest header) {

        UniversalPixels universalPixels=findByIdOrThrow(universalPixelsId);

//        if (!brandAccess.check(universalPixels.getBrand().getBrandId())) {
//            throw new AccessDeniedException("No access to this brand");
//        }
        universalPixels.setName(apiRequestUniversalPixels.getName());
        UniversalPixels updatedUniversalPixels=universalPixelsRepository.save(universalPixels);
        auditLogService.auditlogsave("Universalpixel",universalPixelsId, Long.valueOf(header.getHeader("userId")),"Updated",apiRequestUniversalPixels);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedUniversalPixels)),"UniversalPixels updated successfully");
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "UniversalPixels",allEntries = true),
            @CacheEvict(value = "brand",allEntries = true)
    })
    @Transactional
    public ApiResponseUniversalPixels deleteUniversalPixelsById(Long universalPixelsId,HttpServletRequest header) {

        UniversalPixels universalPixels=findByIdOrThrow(universalPixelsId);
        universalPixelsRepository.delete(universalPixels);
        auditLogService.auditlogsave("Universalpixel",universalPixelsId, Long.valueOf(header.getHeader("userId")),"Deleted",universalPixelsId);

        return buildResponse(200,Collections.singletonList(mapToInfo(universalPixels)),"UniversalPixels deleted successfully");
    }

    @Override
    @Cacheable(
            value = "UniversalPixels",
            key = "'STATUS::' + #status"
    )
    public ApiResponseUniversalPixels getStatus(Long status) {

        List<InformationUniversalPixels> informationUniversalPixels=universalPixelsRepository
                .findByStatus(status).stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationUniversalPixels,"UniversalPixels fetched successfully");
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "UniversalPixels",allEntries = true),
            @CacheEvict(value = "brand",allEntries = true)
    })
    @Transactional
    public ApiResponseUniversalPixels updateStatus(Long universalPixelsId, Integer status,HttpServletRequest header) {

        UniversalPixels universalPixels=findByIdOrThrow(universalPixelsId);

//        if (!brandAccess.check(universalPixels.getBrand().getBrandId())) {
//            throw new AccessDeniedException("No access to this brand");
//        }

        universalPixels.setStatus(status);
        UniversalPixels updatedStatus=universalPixelsRepository.save(universalPixels);
        auditLogService.auditlogsave("Universalpixel",universalPixelsId, Long.valueOf(header.getHeader("userId")),"UpdatedStatus",universalPixelsId);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedStatus)),"UniversalPixels status updated successfully");
    }

    @Override
    @Cacheable(
            value = "UniversalPixels",
            key = "T(java.util.Objects).toString(#brandId, '') + '::' +" +
                    "T(java.util.Objects).toString(#range, '') + '::' +" +
                    "T(java.util.Objects).toString(#startDate, '') + '::' +" +
                    "T(java.util.Objects).toString(#endDate, '')"
    )
    public ApiResponseUniversalPixels getBYDateRange(Long brandId,String range, Date startDate, Date endDate) {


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

        List<InformationUniversalPixels> informationUniversalPixels =
               universalPixelsRepository.findByBrand_BrandIdAndCreatedAtBetween(brandId,fromDate, toDate)
                        .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationUniversalPixels,"Data fetched successfully");
    }

    @Override
    @Cacheable(
            value = "UniversalPixels",
            key = "'BRAND::' + #brandId"
    )
    public ApiResponseUniversalPixels getUniversalPixelsByBrandId(Long brandId) {

        Brand brand=brandRepository.findById(brandId)
                .orElseThrow(()->new ResourceNotFoundException(404,ResourceType.BRAND,"Brand Not Found"));

        List<InformationUniversalPixels> informationUniversalPixels=universalPixelsRepository
                .findByBrand_BrandId(brandId).stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationUniversalPixels,"UniversalPixels fetched successfully");
    }

    @Override
    @Cacheable(
            value = "UniversalPixels",
            key = "'STATUS_NOT_ACHIEVED'"
    )
    public ApiResponseUniversalPixels getStatusNotAchieved() {

        List<InformationUniversalPixels> informationUniversalPixels=universalPixelsRepository.findByStatusNotAchieved()
                .stream().map(this::mapToInfo).toList();
        return  buildResponse(200,informationUniversalPixels,"Data fetched successfully");
    }

    private InformationUniversalPixels mapToInfo(UniversalPixels universalPixels)
    {
        return mapper.map(universalPixels, InformationUniversalPixels.class);
    }

    private UniversalPixels findByIdOrThrow(Long universalPixelsId)
    {
        return universalPixelsRepository.findById(universalPixelsId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.UNIVERSALPIXELS,"UniversalPixels not found"));
    }

    private ApiResponseUniversalPixels buildResponse(int statusCode, List<InformationUniversalPixels> data, String message)
    {
        return new ApiResponseUniversalPixels(statusCode,new UniversalPixelsData(data==null? Collections.emptyList():data), message);
    }

    private NewRuleSet mapToNewRuleSetEntity(ApiRequestNewRuleSet dto) {
        NewRuleSet entity = new NewRuleSet();
        entity.setAddToAudiences(dto.getAddToAudiences());
        entity.setRemoveFromAudiences(dto.getRemoveFromAudiences());
        entity.setAddToConversions(dto.getAddToConversions());

        if(dto.getAddRules()!=null)
        {
            Set<AddRule> addRules= dto.getAddRules().stream()
                    .map(this::mapToAddRuleEntity).collect(Collectors.toSet());
            entity.setAddRules(addRules);
        }
        return entity;
    }

    private AddRule mapToAddRuleEntity(ApiRequestAddRule apiRequestAddRule) {

        AddRule entity = new AddRule();

        entity.setEnterValue(apiRequestAddRule.getEnterValue());
        entity.setSelectType(apiRequestAddRule.getSelectType());
        entity.setSelectOperator(apiRequestAddRule.getSelectOperator());
        return  entity;
    }


}

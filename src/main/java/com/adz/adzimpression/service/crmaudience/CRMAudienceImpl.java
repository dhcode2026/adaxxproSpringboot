package com.adz.adzimpression.service.crmaudience;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Brand;
import com.adz.adzimpression.model.CRMAudience;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.crmaudience.*;
import com.adz.adzimpression.repository.BrandRepository;
import com.adz.adzimpression.repository.CRMAudienceRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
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

@Service
@AllArgsConstructor
public class CRMAudienceImpl implements CRMAudienceService{


    private  CRMAudienceRepository crmAudienceRepository;
    private  BrandRepository brandRepository;
    private  ModelMapper mapper;
    private  AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseCRMAudience createCRMAudience(Long brandId, ApiRequestCRMAudience apiRequestCRMAudience, HttpServletRequest header) {

        Brand brand=brandRepository.findById(brandId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.BRAND,"Brand Not Found"));
        CRMAudience crmAudience=mapper.map(apiRequestCRMAudience,CRMAudience.class);
        crmAudience.setBrand(brand);
        CRMAudience savedCRMAudience=crmAudienceRepository.save(crmAudience);
        auditLogService.auditlogsave("CRMAudience",savedCRMAudience.getCRMAudienceId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestCRMAudience);

        return buildResponse(201,Collections.singletonList(mapToInfo(savedCRMAudience)),"CRM audience created successfully");

    }

    @Override
    public ApiResponseCRMAudience getCRMAudience() {

        List<InformationCRMAudience> informationCRMAudiences=crmAudienceRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationCRMAudiences,"CRM audience fetched successfully");
    }

    @Override
    public ApiResponseCRMAudience getCRMAudienceById(long CRMAudienceId) {

        CRMAudience crmAudience=findByIdOrThrow(CRMAudienceId);
        return buildResponse(200,Collections.singletonList(mapToInfo(crmAudience)),"CRM audience fetched successfully");
    }

    @Override
    public ApiResponseCRMAudience updateCRMAudienceById(Long CRMAudienceId, ApiRequestCRMAudience apiRequestCRMAudience,HttpServletRequest header) {

        CRMAudience crmAudience=findByIdOrThrow(CRMAudienceId);

        crmAudience.setName(apiRequestCRMAudience.getName());
        crmAudience.setNotes(apiRequestCRMAudience.getNotes());
        CRMAudience updatedCRMAudience=crmAudienceRepository.save(crmAudience);
        auditLogService.auditlogsave("CRMAudience",updatedCRMAudience.getCRMAudienceId(), Long.valueOf(header.getHeader("userId")),"Updated",apiRequestCRMAudience);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedCRMAudience)), "CRM audience updated successfully");
    }

    @Override
    public ApiResponseCRMAudience deleteCRMAudienceById(Long CRMAudienceId,HttpServletRequest header) {

        CRMAudience crmAudience=findByIdOrThrow(CRMAudienceId);
        crmAudienceRepository.delete(crmAudience);
        auditLogService.auditlogsave("CRMAudience",CRMAudienceId, Long.valueOf(header.getHeader("userId")),"Deleted",CRMAudienceId);

        return buildResponse(200,Collections.singletonList(mapToInfo(crmAudience)),"CRM audience deleted successfully");
    }

    @Override
    public ApiResponseCRMAudience getBYDateRange(Long brandId,String range,Date startDate, Date endDate)
    {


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

        List<InformationCRMAudience> informationCRMAudiences=crmAudienceRepository.findByBrand_BrandIdAndCreatedAtBetween(brandId,fromDate,toDate)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationCRMAudiences,"Data fetched successfully");
    }

    @Override
    public ApiResponseCRMAudience updateStatus(Long crmAudienceId, Integer status,HttpServletRequest header) {

        CRMAudience crmAudience=findByIdOrThrow(crmAudienceId);

        crmAudience.setStatus(status);
        CRMAudience updatedStatus=crmAudienceRepository.save(crmAudience);
        auditLogService.auditlogsave("CRMAudience",crmAudienceId, Long.valueOf(header.getHeader("userId")),"Status updated",crmAudienceId);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedStatus)),"Status updated successfully");
    }

    @Override
    public ApiResponseCRMAudience searchCRMAudience(String name) {

        List<InformationCRMAudience> informationCRMAudiences=crmAudienceRepository.findByNameContainingIgnoreCase(name)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationCRMAudiences,"Data fetched successfully");
    }

    @Override
    public ApiResponseCRMAudience getCRMAudienceByBrandId(Long brandId) {

        Brand brand=brandRepository.findById(brandId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.BRAND,"Brand Not Found"));

        List<InformationCRMAudience> informationCRMAudiences=crmAudienceRepository.findByBrand_BrandId(brandId)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationCRMAudiences,"Data fetched successfully");
    }

    @Override
    public ApiResponseCRMAudience getStatusNotAchieved() {

        List<InformationCRMAudience> informationCRMAudiences=crmAudienceRepository.findByStatusNotAchieved()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationCRMAudiences,"Data fetched successfully");
    }

    @Override
    public ApiResponseCRMAudience getStatus(Integer status) {

        List<InformationCRMAudience> informationCRMAudiences=crmAudienceRepository.findByStatus(status)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationCRMAudiences,"Data fetched successfully");
    }

    private InformationCRMAudience mapToInfo(CRMAudience crmAudience)
    {
        return mapper.map(crmAudience, InformationCRMAudience.class);
    }

    private CRMAudience findByIdOrThrow(Long crmAudienceId)
    {
        return crmAudienceRepository.findById(crmAudienceId)
                .orElseThrow(()->new ResourceNotFoundException(404,ResourceType.CRM_AUDIENCE,"CRM audience not found"));
    }

    private ApiResponseCRMAudience buildResponse(int status,List<InformationCRMAudience> data,String message)
    {
        return new ApiResponseCRMAudience(status,new CRMAudienceData(data==null?Collections.emptyList():data),message);
    }
}

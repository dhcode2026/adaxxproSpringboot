package com.adz.adzimpression.service.groups;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Brand;
import com.adz.adzimpression.model.Groups;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.groups.ApiRequestGroups;
import com.adz.adzimpression.payload.groups.ApiResponseGroups;
import com.adz.adzimpression.payload.groups.GroupsData;
import com.adz.adzimpression.payload.groups.InformationGroups;
import com.adz.adzimpression.repository.BrandRepository;
import com.adz.adzimpression.repository.GroupRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Base64;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GroupsServiceImpl implements GroupsService {


    private final ModelMapper mapper;
    private final GroupRepository groupRepository;
    private final BrandRepository brandRepository;
    private static final SecureRandom secureRandom = new SecureRandom();
    private  final AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseGroups getAllGroup() {

        List<InformationGroups> informationGroups= groupRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationGroups,"Groups retrieved successfully");
    }

    @Override
    public ApiResponseGroups createGroups(Long brandId, ApiRequestGroups apiRequestGroups, HttpServletRequest header) {

        Brand brand=brandRepository.findById(brandId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.BRAND,"Brand Not Found"));
        Groups groups=mapper.map(apiRequestGroups, Groups.class);
        groups.setBrand(brand);

        byte[] bytes = new byte[32];
        secureRandom.nextBytes(bytes);
        String token=Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
        groups.setMmpToken(token);
        Groups saveGroup= groupRepository.save(groups);
        auditLogService.auditlogsave("Group",saveGroup.getGroupId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestGroups);
        return buildResponse(201,Collections.singletonList(mapToInfo(saveGroup)),"Group Created successfully");
    }

    @Override
    public ApiResponseGroups updateGroupById(Long groupId, ApiRequestGroups apiRequestGroups,HttpServletRequest header) {

        Groups groups=findByIdOrThrow(groupId);


        groups.setName(apiRequestGroups.getName());
        groups.setInitialStatus(apiRequestGroups.getInitialStatus());
        groups.setBudgetType(apiRequestGroups.getBudgetType());
        groups.setBudget(apiRequestGroups.getBudget());
        groups.setImpressionCap(apiRequestGroups.getImpressionCap());
        groups.setImpressionCaps(apiRequestGroups.getImpressionCaps());
        groups.setPacing(apiRequestGroups.getPacing());
        groups.setGroupBudgetOptimization(apiRequestGroups.getGroupBudgetOptimization());
        groups.setFrequencyCap(apiRequestGroups.getFrequencyCap());
        groups.setAdvertiserSpend(apiRequestGroups.getAdvertiserSpend());
        groups.setRate(apiRequestGroups.getRate());
        groups.setMaxAmount(apiRequestGroups.getMaxAmount());
        groups.setFootfall(apiRequestGroups.getFootfall());
        groups.setCubicCampaign(apiRequestGroups.getCubicCampaign());
        groups.setReach(apiRequestGroups.getReach());
        groups.setStartDate(apiRequestGroups.getStartDate());
        groups.setEndDate(apiRequestGroups.getEndDate());
        groups.setKPIMetric(apiRequestGroups.getKPIMetric());
        groups.setKPIValue(apiRequestGroups.getKPIValue());
        Groups updatedGroups= groupRepository.save(groups);
        auditLogService.auditlogsave("Group",groupId, Long.valueOf(header.getHeader("userId")),"updated",groupId);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedGroups)), "Group updated successfully");
    }

    @Override
    public ApiResponseGroups getGroupById(Long groupId) {

        Groups groups= findByIdOrThrow(groupId);
        return buildResponse(200,Collections.singletonList(mapToInfo(groups)),"Group fetched successfully");
    }

    @Override
    public ApiResponseGroups deleteGroupById(Long groupId,HttpServletRequest header) {

        Groups groups= findByIdOrThrow(groupId);
        groupRepository.delete(groups);
        auditLogService.auditlogsave("Group",groupId, Long.valueOf(header.getHeader("userId")),"Deleted",groupId);

        return buildResponse(200,Collections.singletonList(mapToInfo(groups)),"Group deleted successfully");
    }

    @Override
    public ApiResponseGroups getBYDateRange(Long brandId,String range,Date startDate, Date endDate) {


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


        List<InformationGroups> informationGroups= groupRepository.findByBrand_BrandIdAndCreatedAtBetween(brandId,fromDate,toDate)
                .stream().map(this::mapToInfo).toList();
       return buildResponse(200,informationGroups,"Data fetched successfully");
    }

    @Override
    public ApiResponseGroups updateStatus(Long groupId, Integer status,HttpServletRequest header) {

        Groups groups=findByIdOrThrow(groupId);
        groups.setStatus(status);
        Groups savedGroup= groupRepository.save(groups);
        auditLogService.auditlogsave("Group",groupId, Long.valueOf(header.getHeader("userId")),"Status updated",status);

        return buildResponse(200,Collections.singletonList(mapToInfo(savedGroup)),"Status updated successfully");
    }

    @Override
    public ApiResponseGroups searchGroup(String name) {

        List<InformationGroups> informationGroups= groupRepository.findByNameContainingIgnoreCase(name)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationGroups,"Data fetched successfully");
    }

    @Override
    public ApiResponseGroups getGroupByBrandId(Long brandId) {

        Brand brand=brandRepository.findById(brandId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.BRAND,"Brand Not Found"));

        List<InformationGroups> informationGroups= groupRepository.findByBrand_BrandId(brandId)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationGroups,"Data fetched successfully");
    }

    @Override
    public ApiResponseGroups getStatusNotAchieved() {

        List<InformationGroups> informationGroups=groupRepository.findByStatusNotAchieved()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationGroups,"Data fetched successfully");
    }

    @Override
    public ApiResponseGroups getStatus(Integer status) {

        List<InformationGroups> informationGroups=groupRepository.findByStatus(status)
                .stream().map(this::mapToInfo).toList();
        return  buildResponse(200,informationGroups,"Data fetched successfully");
    }

    private InformationGroups mapToInfo(Groups groups)
    {
        return mapper.map(groups, InformationGroups.class);
    }

    private Groups findByIdOrThrow(Long groupId)
    {
        return groupRepository.findById(groupId)
                .orElseThrow(()->new ResourceNotFoundException(404,ResourceType.GROUP,"Group not found"));
    }

    private ApiResponseGroups buildResponse(int statusCode, List<InformationGroups> data, String message)
    {
        return new ApiResponseGroups(statusCode,new GroupsData(data==null?Collections.emptyList():data),message);
    }

}

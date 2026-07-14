package com.adz.adzimpression.service.universal;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.model.Universal;
import com.adz.adzimpression.payload.addons.AddonsData;
import com.adz.adzimpression.payload.universal.ApiRequestUniversal;
import com.adz.adzimpression.payload.universal.ApiResponseUniversal;
import com.adz.adzimpression.payload.universal.InformationUniversal;
import com.adz.adzimpression.payload.universal.UniversalData;
import com.adz.adzimpression.repository.UniversalRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UniversalServiceImpl implements UniversalService {

    private final UniversalRepository universalRepository;
    private final ModelMapper mapper;
    private final AuditLogServiceImpl auditLogService;

    @Override
    @Cacheable(value = "universal",key = "'ALL'")
    public ApiResponseUniversal getUniversal(){
        List<InformationUniversal> informationUniversals = universalRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationUniversals,"Universal Data Fetched Successfully");
    }

    @Override
    @Cacheable(value = "universal",key = "#universalId")
    public ApiResponseUniversal getUniversalById(Long universalId){
        Universal universal = findByIdOrThrow(universalId);
        return new ApiResponseUniversal(200, new UniversalData(List.of(mapper.map(universal, InformationUniversal.class))),"Universal Data Fetched Successfully");
    }

    @Override
    @CacheEvict(value = "universal",allEntries = true)
    @Transactional
    public ApiResponseUniversal createUniversal(ApiRequestUniversal apiRequestUniversal, HttpServletRequest header){

        Universal savedUniversal = universalRepository.save(mapper.map(apiRequestUniversal, Universal.class));
        auditLogService.auditlogsave("Universal",savedUniversal.getUniversalId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestUniversal);
        return buildResponse(200,Collections.singletonList(mapToInfo(savedUniversal)),"Universal created successfully");

    }

    @Override
    @CacheEvict(value = "universal",allEntries = true)
    @Transactional
    public ApiResponseUniversal updateStatus(Long universalId, Integer status,HttpServletRequest header){
        Universal universal = findByIdOrThrow(universalId);
        universal.setStatus(status);
        Universal updateUniversalStatus = universalRepository.save(universal);
        auditLogService.auditlogsave("Universal",updateUniversalStatus.getUniversalId(), Long.valueOf(header.getHeader("userId")),"Status updated",status);
        return buildResponse(200,Collections.singletonList(mapToInfo(updateUniversalStatus)),"Status updated successfully");
    }

    @Override
    @CacheEvict(value = "universal",allEntries = true)
    @Transactional
    public ApiResponseUniversal updateUniversal(Long universalId, ApiRequestUniversal apiRequestUniversal,HttpServletRequest header){
        Universal universal = findByIdOrThrow(universalId);
        universal.setUniversalName(apiRequestUniversal.getUniversalName());
        Universal updateUniversalData = universalRepository.save(universal);
        auditLogService.auditlogsave("Universal",updateUniversalData.getUniversalId(), Long.valueOf(header.getHeader("userId")),"Updated",universalId);

        return buildResponse(200,Collections.singletonList(mapToInfo(updateUniversalData)),"Universal Updated Successfully");
    }

    @Override
    @CacheEvict(value = "universal",allEntries = true)
    @Transactional
    public ApiResponseUniversal deleteUniversal(Long universalId,HttpServletRequest header){
        Universal universal = findByIdOrThrow(universalId);
        universalRepository.delete(universal);
        auditLogService.auditlogsave("Universal",universalId, Long.valueOf(header.getHeader("userId")),"Deleted",universalId);

        return buildResponse(200,Collections.singletonList(mapToInfo(universal)),"Universal Deleted Successfully");
    }

    @Override
    @Cacheable(
            value = "universal",
            key = "'STATUS::' + #status"
    )
    public ApiResponseUniversal getStatus(Integer status){
        List<InformationUniversal> informationUniversals = universalRepository.findByStatus(status)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200, informationUniversals,"Universal Status Data Fetched Successfully");

    }

    @Override
    @Cacheable(
            value = "universal",
            key = "'SEARCH::' + #universalName.toLowerCase()"
    )
    public ApiResponseUniversal searchUniversal(String universalName){
        List<InformationUniversal> informationUniversals = universalRepository.findByUniversalNameContainingIgnoreCase(universalName)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200, informationUniversals,"Universal Data Fetched Successfully");
    }

    @Override
    @Cacheable(
            value = "universal",
            key = "T(String).valueOf(#range) + '::' + " +
                    "T(String).valueOf(#startDate) + '::' + " +
                    "T(String).valueOf(#endDate)"
    )
    public ApiResponseUniversal getDateFilter(String range, Date startDate, Date endDate){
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

        List<InformationUniversal> informationUniversals =
                universalRepository.findByCreatedAtBetween(fromDate, toDate).stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationUniversals, "Data fetched successfully");

    }

    private InformationUniversal mapToInfo(Universal universal){
        return mapper.map(universal, InformationUniversal.class);
    }

    private Universal findByIdOrThrow(Long universalId) {
        return universalRepository.findById(universalId)
                .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.UNIVERSAL, "Universal Not Found"));
    }

    private ApiResponseUniversal buildResponse(int statusCode, List<InformationUniversal> data, String message)
    {
        return new ApiResponseUniversal(statusCode,new UniversalData(data==null?Collections.emptyList():data),message);
    }

}

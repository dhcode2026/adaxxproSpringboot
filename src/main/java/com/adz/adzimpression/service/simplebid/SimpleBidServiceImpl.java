package com.adz.adzimpression.service.simplebid;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.model.SimpleBid;
import com.adz.adzimpression.payload.addons.AddonsData;
import com.adz.adzimpression.payload.simplebid.ApiRequestSimpleBid;
import com.adz.adzimpression.payload.simplebid.ApiResponseSimpleBid;
import com.adz.adzimpression.payload.simplebid.InformationSimpleBid;
import com.adz.adzimpression.payload.simplebid.SimpleBidData;
import com.adz.adzimpression.repository.SimpleBidRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SimpleBidServiceImpl implements SimpleBidService {

    private final ModelMapper mapper;
    private final SimpleBidRepository simpleBidRepository;
    private  final AuditLogServiceImpl auditLogService;

    @Override
    @Cacheable(value = "simpleBid",key = "'ALL'")
    public ApiResponseSimpleBid getAllSimpleBid() {

        List<InformationSimpleBid> informationSimpleBids= simpleBidRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationSimpleBids,"Simple bids retrieved successfully.");
    }

    @Override
    @CacheEvict(value = "simpleBid",allEntries = true)
    @Transactional
    public ApiResponseSimpleBid createSimpleBid(ApiRequestSimpleBid apiRequestSimpleBid, HttpServletRequest header) {

        SimpleBid savedSimpleBid=simpleBidRepository.save(mapper.map(apiRequestSimpleBid,SimpleBid.class));
        auditLogService.auditlogsave("SimpleBidservice",savedSimpleBid.getSimpleBidId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestSimpleBid);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedSimpleBid)),"Simple bid created successfully.");
    }

    @Override
    @Cacheable(value = "simpleBid",key = "#simpleBidId")
    public ApiResponseSimpleBid getSimpleBidById(Long simpleBidId) {

        SimpleBid simpleBid=findByIdOrThrow(simpleBidId);
        return buildResponse(200,Collections.singletonList(mapToInfo(simpleBid)),"Simple bids retrieved successfully.");
    }

    @Override
    @CacheEvict(value = "simpleBid",allEntries = true)
    @Transactional
    public ApiResponseSimpleBid updateSimpleBidById(Long simpleBidId, ApiRequestSimpleBid apiRequestSimpleBid,HttpServletRequest httpServletRequest) {

        SimpleBid simpleBid=findByIdOrThrow(simpleBidId);
        simpleBid.setName(apiRequestSimpleBid.getName());
        SimpleBid updatedSimpleBid=simpleBidRepository.save(simpleBid);
        auditLogService.auditlogsave("SimpleBidservice",updatedSimpleBid.getSimpleBidId(), Long.valueOf(httpServletRequest.getHeader("userId")),"updated",apiRequestSimpleBid);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedSimpleBid)),"Simple bid updated successfully.");
    }

    @Override
    @CacheEvict(value = "simpleBid",allEntries = true)
    @Transactional
    public ApiResponseSimpleBid deleteSimpleBidById(Long simpleBidId,HttpServletRequest header) {

        SimpleBid simpleBid=findByIdOrThrow(simpleBidId);
        simpleBidRepository.deleteById(simpleBidId);
        auditLogService.auditlogsave("SimpleBidservice",simpleBidId, Long.valueOf(header.getHeader("userId")),"Created",simpleBidId);

        return buildResponse(200,Collections.singletonList(mapToInfo(simpleBid)),"Simple bid deleted successfully.");
    }

    private InformationSimpleBid mapToInfo(SimpleBid simpleBid)
    {
        return mapper.map(simpleBid,InformationSimpleBid.class);
    }

    private SimpleBid findByIdOrThrow(Long simpleBidId) {
        return simpleBidRepository.findById(simpleBidId)
                .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.SIMPLE_BID, "Simple bid not found."));
    }

    private ApiResponseSimpleBid buildResponse(int statusCode, List<InformationSimpleBid> data, String message) {
        return new ApiResponseSimpleBid(statusCode, new SimpleBidData(data==null?Collections.emptyList():data), message);
    }
}

package com.adz.adzimpression.service.smartbid;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.model.SmartBid;
import com.adz.adzimpression.payload.addons.AddonsData;
import com.adz.adzimpression.payload.smartbid.ApiRequestSmartBid;
import com.adz.adzimpression.payload.smartbid.ApiResponseSmartBid;
import com.adz.adzimpression.payload.smartbid.InformationSmartBid;
import com.adz.adzimpression.payload.smartbid.SmartBidData;
import com.adz.adzimpression.repository.SmartBidRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SmartBidServiceImpl implements SmartBidService {


    private final ModelMapper mapper;
    private final SmartBidRepository smartBidRepository;
    private final AuditLogServiceImpl auditLogService;

    @Override
    @Cacheable(value = "smartBid",key = "'ALL'")
    public ApiResponseSmartBid getAllSmartBid() {

        List<InformationSmartBid> informationSmartBids=smartBidRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationSmartBids,"Smart bids retrieved successfully.");
    }

    @Override
    @CacheEvict(value = "smartBid",allEntries = true)
    @Transactional
    public ApiResponseSmartBid createSmartBid(ApiRequestSmartBid apiRequestSmartBid, HttpServletRequest header) {

        SmartBid savedSmartBid=smartBidRepository.save(mapper.map(apiRequestSmartBid, SmartBid.class));
        auditLogService.auditlogsave("SmarBidService",savedSmartBid.getSmartBidId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestSmartBid);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedSmartBid)),"Smart bid created successfully.");
    }

    @Override
    @Cacheable(value = "smartBid",key = "#smartBidId")
    public ApiResponseSmartBid getSmartBidById(Long smartBidId) {

        SmartBid smartBid=findByIdOrThrow(smartBidId);
        return buildResponse(200,Collections.singletonList(mapToInfo(smartBid)),"Smart bid retrieved successfully.");

    }

    @Override
    @CacheEvict(value = "smartBid", allEntries = true)
    @Transactional
    public ApiResponseSmartBid updateSmartBidById(Long smartBidId, ApiRequestSmartBid apiRequestSmartBid,HttpServletRequest httpServletRequest) {

        SmartBid smartBid=findByIdOrThrow(smartBidId);
        smartBid.setName(apiRequestSmartBid.getName());
        SmartBid updatedSmartBid=smartBidRepository.save(smartBid);
        auditLogService.auditlogsave("SmarBidService",updatedSmartBid.getSmartBidId(), Long.valueOf(httpServletRequest.getHeader("userId")),"Updated",apiRequestSmartBid);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedSmartBid)),"Smart bid updated successfully.");
    }

    @Override
    @CacheEvict(value = "smartBid", allEntries = true)
    @Transactional
    public ApiResponseSmartBid deleteSmartBidById(Long smartBidId,HttpServletRequest httpServletRequest)
    {
        SmartBid smartBid=findByIdOrThrow(smartBidId);
        smartBidRepository.deleteById(smartBidId);
        auditLogService.auditlogsave("SmarBidService",smartBidId, Long.valueOf(httpServletRequest.getHeader("userId")),"Deleted",smartBidId);

        return buildResponse(200,Collections.singletonList(mapToInfo(smartBid)),"Smart bid deleted successfully.");
    }

    private InformationSmartBid  mapToInfo(SmartBid smartBid)
    {
        return mapper.map(smartBid, InformationSmartBid.class);
    }

    private ApiResponseSmartBid buildResponse(int statusCode, List<InformationSmartBid> data, String message)
    {
        return new ApiResponseSmartBid(statusCode,new SmartBidData(data==null? Collections.emptyList():data),message);
    }

    private SmartBid findByIdOrThrow(Long simpleBidId)
    {
        return smartBidRepository.findById(simpleBidId)
                .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.SMART_BID, "Smart bid not found."));
    }
}

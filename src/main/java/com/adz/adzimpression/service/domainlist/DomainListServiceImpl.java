package com.adz.adzimpression.service.domainlist;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.DomainList;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.addons.AddonsData;
import com.adz.adzimpression.payload.domainlist.ApiRequestDomainList;
import com.adz.adzimpression.payload.domainlist.ApiResponseDomainList;
import com.adz.adzimpression.payload.domainlist.DomainListData;
import com.adz.adzimpression.payload.domainlist.InformationDomainList;
import com.adz.adzimpression.repository.DomainListRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DomainListServiceImpl implements DomainListService {

    private final DomainListRepository domainListRepository;
    private final ModelMapper mapper;
    private final AuditLogServiceImpl auditLogService;

    @Override
    public Page<InformationDomainList>  getAllDomainList(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return domainListRepository.findAll(pageable)
                .map(this::mapToInfo);

    }

    @Override
    public ApiResponseDomainList createDomainList(ApiRequestDomainList apiRequestDomainList, HttpServletRequest header) {

        DomainList domainList=mapper.map(apiRequestDomainList,DomainList.class);
        domainList.setDomainListCount(domainList.getDomains().size());
        DomainList savedDomainList=domainListRepository.save(domainList);
        auditLogService.auditlogsave("DomainList",savedDomainList.getDomainListId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestDomainList);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedDomainList)),"Domain list created successfully");
    }

    @Override
    public ApiResponseDomainList getDomainListById(Long domainListId) {

        DomainList domainList=findByIdOrThrow(domainListId);
        return buildResponse(200,Collections.singletonList(mapToInfo(domainList)),"Domain list fetched successfully");
    }

    @Override
    public ApiResponseDomainList updateDomainListById(Long domainListId, ApiRequestDomainList apiRequestDomainList,HttpServletRequest header) {

        DomainList domainList=findByIdOrThrow(domainListId);
        domainList.setName(apiRequestDomainList.getName());
        domainList.setListType(apiRequestDomainList.getListType());
        domainList.setDomains(apiRequestDomainList.getDomains());
       DomainList updatedDomainList=domainListRepository.save(domainList);
        auditLogService.auditlogsave("DomainList",domainListId, Long.valueOf(header.getHeader("userId")),"Updated",apiRequestDomainList);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedDomainList)),"Domain list updated successfully");
    }

    @Override
    public ApiResponseDomainList deleteDomainListById(Long domainListId,HttpServletRequest header) {

        DomainList domainList=findByIdOrThrow(domainListId);
        domainListRepository.delete(domainList);
        auditLogService.auditlogsave("DomainList",domainListId, Long.valueOf(header.getHeader("userId")),"Deleted",domainListId);

        return buildResponse(200,Collections.singletonList(mapToInfo(domainList)),"Domain list deleted successfully");
    }

    @Override
    public ApiResponseDomainList uploadFile(Long domainListId, MultipartFile file,HttpServletRequest header) {

        DomainList domainList=findByIdOrThrow(domainListId);

        try {
            domainList.setFileData(file.getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        DomainList uploadDomainList=domainListRepository.save(domainList);
        auditLogService.auditlogsave("DomainList",domainListId, Long.valueOf(header.getHeader("userId")),"Created",domainListId);

        return buildResponse(200,Collections.singletonList(mapToInfo(uploadDomainList)),"File uploaded successfully.");
    }

    @Override
    public byte[] downloadFile(Long domainListId) {

        DomainList domainList=findByIdOrThrow(domainListId);

        return domainList.getFileData();
    }

    private InformationDomainList mapToInfo(DomainList domainList)
    {
        return mapper.map(domainList, InformationDomainList.class);
    }

    private DomainList findByIdOrThrow(Long domainListId)
    {
       return domainListRepository.findById(domainListId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.DOMAIN_LIST,"DomainList not found"));
    }

    private ApiResponseDomainList buildResponse(int statusCode, List<InformationDomainList> data, String message)
    {
        return new ApiResponseDomainList(statusCode,new DomainListData(data==null?Collections.emptyList():data),message);
    }

}

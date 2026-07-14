package com.adz.adzimpression.service.addset;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.AddSet;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.addons.AddonsData;
import com.adz.adzimpression.payload.addset.AddSetData;
import com.adz.adzimpression.payload.addset.ApiRequestAddSet;
import com.adz.adzimpression.payload.addset.ApiResponseAddSet;
import com.adz.adzimpression.payload.addset.InformationAddSet;
import com.adz.adzimpression.repository.AddSetRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
@AllArgsConstructor
public class AddSetServiceImpl implements AddSetService {

    private  AddSetRepository addSetRepository;
    private  ModelMapper mapper;
    private  AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseAddSet getAllAddSet() {

        List<InformationAddSet> informationAddSets=addSetRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationAddSets,"Successfully retrieved all AddSet entries.");
    }

    @Override
    public ApiResponseAddSet createAddSet(ApiRequestAddSet apiRequestAddSet, HttpServletRequest header) {

        AddSet savedAddSet=addSetRepository.save(mapper.map(apiRequestAddSet, AddSet.class));
        auditLogService.auditlogsave("Addset",savedAddSet.getAddSetId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestAddSet);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedAddSet)),"AddSet created successfully.");
    }

    @Override
    public ApiResponseAddSet getAddSetById(Long addSetId) {

        AddSet addSet=findByIdOrThrow(addSetId);
        return buildResponse(200,Collections.singletonList(mapToInfo(addSet)),"Add set retrieved successfully.");
    }

    @Override
    public ApiResponseAddSet updateAddSetById(Long addSetId, ApiRequestAddSet apiRequestAddSet,HttpServletRequest header) {

        AddSet addSet=findByIdOrThrow(addSetId);
        addSet.setName(apiRequestAddSet.getName());
        AddSet updatedAddSet=addSetRepository.save(addSet);
        auditLogService.auditlogsave("Addset",updatedAddSet.getAddSetId(), Long.valueOf(header.getHeader("userId")),"Updated",apiRequestAddSet);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedAddSet)),"AddSet updated successfully.");
    }

    @Override
    public ApiResponseAddSet deleteAddSetById(Long addSetId,HttpServletRequest header) {

        AddSet addSet=findByIdOrThrow(addSetId);
        addSetRepository.delete(addSet);
        auditLogService.auditlogsave("Addset",addSetId, Long.valueOf(header.getHeader("userId")),"Deleted",addSetId);

        return buildResponse(200,Collections.singletonList(mapToInfo(addSet)),"AddSet deleted successfully.");
    }

    private InformationAddSet mapToInfo(AddSet addSet)
    {
        return mapper.map(addSet, InformationAddSet.class);
    }

    private AddSet findByIdOrThrow(Long addSetId)
    {
        return addSetRepository.findById(addSetId)
                .orElseThrow(()->new ResourceNotFoundException(404,ResourceType.ADD_SET,"Add set not found."));
    }

    private ApiResponseAddSet buildResponse(int statusCode, List<InformationAddSet> data, String message)
    {
        return new ApiResponseAddSet(statusCode,new AddSetData(data==null?Collections.emptyList():data),message);
    }
}

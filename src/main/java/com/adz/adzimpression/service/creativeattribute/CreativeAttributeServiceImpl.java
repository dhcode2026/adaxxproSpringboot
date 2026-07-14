package com.adz.adzimpression.service.creativeattribute;
import com.adz.adzimpression.model.CreativeAttribute;
import com.adz.adzimpression.payload.creativeattributes.ApiRequestCreativeAttribute;
import com.adz.adzimpression.payload.creativeattributes.ApiResponseCreativeAttribute;
import com.adz.adzimpression.payload.creativeattributes.CreativeAttributeData;
import com.adz.adzimpression.payload.creativeattributes.InformationCreativeAttribute;

import com.adz.adzimpression.repository.CreativeAttributeRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
@Service
@RequiredArgsConstructor
public class CreativeAttributeServiceImpl implements CreativeAttributeService {

    private final CreativeAttributeRepository creativeAttributeRepository;
    private final ModelMapper mapper;
    private  final AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseCreativeAttribute getAllCreativeAttributes() {

        List<InformationCreativeAttribute> informationCreativeAttributes=creativeAttributeRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationCreativeAttributes,"Creative Attributes retrieved successfully.");
    }


    public ApiResponseCreativeAttribute createCreativeAttribute(ApiRequestCreativeAttribute apiRequestCreativeAttribute, HttpServletRequest header) {
        CreativeAttribute savedCreativeAttribute=creativeAttributeRepository.save(mapper.map(apiRequestCreativeAttribute,CreativeAttribute.class));
    
        return buildResponse(201,Collections.singletonList(mapToInfo(savedCreativeAttribute)),"Creative Attribute created successfully.");
    }
        private InformationCreativeAttribute mapToInfo(CreativeAttribute creativeAttribute)
    {
        return mapper.map(creativeAttribute,InformationCreativeAttribute.class);
    }
private ApiResponseCreativeAttribute buildResponse(int status, List<InformationCreativeAttribute> data, String message) {
        return new ApiResponseCreativeAttribute(status, new CreativeAttributeData(data==null?Collections.emptyList():data), message);
    }
    
}

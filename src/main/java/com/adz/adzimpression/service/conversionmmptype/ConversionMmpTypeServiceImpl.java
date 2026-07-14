package com.adz.adzimpression.service.conversionmmptype;

import com.adz.adzimpression.model.ConversionMmpType;
import com.adz.adzimpression.payload.conversionmmptype.ApiRequestConversionMmpType;
import com.adz.adzimpression.payload.conversionmmptype.ApiResponseConversionMmpType;
import com.adz.adzimpression.payload.conversionmmptype.ConversionMmpTypeData;
import com.adz.adzimpression.payload.conversionmmptype.InformationConversionMmpType;
import com.adz.adzimpression.repository.ConversionMmpTypeRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
@AllArgsConstructor
public class ConversionMmpTypeServiceImpl implements ConversionMmpTypeService {

    private  ConversionMmpTypeRepository conversionMmpTypeRepository;
    private  ModelMapper modelMapper;
    private  AuditLogServiceImpl auditLogService;



    private ApiResponseConversionMmpType buildResponse(int status, List<InformationConversionMmpType> data, String message)
    {
        return new ApiResponseConversionMmpType(status,new ConversionMmpTypeData(data==null? Collections.emptyList():data),message);
    }

    private InformationConversionMmpType mapToInfo(ConversionMmpType conversionMmpType)
    {
        return  modelMapper.map(conversionMmpType,InformationConversionMmpType.class);
    }

    @Override
    public ApiResponseConversionMmpType getAllConversionMmpType() {

        List<InformationConversionMmpType> informationConversionMmpTypes=conversionMmpTypeRepository
                .findAll().stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationConversionMmpTypes,"conversionMmpType fetched successfully");
    }

    @Override
    public ApiResponseConversionMmpType createConversionMmpType(ApiRequestConversionMmpType apiRequestConversionMmpType, HttpServletRequest header) {

        ConversionMmpType conversionMmpType=modelMapper.map(apiRequestConversionMmpType,ConversionMmpType.class);
        ConversionMmpType savedConversionMmpType=conversionMmpTypeRepository.save(conversionMmpType);
        auditLogService.auditlogsave("ConversionMmptype",savedConversionMmpType.getConversionMmpTypeId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestConversionMmpType);
        return buildResponse(201,List.of(mapToInfo(savedConversionMmpType)),"conversionMmpType saved successfully");
    }
}

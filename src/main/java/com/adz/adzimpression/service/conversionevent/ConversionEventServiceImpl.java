package com.adz.adzimpression.service.conversionevent;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Brand;
import com.adz.adzimpression.model.Conversion;
import com.adz.adzimpression.model.ConversionEvent;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.conversionevent.ApiRequestConversionEvent;
import com.adz.adzimpression.payload.conversionevent.ApiResponseConversionEvent;
import com.adz.adzimpression.payload.conversionevent.ConversionEventData;
import com.adz.adzimpression.payload.conversionevent.InformationConversionEvent;
import com.adz.adzimpression.repository.AdminRepository;
import com.adz.adzimpression.repository.BrandRepository;
import com.adz.adzimpression.repository.ConversionEventRepository;
import com.adz.adzimpression.repository.ConversionRepository;
import com.adz.adzimpression.security.service.SecurityRoleHelper;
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
public class ConversionEventServiceImpl implements ConversionEventService {

    private  ConversionEventRepository conversionEventRepository;
    private  ConversionRepository conversionRepository;
    private  ModelMapper modelMapper;
    private  AuditLogServiceImpl auditLogServiceImpl;
    private SecurityRoleHelper roleHelper;
    private AdminRepository adminRepository;

    @Override
    public ApiResponseConversionEvent getAllConversionEvent(ApiRequestConversionEvent request,HttpServletRequest header) {


        if(roleHelper.isSuperAdmin()){
            List<InformationConversionEvent> informationConversionEvent=conversionEventRepository
                    .findAllData(request.getConversionId());
            return buildResponse(200,informationConversionEvent ,"Conversion Event data fetched successfully");
        }
        else if(roleHelper.isAgency()){
            List<Long> conversionIds=conversionEventRepository.findConversionIdsByAgency(Long.valueOf(header.getHeader("userId")));

            List<InformationConversionEvent> informationConversionEvent=conversionEventRepository
                    .conversioneventAgency(Long.valueOf(header.getHeader("userId")),conversionIds);
            return buildResponse(200,informationConversionEvent ,"Conversion Event data fetched successfully");
        }
        else if(roleHelper.isAdvertiser()){
            List<Long> conversionIds=conversionEventRepository.findConversionIdsByAdvertise(Long.valueOf(header.getHeader("userId")));

            List<InformationConversionEvent> informationConversionEvent=conversionEventRepository
                    .conversioneventAdvertiser(Long.valueOf(header.getHeader("userId")),conversionIds);
            return buildResponse(200,informationConversionEvent ,"Conversion Event data fetched successfully");
        }

        else if(roleHelper.isAccountManager()){
            List<Long> advertiserIds = adminRepository.findAdvertiserIdsByAccountManagerId(Long.valueOf(header.getHeader("userId")));
            List<Long> conversionIds=conversionEventRepository.findConversionIdsByAdvertiser(Long.valueOf(header.getHeader("userId")), advertiserIds);

            List<InformationConversionEvent> informationConversionEvent=conversionEventRepository
                    .findConversionIdsByAccountManager(Long.valueOf(header.getHeader("userId")),conversionIds);
            return buildResponse(200,informationConversionEvent ,"Conversion Event data fetched successfully");
        }

      else{
            List<InformationConversionEvent> informationConversionEvent=conversionEventRepository
                    .findAllData(request.getConversionId());
            return buildResponse(200,informationConversionEvent ,"Conversion Event data fetched successfully");

        }

  }

    @Override
    public ApiResponseConversionEvent createConversionEvent(ApiRequestConversionEvent request, HttpServletRequest header) {

       Conversion conversion=conversionRepository.findById(request.getConversionId())
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.CONVERSION,"Conversion not found"));
       conversion.setConversionId(conversion.getConversionId());
        ConversionEvent conversionEvent=modelMapper.map(request,ConversionEvent.class);



        ConversionEvent savedConversionEvent= conversionEventRepository.save(conversionEvent);
        auditLogServiceImpl.auditlogsave("Conversion Event",savedConversionEvent.getConversionEventId(), Long.valueOf(header.getHeader("userId")),"Created",request);
       return buildResponse(201, List.of(modelMapper.map(savedConversionEvent,InformationConversionEvent.class)),"Conversion Event Created Successfully");
    }

    @Override
    public ApiResponseConversionEvent getConversionEventById(Long conversionEventId) {

        ConversionEvent conversionEvent=findByIdOrThrow(conversionEventId);
        return buildResponse(200, List.of(modelMapper.map(conversionEvent,InformationConversionEvent.class)),"Conversion Event data fetched successfully");
    }

    @Override
    public ApiResponseConversionEvent updateConversionEventById(Long conversionEventId, ApiRequestConversionEvent request,HttpServletRequest header) {

        ConversionEvent conversionEvent=findByIdOrThrow(conversionEventId);
        conversionEvent.setEventName(request.getEventName());
        conversionEvent.setMapName(request.getMapName());
        conversionEvent.setEventValue(request.getEventValue());
        ConversionEvent updatedConversionEvent=conversionEventRepository.save(conversionEvent);
        auditLogServiceImpl.auditlogsave("Conversion Event",updatedConversionEvent.getConversionEventId(), Long.valueOf(header.getHeader("userId")),"Updated",request);

        return buildResponse(200, List.of(modelMapper.map(updatedConversionEvent,InformationConversionEvent.class)),"conversion Event updated successfully");
    }

    @Override
    public ApiResponseConversionEvent deleteConversionEventById(Long conversionEventId,HttpServletRequest header) {

        ConversionEvent conversionEvent=findByIdOrThrow(conversionEventId);
        conversionEventRepository.delete(conversionEvent);
        auditLogServiceImpl.auditlogsave("Conversion Event",conversionEvent.getConversionEventId(), Long.valueOf(header.getHeader("userId")),"Deleted",conversionEventId);

        return buildResponse(200, List.of(modelMapper.map(conversionEvent,InformationConversionEvent.class)),"Conversion Event deleted successfully");
    }


    private ApiResponseConversionEvent buildResponse(Integer status,List<InformationConversionEvent> data,String message)
    {
        return new ApiResponseConversionEvent(status,new ConversionEventData(data==null? Collections.emptyList():data),message);
    }

    private ConversionEvent findByIdOrThrow(Long conversionEventId)
    {
        return conversionEventRepository.findById(conversionEventId)
                .orElseThrow(()->new ResourceNotFoundException(404,ResourceType.CONVERSION_EVENT,"Conversion Event not found"));
    }
}

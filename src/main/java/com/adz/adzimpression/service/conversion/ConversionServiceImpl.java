package com.adz.adzimpression.service.conversion;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Conversion;
import com.adz.adzimpression.model.ConversionCategory;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.conversion.*;
import com.adz.adzimpression.repository.AdminRepository;
import com.adz.adzimpression.repository.ConversionCategoryRepository;
import com.adz.adzimpression.repository.ConversionRepository;
import com.adz.adzimpression.security.service.SecurityRoleHelper;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
public class ConversionServiceImpl implements ConversionService {


    private  ConversionRepository conversionRepository;
    private  ModelMapper mapper;
    private  ConversionCategoryRepository conversionCategoryRepository;
    private  SecurityRoleHelper roleHelper;
    private  AuditLogServiceImpl auditLogServiceImpl;
    private  AdminRepository adminRepository;

    @Override
    public ApiResponseConversion getAllConversion(
            Integer page,
            Integer size,
            HttpServletRequest httpServletRequest) {


//        if(roleHelper.isSuperAdmin())
//        {
//
//            List<InformationConversion> informationConversions = conversionRepository.findAll()
//                    .stream().map(this::mapToInfo).toList();
//            return buildResponse(200,informationConversions,"Conversions fetched successfully");
//        }

        if (roleHelper.isSuperAdmin()) {

            int offset = (page - 1) * size;

            List<InformationConversion> informationConversions =
                    conversionRepository.findAllRecord(size, offset);

            Long totalRows = conversionRepository.getTotalCount();

            return buildResponse(
                    200,
                    informationConversions,
                    page,
                    size,
                    totalRows,
                    "Conversions fetched successfully");
        }
        else if (roleHelper.isAgency())
        {

//            List<InformationConversion> informationConversions =
//                    conversionRepository.findAllAgencyRecord(
//                            Long.valueOf(httpServletRequest.getHeader("userId"))
//                    );

            Long userId = Long.valueOf(httpServletRequest.getHeader("userId"));

            int offset = (page - 1) * size;

            List<InformationConversion> informationConversions =
                    conversionRepository.findAllAgencyRecord(
                            userId,
                            size,
                            offset);

//            return buildResponse(
//                    200,informationConversions,
//                    "Conversions fetched successfully");

            Long totalRows =
                    conversionRepository.getAgencyTotalCount(userId);

            return buildResponse(
                    200,
                    informationConversions,
                    page,
                    size,
                    totalRows,
                    "Conversions fetched successfully");
        }
        else if(roleHelper.isAdvertiser())
        {

//            List<InformationConversion> informationConversions =
//                    conversionRepository.findAllAdvertiserRecord(
//                            Long.valueOf(httpServletRequest.getHeader("userId")));

            Long userId = Long.valueOf(httpServletRequest.getHeader("userId"));

            int offset = (page - 1) * size;

            List<InformationConversion> informationConversions =
                    conversionRepository.findAllAdvertiserRecord(
                            userId,
                            size,
                            offset);


//            return buildResponse(200,informationConversions,"Conversions fetched successfully");

            Long totalRows =
                    conversionRepository.getAdvertiserTotalCount(userId);

            return buildResponse(
                    200,
                    informationConversions,
                    page,
                    size,
                    totalRows,
                    "Conversions fetched successfully");

        }
        else if(roleHelper.isAccountManager())
        {
//            List<Long> advertiser_id =
//                    adminRepository.findAdvertiserIdsByAccountManagerId(
//                            Long.valueOf(httpServletRequest.getHeader("userId")));



//            List<InformationConversion> informationConversions =
//                    conversionRepository.findAllAccountManagerRecord(
//                            Long.valueOf(httpServletRequest.getHeader("userId")),
//                            advertiser_id);

            Long userId = Long.valueOf(httpServletRequest.getHeader("userId"));

            int offset = (page - 1) * size;

            List<Long> advertiserIds =
                    adminRepository.findAdvertiserIdsByAccountManagerId(userId);

            List<InformationConversion> informationConversions =
                    conversionRepository.findAllAccountManagerRecord(
                            userId,
                            advertiserIds,
                            size,
                            offset);


//            return buildResponse(200,informationConversions,"Conversions fetched successfully");

            Long totalRows =
                    conversionRepository.getAccountManagerTotalCount(
                            userId,
                            advertiserIds);

            return buildResponse(
                    200,
                    informationConversions,
                    page,
                    size,
                    totalRows,
                    "Conversions fetched successfully");

        }
        else
        {
            if(httpServletRequest.getHeader("advertiserId")!=null)
            {

//                List<InformationConversion> informationConversions =
//                        conversionRepository.findAllUserRecordWithAdvertiser(
//                                httpServletRequest.getHeader("userId"),
//                                httpServletRequest.getHeader("advertiserId"));

                String userId = httpServletRequest.getHeader("userId");
                String advertiserId = httpServletRequest.getHeader("advertiserId");

                int offset = (page - 1) * size;

                List<InformationConversion> informationConversions =
                        conversionRepository.findAllUserRecordWithAdvertiser(
                                userId,
                                advertiserId,
                                size,
                                offset);

//                return buildResponse(200,informationConversions,"Conversions fetched successfully");

                Long totalRows =
                        conversionRepository.getUserAdvertiserTotalCount(
                                userId,
                                advertiserId);

                return buildResponse(
                        200,
                        informationConversions,
                        page,
                        size,
                        totalRows,
                        "Conversions fetched successfully");
            }
            else
            {

//                List<InformationConversion> informationConversions =
//                        conversionRepository.findAllUserRecordWithAgency(
//                                httpServletRequest.getHeader("userId"),
//                                httpServletRequest.getHeader("agencyId"));

                String userId = httpServletRequest.getHeader("userId");
                String agencyId = httpServletRequest.getHeader("agencyId");

                int offset = (page - 1) * size;

                List<InformationConversion> informationConversions =
                        conversionRepository.findAllUserRecordWithAgency(
                                userId,
                                agencyId,
                                size,
                                offset);

//                return buildResponse(200,informationConversions,"Conversions fetched successfully");

                Long totalRows =
                        conversionRepository.getUserAgencyTotalCount(
                                userId,
                                agencyId);

                return buildResponse(
                        200,
                        informationConversions,
                        page,
                        size,
                        totalRows,
                        "Conversions fetched successfully");
            }

        }
    }

    @Override
    public ApiResponseConversion createConversion(ApiRequestConversion requestConversion,HttpServletRequest httpServletRequest) {

        Conversion conversion=mapper.map(requestConversion, Conversion.class);

        if(roleHelper.isAgency()) {

            conversion.setAgencyId(Long.valueOf(httpServletRequest.getHeader("userId")));
        }
        else if(roleHelper.isAdvertiser())
        {
            conversion.setAdvertiserId(Long.valueOf(httpServletRequest.getHeader("userId")));
            conversion.setAgencyId(Long.valueOf(httpServletRequest.getHeader("agencyId")));
        }
        else if(roleHelper.isAccountManager()){

            conversion.setUserId(Long.valueOf(httpServletRequest.getHeader("userId")));
        }
        else if (!roleHelper.isSystemRole()) {

            if (httpServletRequest.getHeader("advertiserId")!=null){
                conversion.setUserId(Long.parseLong(httpServletRequest.getHeader("userId")));
                conversion.setAgencyId(Long.parseLong(httpServletRequest.getHeader("agencyId")));
                conversion.setAdvertiserId(Long.parseLong(httpServletRequest.getHeader("advertiserId")));
            }
            else{
                conversion.setUserId(Long.parseLong(httpServletRequest.getHeader("userId")));
                conversion.setAgencyId(Long.parseLong(httpServletRequest.getHeader("agencyId")));

            }

        }
        conversion.setUserId(Long.parseLong(httpServletRequest.getHeader("userId")));

        if(conversion.getOtherValue()!=null)
        {
            ConversionCategory category=new ConversionCategory();
            category.setName(conversion.getOtherValue());
            conversionCategoryRepository.save(category);
        }

        if(conversion.getSecondaryOtherValue()!=null)
        {
            ConversionCategory category=new ConversionCategory();
            category.setName(conversion.getSecondaryOtherValue());
            conversionCategoryRepository.save(category);
        }

        Conversion savedConversion=conversionRepository.save(conversion);
        auditLogServiceImpl.auditlogsave("Conversion",savedConversion.getConversionId(), Long.valueOf(httpServletRequest.getHeader("userID")),"Created",requestConversion);
        return buildResponse(
                201,
                Collections.singletonList(mapToInfo(savedConversion)),
                "Conversion created successfully");
    }

    @Override
    public ApiResponseConversion getConversionById(Long conversionId,HttpServletRequest httpServletRequest) {

        Conversion conversion = findByIdOrThrow(conversionId);

        return buildResponse(200, Collections.singletonList(mapToInfo(conversion)), "Conversion fetched successfully");


    }

    @Override
    public ApiResponseConversion updateConversionById(Long conversionId, ApiRequestConversion apiRequestConversion,HttpServletRequest httpServletRequest) {

        Conversion conversion=findByIdOrThrow(conversionId);

        conversion.setName(apiRequestConversion.getName());
        conversion.setUserList(apiRequestConversion.getUserList());
        conversion.setBaseUrl(apiRequestConversion.getBaseUrl());
        conversion.setSelectedMacros(apiRequestConversion.getSelectedMacros());
        conversion.setSecondaryPrice(apiRequestConversion.getSecondaryPrice());
        conversion.setGlobalSetting(apiRequestConversion.getGlobalSetting());
        conversion.setSecurityToken(apiRequestConversion.getSecurityToken());
        conversion.setNotes(apiRequestConversion.getNotes());
        conversion.setImpressionUrl(apiRequestConversion.getImpressionUrl());
        conversion.setSecondaryConversion(apiRequestConversion.getSecondaryConversion());
        conversion.setLabelValue(apiRequestConversion.getLabelValue());
        conversion.setSecondaryOtherValue(apiRequestConversion.getSecondaryOtherValue());
        conversion.setDefaultValue(apiRequestConversion.getDefaultValue());
        conversion.setPid(apiRequestConversion.getPid());
        conversion.setMmType(apiRequestConversion.getMmType());
        conversion.setOtherValue(apiRequestConversion.getOtherValue());
        Conversion updatedConversion=conversionRepository.save(conversion);
        auditLogServiceImpl.auditlogsave("Conversion",updatedConversion.getConversionId(), Long.valueOf(httpServletRequest.getHeader("userID")),"Updated",apiRequestConversion);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedConversion)),"Conversion updated successfully");
    }

    @Override
    public ApiResponseConversion deleteConversionById(Long conversionId,HttpServletRequest httpServletRequest) {

        Conversion conversion=findByIdOrThrow(conversionId);



        if(roleHelper.isSuperAdmin())
        {
            conversionRepository.delete(conversion);
            auditLogServiceImpl.auditlogsave("Conversion",conversionId, Long.valueOf(httpServletRequest.getHeader("userID")),"Deleted",conversionId);

            return buildResponse(200,Collections.singletonList(mapToInfo(conversion)),"Conversion deleted successfully");
        }
        else
        {
            throw new AccessDeniedException("Access denied");
        }

    }

    @Override
    public ApiResponseConversion saveSelectedMacros(ApiRequestCreateSelectedMacros request,HttpServletRequest httpServletRequest) {

        Conversion conversion=findByIdOrThrow(request.getConversionId());

        conversion.setSelectedMacros(request.getSelectedMacros());
        Conversion savedData=conversionRepository.save(conversion);

        auditLogServiceImpl.auditlogsave("Conversion",savedData.getConversionId(), Long.valueOf(httpServletRequest.getHeader("userID")),"Saved",request);

        return buildResponse(201,List.of(mapToInfo(savedData)),"Conversion saved successfully");

    }

    private InformationConversion mapToInfo(Conversion conversion)
    {
        return mapper.map(conversion,InformationConversion.class);
    }

    private Conversion findByIdOrThrow(Long conversionId)
    {
        return conversionRepository.findById(conversionId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.CONVERSION,"Conversion not found"));
    }

    private ApiResponseConversion buildResponse(
            int statusCode,
            List<InformationConversion> data,
            Integer page,
            Integer size,
            Long totalRows,
            String message)
    {
        Long totalPages = (long) Math.ceil((double) totalRows / size);
        return new ApiResponseConversion(
                statusCode,
                new ConversionData(
                        data==null?Collections.emptyList():data,
                        page,
                        size,
                        totalRows,
                        totalPages), message);
    }

    private ApiResponseConversion buildResponse(
            int statusCode,
            List<InformationConversion> data,
            String message) {

        return new ApiResponseConversion(
                statusCode,
                new ConversionData(
                        data == null ? Collections.emptyList() : data,
                        null,
                        null,
                        null,
                        null
                ),
                message
        );
    }
}

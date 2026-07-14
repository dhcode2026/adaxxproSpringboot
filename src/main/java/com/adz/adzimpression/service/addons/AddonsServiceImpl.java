package com.adz.adzimpression.service.addons;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.addons.*;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import com.adz.adzimpression.model.Addons;
import com.adz.adzimpression.repository.AddonsRespository;

@Service
@AllArgsConstructor
public class AddonsServiceImpl  implements AddonsService {



    private  AddonsRespository addonsRespository;
    private  ModelMapper mapper;
    private  AuditLogServiceImpl auditLogServiceImpl;


    @Override
    public ApiResponseAddons createAddons(ApiRequestAddons apiRequestAddons, HttpServletRequest header) {

        Addons addons=mapper.map(apiRequestAddons,Addons.class);
        Addons savedAddons=addonsRespository.save(addons);
        auditLogServiceImpl.auditlogsave("Addons",savedAddons.getAddonsId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestAddons);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedAddons)),"Addon created successfully");

    }

    @Override
    public ApiResponseAddons getAllAddons() {

        List<InformationAddons> addons=addonsRespository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,addons,"Addons fetched successfully");
    }

    @Override
    public ApiResponseAddons getAddonsById(Long addonsId) {

        Addons addons=findByIdOrThrow(addonsId);
        return buildResponse(200,Collections.singletonList(mapToInfo(addons)), "Addon fetched successfully");
    }

    @Override
    public ApiResponseAddons deleteAddonsById(Long addonsId,HttpServletRequest header) {

        Addons addons=findByIdOrThrow(addonsId);
        addonsRespository.delete(addons);
        auditLogServiceImpl.auditlogsave("Addons",addons.getAddonsId(), Long.valueOf(header.getHeader("userId")),"Deleted",addonsId);

        return buildResponse(200,Collections.singletonList(mapToInfo(addons)), "Addon deleted successfully");
    }

    @Override
    public ApiResponseAddons updateAddonsById(Long addonsId,ApiRequestAddons apiRequestAddons,HttpServletRequest header) {

        Addons addons=findByIdOrThrow(addonsId);

        addons.setName(apiRequestAddons.getName());
        addons.setServiceProvider(apiRequestAddons.getServiceProvider());
        addons.setAddOnAmount(apiRequestAddons.getAddOnAmount());
        addons.setAddOnType(apiRequestAddons.getAddOnType());
        Addons updatedAddons=addonsRespository.save(addons);
        auditLogServiceImpl.auditlogsave("Addons",addons.getAddonsId(), Long.valueOf(header.getHeader("userId")),"Updated",addonsId);


        return buildResponse(200,Collections.singletonList(mapToInfo(updatedAddons)),"Addon updated successfully");

    }

    @Override
    public ApiResponseAddons getBYDateRange(Date startDate, Date endDate) {

        List<InformationAddons> informationAddons=addonsRespository.findByCreatedAtBetween(startDate,endDate)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationAddons, "Data fetched successfully");
    }

    private InformationAddons mapToInfo(Addons addons)
    {
        return mapper.map(addons, InformationAddons.class);
    }

    private Addons findByIdOrThrow(Long addonsId)
    {
        return addonsRespository.findById(addonsId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.ADDON, "Addon not found"));
    }


    private ApiResponseAddons buildResponse(int status, List<InformationAddons> data, String message)
    {
        return new ApiResponseAddons(status,new AddonsData(data==null ? Collections.emptyList():data), message);
    }
}

package com.adz.adzimpression.service.kibanacampaigndomain;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Campaign;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.kibanacampaigndomain.*;
import com.adz.adzimpression.repository.CampaignRepository;
import com.adz.adzimpression.repository.KibanaCampaignDomainRepository;
import com.adz.adzimpression.security.service.SecurityRoleHelper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;


@Service
@RequiredArgsConstructor
public class KibanaCampaignDomainServiceImpl implements KibanaCampaignDomainService {

    private final KibanaCampaignDomainRepository kibanaCampaignDomainRepository;
    private final SecurityRoleHelper roleHelper;
    private final CampaignRepository campaignRepository;

    private ApiResponseKibanaCampaignDomain buildResponse(Integer status, Page<InformationKibanaCampaignDomain> data,String message)
    {
        Pagination pagination=new Pagination(data.getTotalElements(), data.getTotalPages(),data.getNumber(),data.getSize());
        return new ApiResponseKibanaCampaignDomain(status, new KibanaCampaignDomainData(data.getContent(),pagination), message);
    }

    @Override

    @Cacheable(
            value = "KibanaCampaignDomain",
            key = "#p1.getHeader('userId')+ '-' +#p0.campaignId+ '-' + #p0.startDate+ '-' +#p0.endDate+ '-' +#p2+ '-' +#p3"
    )
    public ApiResponseKibanaCampaignDomain getAllKibanaCampaignDomain(ApiRequestKibanaCampaignDomain request, HttpServletRequest header_request,int page, int size) {

        Campaign campaign=findByIdOrThrow(request.getCampaignId());
        Pageable pageable = PageRequest.of(page, size);

        if(roleHelper.isSuperAdmin()){
            if(request.getStartDate()!=null && request.getEndDate()!=null)
            {
                Page<InformationKibanaCampaignDomain> informationKibanaCampaignDomains=kibanaCampaignDomainRepository.findAllDataWithDateRange(request.getCampaignId(), request.getStartDate(), request.getEndDate(),pageable);
                return buildResponse(200, informationKibanaCampaignDomains, "kibana campaign domain data with date range retrieved successfully");
            }
            else
            {
                Page<InformationKibanaCampaignDomain> informationKibanaCampaignDomains=kibanaCampaignDomainRepository.findAllData(request.getCampaignId(),pageable);
                return buildResponse(200, informationKibanaCampaignDomains, "kibana campaign domain data retrieved successfully");
            }
        }

        else if(roleHelper.isAgency()){
            if(roleHelper.validateAccess(campaign.getAgencyId(),Long.valueOf(header_request.getHeader("userId"))))
            {

                if(request.getStartDate()!=null && request.getEndDate()!=null)
                {
                    Page<InformationKibanaCampaignDomain> informationKibanaCampaignDomains=kibanaCampaignDomainRepository.findAllDataWithDateRange(request.getCampaignId(), request.getStartDate(), request.getEndDate(),pageable);
                    return buildResponse(200, informationKibanaCampaignDomains, "kibana campaign domain data with date range retrieved successfully");
                }
                else
                {
                    Page<InformationKibanaCampaignDomain> informationKibanaCampaignDomains=kibanaCampaignDomainRepository.findAllData(request.getCampaignId(),pageable);
                    return buildResponse(200, informationKibanaCampaignDomains, "kibana campaign domain data retrieved successfully");
                }
            }
                throw new AccessDeniedException("Access denied");
        }

        else if (roleHelper.isAdvertiser()) {

            if(roleHelper.validateAccess(campaign.getAdvertiserId(),Long.valueOf(header_request.getHeader("userId"))))
            {
                if(request.getStartDate()!=null && request.getEndDate()!=null)
                {
                    Page<InformationKibanaCampaignDomain> informationKibanaCampaignDomains=kibanaCampaignDomainRepository.findAllDataWithDateRange(request.getCampaignId(), request.getStartDate(), request.getEndDate(),pageable);
                    return buildResponse(200, informationKibanaCampaignDomains, "kibana campaign domain data with date range retrieved successfully");
                }
                else
                {
                    Page<InformationKibanaCampaignDomain> informationKibanaCampaignDomains=kibanaCampaignDomainRepository.findAllData(request.getCampaignId(),pageable);
                    return buildResponse(200, informationKibanaCampaignDomains, "kibana campaign domain data retrieved successfully");
                }
            }
            throw new AccessDeniedException("Access denied");
        }

        else{

                if(header_request.getHeader("advertiserId") != null)
                {
                    if(roleHelper.validateAccess(campaign.getUserId(),Long.valueOf(header_request.getHeader("userId"))))
                    {
                        if(request.getStartDate()!=null && request.getEndDate()!=null)
                        {
                            Page<InformationKibanaCampaignDomain> informationKibanaCampaignDomains=kibanaCampaignDomainRepository.findAllDataWithDateRange(request.getCampaignId(), request.getStartDate(), request.getEndDate(),pageable);
                            return buildResponse(200, informationKibanaCampaignDomains, "kibana campaign domain data with date range retrieved successfully");
                        }
                        else
                        {
                            Page<InformationKibanaCampaignDomain> informationKibanaCampaignDomains=kibanaCampaignDomainRepository.findAllData(request.getCampaignId(),pageable);
                            return buildResponse(200, informationKibanaCampaignDomains, "kibana campaign domain data retrieved successfully");
                        }
                    }
                    else if (roleHelper.validateAccess(campaign.getAdvertiserId(),Long.valueOf(header_request.getHeader("advertiserId"))))
                    {
                        if(request.getStartDate()!=null && request.getEndDate()!=null)
                        {
                            Page<InformationKibanaCampaignDomain> informationKibanaCampaignDomains=kibanaCampaignDomainRepository.findAllDataWithDateRange(request.getCampaignId(), request.getStartDate(), request.getEndDate(),pageable);
                            return buildResponse(200, informationKibanaCampaignDomains, "kibana campaign domain data with date range retrieved successfully");
                        }
                        else
                        {
                            Page<InformationKibanaCampaignDomain> informationKibanaCampaignDomains=kibanaCampaignDomainRepository.findAllData(request.getCampaignId(),pageable);
                            return buildResponse(200, informationKibanaCampaignDomains, "kibana campaign domain data retrieved successfully");
                        }
                    }
                    throw new AccessDeniedException("Access denied");
                }

               else{
                    if(roleHelper.validateAccess(campaign.getUserId(),Long.valueOf(header_request.getHeader("userId"))))
                    {
                        if(request.getStartDate()!=null && request.getEndDate()!=null)
                        {
                            Page<InformationKibanaCampaignDomain> informationKibanaCampaignDomains=kibanaCampaignDomainRepository.findAllDataWithDateRange(request.getCampaignId(), request.getStartDate(), request.getEndDate(),pageable);
                            return buildResponse(200, informationKibanaCampaignDomains, "kibana campaign domain data with date range retrieved successfully");
                        }
                        else
                        {
                            Page<InformationKibanaCampaignDomain> informationKibanaCampaignDomains=kibanaCampaignDomainRepository.findAllData(request.getCampaignId(),pageable);
                            return buildResponse(200, informationKibanaCampaignDomains, "kibana campaign domain data retrieved successfully");
                        }
                    }
                    else if (roleHelper.validateAccess(campaign.getAgencyId(),Long.valueOf(header_request.getHeader("agencyId"))))
                    {
                        if(request.getStartDate()!=null && request.getEndDate()!=null)
                        {
                            Page<InformationKibanaCampaignDomain> informationKibanaCampaignDomains=kibanaCampaignDomainRepository.findAllDataWithDateRange(request.getCampaignId(), request.getStartDate(), request.getEndDate(),pageable);
                            return buildResponse(200, informationKibanaCampaignDomains, "kibana campaign domain data with date range retrieved successfully");
                        }
                        else
                        {
                            Page<InformationKibanaCampaignDomain> informationKibanaCampaignDomains=kibanaCampaignDomainRepository.findAllData(request.getCampaignId(),pageable);
                            return buildResponse(200, informationKibanaCampaignDomains, "kibana campaign domain data retrieved successfully");
                        }
                    }
                    else
                    {
                        throw new AccessDeniedException("Access denied");
                    }


            }
        }


    }

    private Campaign findByIdOrThrow(Long id)
    {
        return campaignRepository.findById(id).orElseThrow(()->new ResourceNotFoundException(404, ResourceType.CAMPAIGN,"campaign  not found"));
    }
}

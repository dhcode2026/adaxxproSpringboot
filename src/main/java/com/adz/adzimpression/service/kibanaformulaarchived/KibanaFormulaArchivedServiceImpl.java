package com.adz.adzimpression.service.kibanaformulaarchived;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.*;
import com.adz.adzimpression.payload.kibanaformula.*;
import com.adz.adzimpression.repository.*;
import com.adz.adzimpression.security.service.SecurityRoleHelper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@RequiredArgsConstructor
public class KibanaFormulaArchivedServiceImpl implements KibanaFormulaArchivedService {

    private final KibanaFormulaArchiveRepository kibanaFormulaArchiveRepository;
    private final KibanaFormulaHourlyFilterRepository kibanaFormulaHourlyFilterRepository;
    public final ModelMapper mapper;
    private final  SecurityRoleHelper roleHelper;
    private final  CampaignRepository campaignRepository;

        private ApiResponseKibanaFormulaArchived buildResponse(int status, List<InformationKibanaFormulaArchived> data, String message)
        {
            return new ApiResponseKibanaFormulaArchived(status,new KibanaFormulaArchivedData(data==null? Collections.emptyList():data),message);
        }

        private InformationKibanaFormulaArchived mapToInfo(KibanaFormulaArchive kibanaFormulaArchive)
        {
            return mapper.map(kibanaFormulaArchive, InformationKibanaFormulaArchived.class);
    }

    @Override
    @Cacheable(
            value = "KibanaFormulaArchived",
            key ="'all'"
    )
    public ApiResponseKibanaFormulaArchived getAllKibanaFormula() {

        List<InformationKibanaFormulaArchived> informationKibanaFormulaArchiveds =kibanaFormulaArchiveRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200, informationKibanaFormulaArchiveds,"kibanaFormula data fetched successfully");
    }

    @Override
    public Page<SummaryDailyDTO> getKibanaFormulaArchivedFilter(ApiRequestKibanaFormulaArchived request, int page, int size) {

        System.out.println("page = " + page);
        System.out.println("size = " + size);
        Pageable pageable = PageRequest.of(page, size);

        List<String> allowedRoles = List.of("ROLE_SUPER_ADMIN", "ROLE_MASTER_ADMIN");
        List<String> roles = request.getUserRole();
        boolean hasAccess = roles.stream().anyMatch(allowedRoles::contains);
        if(hasAccess && request.getBrandId()!=null && request.getBrandId().isEmpty()) {

            if(request.getStartDate()!=null && request.getEndDate()!=null) {
                return kibanaFormulaArchiveRepository.findBrandSummaryByDate(request.getStartDate(), request.getEndDate(), pageable);
            }
            return kibanaFormulaArchiveRepository.findBrandSummary(pageable);
        }
        else if(hasAccess && request.getBrandId()!=null && !request.getBrandId().isEmpty() && request.getGroupId().isEmpty() && request.getCampaignId().isEmpty())
        {

            if(request.getStartDate()!=null && request.getEndDate()!=null)
            {
                return kibanaFormulaArchiveRepository.findBrandSummaryByBrandByDate(request.getBrandId(), request.getStartDate(), request.getEndDate(),pageable);
            }

            return kibanaFormulaArchiveRepository.findBrandSummaryByBrand(request.getBrandId(),pageable);
        }
        else if(hasAccess && request.getBrandId()!=null && !request.getBrandId().isEmpty() && !request.getGroupId().isEmpty() && request.getCampaignId().isEmpty())
        {
            if(request.getStartDate()!=null && request.getEndDate()!=null)
            {
                return kibanaFormulaArchiveRepository.findBrandSummaryByGroupByDate(request.getGroupId(), request.getStartDate(), request.getEndDate(),pageable);
            }
            return kibanaFormulaArchiveRepository.findBrandSummaryByGroup(request.getGroupId(),pageable);
        }
        else if(hasAccess && request.getBrandId()!=null && !request.getBrandId().isEmpty() && !request.getGroupId().isEmpty() && !request.getCampaignId().isEmpty())
        {

            if(request.getStartDate()!=null && request.getEndDate()!=null)
            {
                return kibanaFormulaArchiveRepository.findBrandSummaryByCampaignByDate(request.getCampaignId(), request.getStartDate(), request.getEndDate(),pageable);
            }
            return kibanaFormulaArchiveRepository.findBrandSummaryByCampaign(request.getCampaignId(),pageable);
        }
        else {
            if(request.getBrandId()!=null && request.getBrandId().isEmpty()) {

                if(request.getStartDate()!=null && request.getEndDate()!=null)
                {
                    return kibanaFormulaArchiveRepository.findBrandSummaryByUserByDate(request.getUserId(), request.getStartDate(), request.getEndDate(),pageable);
                }
                return kibanaFormulaArchiveRepository.findBrandSummaryByUser(request.getUserId(),pageable);
            }

            else if(request.getGroupId()!=null && !request.getGroupId().isEmpty() && request.getCampaignId().isEmpty()) {

                if(request.getStartDate()!=null && request.getEndDate()!=null)
                {
                    return kibanaFormulaArchiveRepository.findBrandSummaryByGroupByDate(request.getGroupId(), request.getStartDate(), request.getEndDate(),pageable);
                }
                return kibanaFormulaArchiveRepository.findBrandSummaryByGroup(request.getGroupId(),pageable);
            }
            else if(request.getCampaignId()!=null && !request.getCampaignId().isEmpty() ) {

                if(request.getStartDate()!=null && request.getEndDate()!=null)
                {
                    return kibanaFormulaArchiveRepository.findBrandSummaryByCampaignByDate(request.getCampaignId(), request.getStartDate(), request.getEndDate(),pageable);
                }
                return kibanaFormulaArchiveRepository.findBrandSummaryByCampaign(request.getCampaignId(),pageable);
            }
            else {

                if(request.getStartDate()!=null && request.getEndDate()!=null)
                {
                    return kibanaFormulaArchiveRepository.findBrandSummaryByBrandByDate(request.getBrandId(), request.getStartDate(), request.getEndDate(),pageable);
                }
                return kibanaFormulaArchiveRepository.findBrandSummaryByBrand(request.getBrandId(),pageable);
            }
        }
    }



    @Override
    public Page<SummaryDailyDTO> getKibanaFormulaArchivedFilterDetails(ApiRequestKibanaFormulaArchived request, HttpServletRequest header_request,int page, int size) {

        Campaign campaign=findByIdOrThrow( request.getCampaignId().get(0));

        Pageable pageable = PageRequest.of(page, size);


        if(roleHelper.isSuperAdmin()){
            if(request.getCampaignId()!=null && !request.getCampaignId().isEmpty() ) {

                if(request.getStartDate()!=null && request.getEndDate()!=null)
                {
                    return kibanaFormulaArchiveRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(), request.getStartDate(), request.getEndDate(),pageable);
                }
                return kibanaFormulaArchiveRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId(),pageable);
            }

            throw new AccessDeniedException("Access denied");
        }

        else if(roleHelper.isAgency()){
            if(roleHelper.validateAccess(campaign.getAgencyId(),Long.valueOf(header_request.getHeader("userId"))))
            {
                if(request.getCampaignId()!=null && !request.getCampaignId().isEmpty() ) {

                    if(request.getStartDate()!=null && request.getEndDate()!=null)
                    {
                        return kibanaFormulaArchiveRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(), request.getStartDate(), request.getEndDate(),pageable);
                    }
                    return kibanaFormulaArchiveRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId(),pageable);
                }

                throw new AccessDeniedException("Access denied");
            }
        }

        else if (roleHelper.isAdvertiser()) {

            if (roleHelper.validateAccess(campaign.getAdvertiserId(), Long.valueOf(header_request.getHeader("userId")))) {
                if(request.getCampaignId()!=null && !request.getCampaignId().isEmpty() ) {

                    if(request.getStartDate()!=null && request.getEndDate()!=null)
                    {
                        return kibanaFormulaArchiveRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(), request.getStartDate(), request.getEndDate(),pageable);
                    }
                    return kibanaFormulaArchiveRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId(),pageable);
                }

                throw new AccessDeniedException("Access denied");
            }
        }

        else {

            if (header_request.getHeader("advertiserId") != null) {
                if (roleHelper.validateAccess(campaign.getUserId(), Long.valueOf(header_request.getHeader("userId")))) {
                    if(request.getCampaignId()!=null && !request.getCampaignId().isEmpty() ) {

                        if(request.getStartDate()!=null && request.getEndDate()!=null)
                        {
                            return kibanaFormulaArchiveRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(), request.getStartDate(), request.getEndDate(),pageable);
                        }
                        return kibanaFormulaArchiveRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId(),pageable);
                    }

                    throw new AccessDeniedException("Access denied");
                }
                else if (roleHelper.validateAccess(campaign.getAdvertiserId(),Long.valueOf(header_request.getHeader("advertiserId"))))
                {
                    if(request.getCampaignId()!=null && !request.getCampaignId().isEmpty() ) {

                        if(request.getStartDate()!=null && request.getEndDate()!=null)
                        {
                            return kibanaFormulaArchiveRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(), request.getStartDate(), request.getEndDate(),pageable);
                        }
                        return kibanaFormulaArchiveRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId(),pageable);
                    }

                    throw new AccessDeniedException("Access denied");
                }

            }
            else {
                if(roleHelper.validateAccess(campaign.getUserId(),Long.valueOf(header_request.getHeader("userId"))))
                {
                    if(request.getCampaignId()!=null && !request.getCampaignId().isEmpty() ) {

                        if(request.getStartDate()!=null && request.getEndDate()!=null)
                        {
                            return kibanaFormulaArchiveRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(), request.getStartDate(), request.getEndDate(),pageable);
                        }
                        return kibanaFormulaArchiveRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId(),pageable);
                    }

                    throw new AccessDeniedException("Access denied");
                }
                else if (roleHelper.validateAccess(campaign.getAgencyId(),Long.valueOf(header_request.getHeader("agencyId"))))
                {
                    if(request.getCampaignId()!=null && !request.getCampaignId().isEmpty() ) {

                        if(request.getStartDate()!=null && request.getEndDate()!=null)
                        {
                            return kibanaFormulaArchiveRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(), request.getStartDate(), request.getEndDate(),pageable);
                        }
                        return kibanaFormulaArchiveRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId(),pageable);
                    }
                    return new PageImpl<>(Collections.emptyList(), pageable, 0);
                }
                else
                {
                    throw new AccessDeniedException("Access denied");
                }
            }

        }

        return new PageImpl<>(Collections.emptyList(), pageable, 0);
    }

    @Override
    public List<SummaryHourlyDTO> getKibanaFormulaHourlyFilter(ApiRequestKibanaFormulaArchived request,HttpServletRequest header_request) {


        Campaign campaign = findByIdOrThrow(request.getCampaignId().get(0));

        if (roleHelper.isSuperAdmin()) {

                if (request.getStartDate() != null && request.getEndDate() != null) {
                    return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(), request.getStartDate(), request.getEndDate());
                } else {
                    return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId());
                }


        }

        else if (roleHelper.isAgency()) {

            if (roleHelper.validateAccess(campaign.getAgencyId(), Long.valueOf(header_request.getHeader("userId")))) {


                    if (request.getStartDate() != null && request.getEndDate() != null) {
                        return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(), request.getStartDate(), request.getEndDate());
                    } else {

                        return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId());
                    }



            }
            else if (roleHelper.isAdvertiser()) {

                if (roleHelper.validateAccess(campaign.getAdvertiserId(), Long.valueOf(header_request.getHeader("userId")))) {
                    if (request.getCampaignId() != null && !request.getCampaignId().isEmpty()) {

                        if (request.getStartDate() != null && request.getEndDate() != null) {
                            return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(), request.getStartDate(), request.getEndDate());
                        } else {

                            return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId());
                        }
                    }

                }
            } else {

                if (header_request.getHeader("advertiserId") != null) {
                    if (roleHelper.validateAccess(campaign.getUserId(), Long.valueOf(header_request.getHeader("userId")))) {
                        if (request.getStartDate() != null && request.getEndDate() != null) {
                            return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(), request.getStartDate(), request.getEndDate());
                        } else {

                            return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId());
                        }

                  }
                    else if (roleHelper.validateAccess(campaign.getAdvertiserId(), Long.valueOf(header_request.getHeader("advertiserId")))) {
                        if (request.getStartDate() != null && request.getEndDate() != null) {
                            return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(), request.getStartDate(), request.getEndDate());
                        } else {

                            return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId());
                        }

                    }

                } else {
                    if (roleHelper.validateAccess(campaign.getUserId(), Long.valueOf(header_request.getHeader("userId")))) {
                        if (request.getStartDate() != null && request.getEndDate() != null) {
                            return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(), request.getStartDate(), request.getEndDate());
                        } else {

                            return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId());
                        }

                    } else if (roleHelper.validateAccess(campaign.getAgencyId(), Long.valueOf(header_request.getHeader("agencyId")))) {
                        if (request.getStartDate() != null && request.getEndDate() != null) {
                            return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(), request.getStartDate(), request.getEndDate());
                        } else {

                            return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId());
                        }

                    } else {
                        throw new AccessDeniedException("Access denied");
                    }
                }


            }

            if(request.getStartDate()!=null && request.getEndDate()!=null)
            {
                return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(),request.getStartDate(),request.getEndDate());
            }
            else {

                return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId());
            }
        }

        else if (roleHelper.isAdvertiser()) {

            if (roleHelper.validateAccess(campaign.getAdvertiserId(), Long.valueOf(header_request.getHeader("userId")))) {

                if (request.getStartDate() != null && request.getEndDate() != null) {
                    return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(), request.getStartDate(), request.getEndDate());
                } else {

                    return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId());
                }
            }
        }

        else {

            if (header_request.getHeader("advertiserId") != null) {
                if(roleHelper.validateAccess(campaign.getUserId(),Long.valueOf(header_request.getHeader("userId"))))
                {
                    if(request.getStartDate()!=null && request.getEndDate()!=null)
                    {
                        return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(),request.getStartDate(),request.getEndDate());
                    }
                    else {

                        return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId());
                    }
                }
                else if (roleHelper.validateAccess(campaign.getAdvertiserId(),Long.valueOf(header_request.getHeader("advertiserId"))))
                {
                    if(request.getStartDate()!=null && request.getEndDate()!=null)
                    {
                        return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(),request.getStartDate(),request.getEndDate());
                    }
                    else {

                        return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId());
                    }
                }

            }
            else{
                if(roleHelper.validateAccess(campaign.getUserId(),Long.valueOf(header_request.getHeader("userId"))))
                {
                    if(request.getStartDate()!=null && request.getEndDate()!=null)
                    {
                        return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(),request.getStartDate(),request.getEndDate());
                    }
                    else {

                        return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId());
                    }
                }
                else if (roleHelper.validateAccess(campaign.getAgencyId(),Long.valueOf(header_request.getHeader("agencyId"))))
                {
                    if(request.getStartDate()!=null && request.getEndDate()!=null)
                    {
                        return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDateByDetails(request.getCampaignId(),request.getStartDate(),request.getEndDate());
                    }
                    else {

                        return kibanaFormulaHourlyFilterRepository.findBrandSummaryByCampaignByDetails(request.getCampaignId());
                    }
                }
                else
                {
                    throw new AccessDeniedException("Access denied");
                }
            }
        }


      return List.of();

    }
    private Campaign findByIdOrThrow(Long id)
    {
        return campaignRepository.findById(id).orElseThrow(()->new ResourceNotFoundException(404, ResourceType.CAMPAIGN,"campaign  not found"));
    }
    }







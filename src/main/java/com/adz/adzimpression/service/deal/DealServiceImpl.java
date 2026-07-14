package com.adz.adzimpression.service.deal;

import com.adz.adzimpression.exception.ResourceAlreadyExistsException;
import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Categories;
import com.adz.adzimpression.model.Deal;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.deal.ApiRequestDeal;
import com.adz.adzimpression.payload.deal.ApiResponseDeal;
import com.adz.adzimpression.payload.deal.DealData;
import com.adz.adzimpression.payload.deal.InformationDeal;
import com.adz.adzimpression.repository.DealRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class DealServiceImpl implements DealService {

    private final DealRepository dealRepository;
    private final ModelMapper mapper;
    private  final AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseDeal getAllDeal() {

        List<InformationDeal> informationDeals=dealRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationDeals,"deal fetched successfully");

    }

    @Override
    public ApiResponseDeal createDeal(ApiRequestDeal apiRequestDeal, HttpServletRequest header) {

        boolean DealTypeIdExist=dealRepository.existsByDealTypeId(apiRequestDeal.getDealTypeId());

        if(DealTypeIdExist){
            throw new ResourceAlreadyExistsException(409,"Deal Type Already Exists");
        }
        Deal deal=new Deal();
        deal.setExchange(apiRequestDeal.getExchange());
        deal.setExchangeId(apiRequestDeal.getExchangeId());
        deal.setDealTypeId(apiRequestDeal.getDealTypeId());
        deal.setCommitmentType(apiRequestDeal.getCommitmentType());
        deal.setDealName(apiRequestDeal.getDealName());
        deal.setDescription(apiRequestDeal.getDescription());
        deal.setAdditionalNotes(apiRequestDeal.getAdditionalNotes());
        deal.setAdvertiserDomains(apiRequestDeal.getAdvertiserDomains());
        deal.setPublisher(apiRequestDeal.getPublisher());
        deal.setStartDate(apiRequestDeal.getStartDate());
        deal.setEndDate(apiRequestDeal.getEndDate());
        deal.setPriceType(apiRequestDeal.getPriceType());
        deal.setPrice(apiRequestDeal.getPrice());
        deal.setImpressions(apiRequestDeal.getImpressions());
        deal.setMediaCost(apiRequestDeal.getMediaCost());
        deal.setCountries(apiRequestDeal.getCountries());
        deal.setDeviceTypes(apiRequestDeal.getDeviceTypes());
        deal.setInventoryTypes(apiRequestDeal.getInventoryTypes());
        deal.setFormats(apiRequestDeal.getFormats());


        Set<Categories> categories=apiRequestDeal.getCategories();

        if(categories!=null && !categories.isEmpty())
        {
            Set<Categories> categoriesList=categories.stream()
                    .map(req->{
                        Categories categories1=mapToCategories(req);
                        categories1.setDeal(deal);

                        return categories1;

                    }).collect(Collectors.toSet());

            deal.setCategories(categoriesList);
        }


        Deal savedDeal=dealRepository.save(deal);
        auditLogService.auditlogsave("Deal",savedDeal.getDealId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestDeal);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedDeal)),"deal created successfully");
    }

    @Override
    public ApiResponseDeal getDealById(Long dealId) {

        Deal deal=findByIdOrThrow(dealId);
        return buildResponse(200,Collections.singletonList(mapToInfo(deal)),"deal fetched successfully");
    }

    @Override
    public ApiResponseDeal updateDealById(Long dealId, ApiRequestDeal apiRequestDeal,HttpServletRequest header) {

        Deal deal=findByIdOrThrow(dealId);

        deal.setExchange(apiRequestDeal.getExchange());
        deal.setCommitmentType(apiRequestDeal.getCommitmentType());
        deal.setDealName(apiRequestDeal.getDealName());
        deal.setDescription(apiRequestDeal.getDescription());
        deal.setAdditionalNotes(apiRequestDeal.getAdditionalNotes());
        deal.setAdvertiserDomains(apiRequestDeal.getAdvertiserDomains());
        deal.setPublisher(apiRequestDeal.getPublisher());
        deal.setStartDate(apiRequestDeal.getStartDate());
        deal.setEndDate(apiRequestDeal.getEndDate());
        deal.setPriceType(apiRequestDeal.getPriceType());
        deal.setPrice(apiRequestDeal.getPrice());
        deal.setImpressions(apiRequestDeal.getImpressions());
        deal.setMediaCost(apiRequestDeal.getMediaCost());
        deal.setCountries(apiRequestDeal.getCountries());
        deal.setDeviceTypes(apiRequestDeal.getDeviceTypes());
        deal.setInventoryTypes(apiRequestDeal.getInventoryTypes());
        deal.setFormats(apiRequestDeal.getFormats());

        Set<Categories> categories=apiRequestDeal.getCategories();

        if(categories!=null && !categories.isEmpty())
        {
            deal.getCategories().clear();

            Set<Categories> updatedCategories = categories.stream()
                    .map(req -> {
                        Categories category = mapToCategories(req);
                        category.setDeal(deal);
                        return category;
                    })
                    .collect(Collectors.toSet());

            deal.getCategories().addAll(updatedCategories);

        }




        Deal updatedDeal=dealRepository.save(deal);
        auditLogService.auditlogsave("Deal",dealId, Long.valueOf(header.getHeader("userId")),"Updated",apiRequestDeal);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedDeal)),"deal updated successfully");
    }

    private Categories mapToCategories(Categories req) {

        Categories categories=new Categories();
        categories.setName(req.getName());
        categories.setDescendantsCount(req.getDescendantsCount());
        return categories;
    }

    @Override
    public ApiResponseDeal deleteDealById(Long dealId,HttpServletRequest header) {

        Deal deal=findByIdOrThrow(dealId);
        dealRepository.delete(deal);
        auditLogService.auditlogsave("Deal",dealId, Long.valueOf(header.getHeader("userId")),"Deleted",dealId);

        return buildResponse(200,Collections.singletonList(mapToInfo(deal)),"deal deleted successfully");
    }

    private ApiResponseDeal buildResponse(int status, List<InformationDeal> data,String message)
    {
        return new ApiResponseDeal(status,new DealData(data==null? Collections.emptyList():data),message);
    }

    private InformationDeal mapToInfo(Deal deal)
    {
        return mapper.map(deal,InformationDeal.class);
    }

    private Deal findByIdOrThrow(Long dealId)
    {
        return dealRepository.findById(dealId).orElseThrow(()->new ResourceNotFoundException(404, ResourceType.DEAL,"deal not found"));
    }
}

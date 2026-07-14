package com.adz.adzimpression.service.primaryregion;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Country;
import com.adz.adzimpression.model.PrimaryRegion;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.addons.AddonsData;
import com.adz.adzimpression.payload.primaryregion.ApiRequestPrimaryRegion;
import com.adz.adzimpression.payload.primaryregion.ApiResponsePrimaryRegion;
import com.adz.adzimpression.payload.primaryregion.InformationPrimaryRegion;
import com.adz.adzimpression.payload.primaryregion.PrimaryRegionData;
import com.adz.adzimpression.repository.CountryRepository;
import com.adz.adzimpression.repository.PrimaryRegionRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PrimaryRegionServiceImpl implements PrimaryRegionService {

    private final ModelMapper mapper;
    private final PrimaryRegionRepository primaryRegionRepository;
    private final CountryRepository countryRepository;
    private final AuditLogServiceImpl auditLogService;

    @Override
    @Cacheable(value = "PrimaryRegion",key = "'ALL'")
    public ApiResponsePrimaryRegion getAllPrimaryRegion() {
        List<InformationPrimaryRegion> informationPrimaryRegions=primaryRegionRepository.findAll()
                .stream().map(this::mapToInfo).sorted(Comparator.comparing(InformationPrimaryRegion::getName))
                .toList();
        return buildResponse(200,informationPrimaryRegions,"Primary regions retrieved successfully.");
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "PrimaryRegion",allEntries = true),
            @CacheEvict(value = "country",allEntries = true)
    })
    @Transactional
    public ApiResponsePrimaryRegion createPrimaryRegion(Long countryId, ApiRequestPrimaryRegion apiRequestPrimaryRegion, HttpServletRequest header) {

        Country country=countryRepository.findById(countryId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.COUNTRY,"Country not found"));

        PrimaryRegion primaryRegion=mapper.map(apiRequestPrimaryRegion, PrimaryRegion.class);
        primaryRegion.setCountry(country);
        PrimaryRegion savedPrimaryRegion=primaryRegionRepository.save(primaryRegion);
        auditLogService.auditlogsave("primaryregion",savedPrimaryRegion.getId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestPrimaryRegion);
        return buildResponse(201, Collections.singletonList(mapToInfo(savedPrimaryRegion)),"Primary region created successfully.");
    }

    @Override
    public ApiResponsePrimaryRegion getAllPrimaryRegionByCountryId(Long countryId) {

        Country country=countryRepository.findById(countryId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.COUNTRY,"Country not found"));

        List<InformationPrimaryRegion> informationPrimaryRegions=primaryRegionRepository.findByCountryId(countryId);

        return buildResponse(200,informationPrimaryRegions,"Primary regions for the specified country retrieved successfully");
    }

    private ApiResponsePrimaryRegion buildResponse(int statusCode, List<InformationPrimaryRegion> data, String message) {
        return new ApiResponsePrimaryRegion(statusCode, new PrimaryRegionData(data==null? List.of():data), message);
    }

    private InformationPrimaryRegion mapToInfo(PrimaryRegion primaryRegion) {
        return mapper.map(primaryRegion, InformationPrimaryRegion.class);
    }
}

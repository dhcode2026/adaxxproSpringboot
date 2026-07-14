package com.adz.adzimpression.service.city;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.City;
import com.adz.adzimpression.model.PrimaryRegion;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.city.ApiRequestCity;
import com.adz.adzimpression.payload.city.ApiResponseCity;
import com.adz.adzimpression.payload.city.CityData;
import com.adz.adzimpression.payload.city.InformationCity;
import com.adz.adzimpression.payload.primaryregion.InformationPrimaryRegion;
import com.adz.adzimpression.repository.CityRepository;
import com.adz.adzimpression.repository.PrimaryRegionRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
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
@AllArgsConstructor
public class CityServiceImpl implements CityService {


    private  ModelMapper mapper;
    private  CityRepository cityRepository;
    private  PrimaryRegionRepository primaryRegionRepository;
    private  AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseCity getAllCity() {

        List<InformationCity> informationCities=cityRepository.findAll()
                .stream().map(this::mapToInfo)
                .sorted(Comparator.comparing(InformationCity::getName))
                .toList();
        return buildResponse(200,informationCities,"All cities fetched successfully.");
    }

    @Override
    public ApiResponseCity createCity(Long primaryRegionId,ApiRequestCity apiRequestCity, HttpServletRequest header) {

        City city=mapper.map(apiRequestCity,City.class);

            PrimaryRegion primaryRegion=primaryRegionRepository.findById(primaryRegionId)
                    .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.PRIMARY_REGION,"Primary region not found"));

            city.setPrimaryRegion(primaryRegion);
            City savedCity=cityRepository.save(city);
        auditLogService.auditlogsave("City",savedCity.getCityId(), Long.valueOf(header.getHeader("userId")),"Creted",apiRequestCity);

        return buildResponse(201, Collections.singletonList(mapToInfo(savedCity)),"City created successfully.");
        }

    @Override
    public ApiResponseCity getAllCityByStateId(Long stateId) {

        PrimaryRegion primaryRegion=primaryRegionRepository.findById(stateId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.PRIMARY_REGION,"Primary region not found"));
        List<InformationCity> informationCities=cityRepository.findByStateId(stateId);

        return buildResponse(200,informationCities,"All cities fetched successfully.");
    }


    private InformationCity mapToInfo(City city) {
        return mapper.map(city, InformationCity.class);
    }

    private ApiResponseCity buildResponse(int statusCode,List<InformationCity> data, String message) {
        return new ApiResponseCity(statusCode, new CityData(data==null? List.of():data), message);
    }
    }

package com.adz.adzimpression.service.country;

import com.adz.adzimpression.model.Country;
import com.adz.adzimpression.payload.country.*;
import com.adz.adzimpression.repository.CountryRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryService {

    private  final ModelMapper mapper;
    private final CountryRepository countryRepository;
    private final AuditLogServiceImpl auditLogService;

    @Override
    @Cacheable(value = "country",key="'ALL'")
    public ApiResponseCountry getAllCountry() {
        List<InformationCountry> informationCountries=countryRepository.findAllData();

        return buildResponse(200,informationCountries,"Countries retrieved successfully.");
    }

    @Override
    @CacheEvict(value = "country",allEntries = true)
    @Transactional
    public ApiResponseCountry createCountry(ApiRequestCountry apiRequestCountry, HttpServletRequest header) {

        Country savedCountry=countryRepository.save(mapper.map(apiRequestCountry,Country.class));
        auditLogService.auditlogsave("Country",savedCountry.getId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestCountry);

        return buildResponse(201,Collections.singletonList(mapToInfo(savedCountry)),"Country created successfully.");

    }

    @Override
    public List<ApiResponseCountryFilter> getCountryStateAndCity(ApiRequestCountryFilter requestCountryFilter) {

        return countryRepository.findCountryStateAndCity(requestCountryFilter.getName());
    }

    private ApiResponseCountry buildResponse(int statusCode,List<InformationCountry> data, String message) {
        return new ApiResponseCountry(statusCode, new CountryData(data==null? Collections.emptyList():data), message);
    }

    private InformationCountry mapToInfo(Country country) {
        return mapper.map(country, InformationCountry.class);
    }
}

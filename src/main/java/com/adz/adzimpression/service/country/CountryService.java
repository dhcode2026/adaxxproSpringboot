package com.adz.adzimpression.service.country;

import com.adz.adzimpression.payload.country.ApiRequestCountry;
import com.adz.adzimpression.payload.country.ApiRequestCountryFilter;
import com.adz.adzimpression.payload.country.ApiResponseCountry;
import com.adz.adzimpression.payload.country.ApiResponseCountryFilter;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

public interface CountryService {
    ApiResponseCountry getAllCountry();

    ApiResponseCountry createCountry(ApiRequestCountry apiRequestCountry, HttpServletRequest header);

    List<ApiResponseCountryFilter> getCountryStateAndCity(ApiRequestCountryFilter requestCountryFilter);
}

package com.adz.adzimpression.service.city;

import com.adz.adzimpression.payload.city.ApiRequestCity;
import com.adz.adzimpression.payload.city.ApiResponseCity;
import jakarta.servlet.http.HttpServletRequest;

public interface CityService {
    ApiResponseCity getAllCity();

    ApiResponseCity createCity(Long primaryRegionId,ApiRequestCity apiRequestCity, HttpServletRequest header);

    ApiResponseCity getAllCityByStateId(Long stateId);
}

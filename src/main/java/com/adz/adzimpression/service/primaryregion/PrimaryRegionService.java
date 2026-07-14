package com.adz.adzimpression.service.primaryregion;

import com.adz.adzimpression.payload.primaryregion.ApiRequestPrimaryRegion;
import com.adz.adzimpression.payload.primaryregion.ApiResponsePrimaryRegion;
import jakarta.servlet.http.HttpServletRequest;

public interface PrimaryRegionService {
    ApiResponsePrimaryRegion getAllPrimaryRegion();

    ApiResponsePrimaryRegion createPrimaryRegion(Long countryId, ApiRequestPrimaryRegion apiRequestPrimaryRegion, HttpServletRequest header);

    ApiResponsePrimaryRegion getAllPrimaryRegionByCountryId(Long countryId);
}

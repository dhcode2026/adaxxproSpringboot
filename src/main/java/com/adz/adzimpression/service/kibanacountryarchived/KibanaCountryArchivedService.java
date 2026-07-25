package com.adz.adzimpression.service.kibanacountryarchived;


import com.adz.adzimpression.payload.kibanacountryarchived.ApiRequestKibanaCountryArchived;
import com.adz.adzimpression.payload.kibanacountryarchived.ApiResponseKibanaCountryArchived;

public interface KibanaCountryArchivedService {


    ApiResponseKibanaCountryArchived getAllKibanaCountry(
            ApiRequestKibanaCountryArchived apiRequestKibanaCountryArchived,
            Integer page,
            Integer size);
}

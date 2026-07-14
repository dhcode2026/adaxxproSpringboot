package com.adz.adzimpression.repository;

import com.adz.adzimpression.payload.kibanacountryarchived.ApiRequestKibanaCountryArchived;

import java.util.List;

public interface KibanaCountryArchivedCustomRepo {
    List<Object[]> findAllDataWithFilter(ApiRequestKibanaCountryArchived request);
}

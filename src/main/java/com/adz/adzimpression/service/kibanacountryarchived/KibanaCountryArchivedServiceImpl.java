package com.adz.adzimpression.service.kibanacountryarchived;

import com.adz.adzimpression.model.KibanaCountryArchived;
import com.adz.adzimpression.payload.kibanacountryarchived.ApiRequestKibanaCountryArchived;
import com.adz.adzimpression.payload.kibanacountryarchived.ApiResponseKibanaCountryArchived;
import com.adz.adzimpression.payload.kibanacountryarchived.InformationKibanaCountryArchived;
import com.adz.adzimpression.payload.kibanacountryarchived.KibanaInformationData;
import com.adz.adzimpression.repository.KibanaCountrtArchivedRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.*;

@Service
@RequiredArgsConstructor
public class KibanaCountryArchivedServiceImpl implements KibanaCountryArchivedService {

     private final KibanaCountrtArchivedRepository kibanaCountrtArchivedRepository;

     private final ModelMapper modelMapper;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public ApiResponseKibanaCountryArchived getAllKibanaCountry(ApiRequestKibanaCountryArchived request) {

        if(request.getFilterType()){
            StringBuilder sql = new StringBuilder("SELECT DISTINCT  MAX(country) AS country," +
                    "    MAX(region) AS region,MAX(city) AS city, MAX(observedcpm)::text as observedCPM, MAX(adz_type) AS adzType, MAX(exchange) AS exchange ,count(exchange) as yesterdayAuction " +
                    "FROM publish_inventory  WHERE 1=1 ");
            List<String> adType = request.getAdType();
            List<String> deviceType = request.getDeviceType();
            List<String> exchange = request.getExchange();
            List<String> country = request.getCountry();
            List<String> regions = request.getRegion();
            List<String> format = request.getFormat();
            List<String> adSize = request.getAdSize();

            Map<String, Object> params = new HashMap<>();

            if (adType != null && !adType.isEmpty()) {
                sql.append(" AND adz_type IN :adType ");
                params.put("adType", adType);
            }

            if (deviceType != null && !deviceType.isEmpty()) {
                sql.append(" AND device_type IN :deviceType ");
                params.put("deviceType", deviceType);
            }

            if (exchange != null && !exchange.isEmpty()) {
                sql.append(" AND exchange IN :exchange ");
                params.put("exchange", exchange);
            }

            if (country != null && !country.isEmpty()) {
                sql.append(" AND country IN :country ");
                params.put("country", country);
            }

            if (regions != null && !regions.isEmpty()) {
                sql.append(" AND region IN :regions ");
                params.put("regions", regions);
            }


            if (format != null && !format.isEmpty()) {
                sql.append(" AND format IN :format ");
                params.put("format", format);
            }

            if (adSize != null && !adSize.isEmpty()) {
                sql.append(" AND ad_size = :adSize ");
                params.put("adSize", adSize);
            }

            sql.append(" GROUP BY country, region, city, adz_type, exchange, observedcpm ");

            Query query = entityManager.createNativeQuery(sql.toString(),InformationKibanaCountryArchived.class);

            // bind parameters dynamically
            params.forEach(query::setParameter);

            List<InformationKibanaCountryArchived> results = query.getResultList();
            return buildResponse(200, results, "Data retrieved successfully");
        }
        else{

            return buildResponse(200,kibanaCountrtArchivedRepository.findAllData(),"Data retrieved successfully");
        }

    }

    private InformationKibanaCountryArchived mapToInfo(KibanaCountryArchived  kibanaCountryArchived) {
        return modelMapper.map(kibanaCountryArchived, InformationKibanaCountryArchived.class);
    }

    private ApiResponseKibanaCountryArchived buildResponse(int status, List<InformationKibanaCountryArchived> data, String message)
    {
        return new ApiResponseKibanaCountryArchived(status,new KibanaInformationData(data!=null?data:Collections.emptyList()),message);
    }
}

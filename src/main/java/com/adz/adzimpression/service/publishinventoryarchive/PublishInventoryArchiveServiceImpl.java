package com.adz.adzimpression.service.publishinventoryarchive;

import com.adz.adzimpression.model.PublishInventoryArchive;
import com.adz.adzimpression.payload.Kibanadevicearchived.InformationKibanaDeviceArchived;
import com.adz.adzimpression.payload.publishinventoryarchive.*;
import com.adz.adzimpression.repository.PublishInventoryArchiveRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PublishInventoryArchiveServiceImpl implements PublishInventoryArchiveService {


    private final PublishInventoryArchiveRepository publishInventoryArchiveRepository;
    private final ModelMapper modelMapper;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public ApiResponsePublishInventoryArchive getAllPublishInventoryArchive(ApiRequestPublishInventoryArchived request) {


        if(request.getFilterType())
        {
            StringBuilder sql = new StringBuilder(
                    " SELECT " +
                            " MAX(publisher_id) as publisherId, " +
                            " MAX(domain) as domain, " +
                            "COUNT(domain) AS yesterdayAuction,"+
                            " SUM(observedcpm)AS observedCPM, " +
                            " MAX(exchange) as exchange, " +
                            " MAX(adz_type) as adzType " +
                            " FROM publish_inventory WHERE 1=1 "
            );
            List<String> adType = request.getAdType();
            List<String> deviceType = request.getDeviceType();
            List<String> exchange = request.getExchange();
            List<String> country = request.getCountry();
            List<String> regions = request.getRegion();
            List<String> domainType = request.getDomainType();
            List<String> adSize = request.getAdSize();
            List<String> categories = request.getCategories();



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

            if (domainType != null && !domainType.isEmpty()) {
                sql.append(" AND format IN :domainType ");
                params.put("domainType", domainType);
            }

            if (adSize != null && !adSize.isEmpty()) {
                sql.append(" AND ad_size IN :adSize ");
                params.put("adSize", adSize);
            }

            if (categories != null && !categories.isEmpty()) {
                sql.append(" AND category IN :categories ");
                params.put("categories", categories);
            }



            sql.append(" GROUP BY  publisher_id,domain ");

            Query query = entityManager.createNativeQuery(sql.toString(), InformationPublishInventoryArchive.class);

            // bind parameters dynamically
            params.forEach(query::setParameter);

            List<InformationPublishInventoryArchive> results = query.getResultList();
            return buildResponse(200, results, "Data retrieved successfully");
        }
        else
        {
            return buildResponse(200,publishInventoryArchiveRepository.findAllData(),"data fetched successfully");
        }

    }


    private ApiResponsePublishInventoryArchive buildResponse(int status, List<InformationPublishInventoryArchive> data, String message)
    {
        return new ApiResponsePublishInventoryArchive(status,new PublishInventoryArchiveData(data==null? Collections.emptyList():data),message);
    }

    private InformationPublishInventoryArchive mapToInfo(PublishInventoryArchive publishInventoryArchive)
    {
        return modelMapper.map(publishInventoryArchive, InformationPublishInventoryArchive.class);
    }
}

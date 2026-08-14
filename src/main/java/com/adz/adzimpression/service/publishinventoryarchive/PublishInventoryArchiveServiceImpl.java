package com.adz.adzimpression.service.publishinventoryarchive;

import com.adz.adzimpression.model.PublishInventoryArchive;
import com.adz.adzimpression.payload.publishinventoryarchive.*;
import com.adz.adzimpression.repository.PublishInventoryArchiveRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.Cacheable;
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
    @Cacheable(
            value = "publishInventoryArchiveCache",
            key = "#p0.filterType + '-' +" +
                    "#p0.domainType + '-' +" +
                    "#p0.adType + '-' +" +
                    "#p0.deviceType + '-' +" +
                    "#p0.adSize + '-' +" +
                    "#p0.categories + '-' +" +
                    "#p0.exchange + '-' +" +
                    "#p0.country + '-' +" +
                    "#p0.region"
    )

    public ApiResponsePublishInventoryArchive getAllPublishInventoryArchive(
            ApiRequestPublishInventoryArchived request,
            Integer page,
            Integer size) {


        if(request.getFilterType())
        {
            StringBuilder sql = new StringBuilder(
                    " SELECT " +
                            " MAX(publisher_id) as publisherId, " +
                            " MAX(domain) as domain, " +
                            "COUNT(domain) AS yesterdayAuction,"+
                            " SUM(observedcpm)AS observedCPM, " +
                            " MAX(exchange) as exchange, " +
                            " MAX(adz_type) as adzType, " +
                            "MAX(publisher_name) as publisherName "+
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

            // Pagination
            query.setFirstResult((page - 1) * size);
            query.setMaxResults(size);

            System.out.println("Page = " + page);
            System.out.println("Size = " + size);
            System.out.println("Offset = " + ((page - 1) * size));

            List<InformationPublishInventoryArchive> results = query.getResultList();

            System.out.println("Returned Records = " + results.size());

            StringBuilder countSql = new StringBuilder(
                    "SELECT COUNT(*) FROM (" +
                            "SELECT publisher_id, domain FROM publish_inventory WHERE 1=1 "
            );

// Apply the same filters
            if (adType != null && !adType.isEmpty()) {
                countSql.append(" AND adz_type IN :adType ");
            }

            if (deviceType != null && !deviceType.isEmpty()) {
                countSql.append(" AND device_type IN :deviceType ");
            }

            if (exchange != null && !exchange.isEmpty()) {
                countSql.append(" AND exchange IN :exchange ");
            }

            if (country != null && !country.isEmpty()) {
                countSql.append(" AND country IN :country ");
            }

            if (regions != null && !regions.isEmpty()) {
                countSql.append(" AND region IN :regions ");
            }

            if (domainType != null && !domainType.isEmpty()) {
                countSql.append(" AND format IN :domainType ");
            }

            if (adSize != null && !adSize.isEmpty()) {
                countSql.append(" AND ad_size IN :adSize ");
            }

            if (categories != null && !categories.isEmpty()) {
                countSql.append(" AND category IN :categories ");
            }

            countSql.append(" GROUP BY publisher_id, domain) t");

            Query countQuery = entityManager.createNativeQuery(countSql.toString());
            params.forEach(countQuery::setParameter);

            Long totalRows = ((Number) countQuery.getSingleResult()).longValue();

            return buildResponse(200,  results,
                    page,
                    size,
                    totalRows, "Data retrieved successfully");
        }
        else
        {
//            return buildResponse(
//                    200,publishInventoryArchiveRepository.findAllData(size, (page - 1) * size),
//                    "data fetched successfully");

            List<InformationPublishInventoryArchive> data =
                    publishInventoryArchiveRepository.findAllData(size, (page) * size);

//            Long totalRows = (long) data.size(); // Temporary

            Long totalRows = publishInventoryArchiveRepository.getTotalCount();

            return buildResponse(
                    200,
                    data,
                    page,
                    size,
                    totalRows,
                    "data fetched successfully");
        }

    }


    private ApiResponsePublishInventoryArchive buildResponse(
            int status,
            List<InformationPublishInventoryArchive> data,
            Integer page,
            Integer size,
            Long totalRows,
            String message)
    {
        Long totalPages = (long) Math.ceil((double) totalRows / size);
        return new ApiResponsePublishInventoryArchive(
                status,new PublishInventoryArchiveData(
                        data==null? Collections.emptyList():data,
                page,
                size,
                totalRows,
                totalPages),message);
    }

    private InformationPublishInventoryArchive mapToInfo(PublishInventoryArchive publishInventoryArchive)
    {
        return modelMapper.map(publishInventoryArchive, InformationPublishInventoryArchive.class);
    }
}

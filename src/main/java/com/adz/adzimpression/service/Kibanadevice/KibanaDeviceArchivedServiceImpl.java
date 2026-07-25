package com.adz.adzimpression.service.Kibanadevice;

import com.adz.adzimpression.model.KibanaDevicesArchived;
import com.adz.adzimpression.payload.Kibanadevicearchived.ApiRequestKibanaDeviceArchived;
import com.adz.adzimpression.payload.Kibanadevicearchived.ApiResponseKibanadeviceArchived;
import com.adz.adzimpression.payload.Kibanadevicearchived.InformationKibanaDeviceArchived;
import com.adz.adzimpression.payload.Kibanadevicearchived.KibanaInformationData;
import com.adz.adzimpression.repository.KibanaDevicesArchivedRepository;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityManager;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class KibanaDeviceArchivedServiceImpl implements KibanaDeviceArchivedService {

    private final KibanaDevicesArchivedRepository KibanaDevicesArchivedRepository;
    private final ModelMapper modelMapper;

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Cacheable(
            value = "kibanaDeviceCache",
            key =
                    "#p0.filterType + '-' +" +
                            "#p0.domainType + '-' +" +
                            "#p0.adType + '-' +" +
                            "#p0.deviceType + '-' +" +
                            "#p0.make + '-' +" +
                            "#p0.model + '-' +" +
                            "#p0.exchange + '-' +" +
                            "#p0.country + '-' +" +
                            "#p0.region + '-' +" +
                            "#p0.format + '-' +" +
                            "#p0.countryRegions"
    )
    public ApiResponseKibanadeviceArchived getAllKibanaDevice(
            ApiRequestKibanaDeviceArchived request,
            Integer page,
            Integer size) {

         if(request.getFilterType())
         {
             StringBuilder sql = new StringBuilder(" SELECT DISTINCT "+
                     "Max(device_type) as deviceType, Max(device_make) as deviceMake, MAX(observedcpm)::text as observedCPM, MAX(device_model) as deviceModel, MAX(device_os) as deviceOs,"+
                     " Max(device_os_version) as deviceOsVersion, Max(adz_type) as adzType, Max(exchange) as exchange, count(exchange) as yesterdayAuction"+
                     " FROM publish_inventory WHERE 1=1 ");
             List<String> adType = request.getAdType();
             List<String> deviceType = request.getDeviceType();
             List<String> exchange = request.getExchange();
             List<String> country = request.getCountry();
             List<String> regions = request.getRegion();
             List<String> domainType = request.getDomainType();
             List<String> make = request.getMake();
             List<String> model = request.getModel();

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

             if (make != null && !make.isEmpty()) {
                 sql.append(" AND device_make IN :make ");
                 params.put("make", make);
             }

             if (model != null && !model.isEmpty()) {
                 sql.append(" AND device_model IN :model ");
                 params.put("model", model);
             }



             sql.append(" GROUP BY device_type,device_make,device_model,device_os,device_os_version ");

             Query query = entityManager.createNativeQuery(
                     sql.toString(),
                     InformationKibanaDeviceArchived.class);

             // bind parameters dynamically
             params.forEach(query::setParameter);

             // Pagination
             query.setFirstResult((page) * size);
             query.setMaxResults(size);

             List<InformationKibanaDeviceArchived> results = query.getResultList();

//             return buildResponse(200, results, "Data retrieved successfully");

             StringBuilder countSql = new StringBuilder(
                     "SELECT COUNT(*) FROM (" +
                             "SELECT device_type, device_make, device_model, device_os, device_os_version " +
                             "FROM publish_inventory WHERE 1=1 "
             );

// Apply same filters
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
             if (make != null && !make.isEmpty()) {
                 countSql.append(" AND device_make IN :make ");
             }
             if (model != null && !model.isEmpty()) {
                 countSql.append(" AND device_model IN :model ");
             }

             countSql.append(
                     " GROUP BY device_type, device_make, device_model, device_os, device_os_version) t");

             Query countQuery = entityManager.createNativeQuery(countSql.toString());
             params.forEach(countQuery::setParameter);

             Long totalRows = ((Number) countQuery.getSingleResult()).longValue();

             return buildResponse(
                     200,
                     results,
                     page,
                     size,
                     totalRows,
                     "Data retrieved successfully");
         }
         else
         {
//             return buildResponse(
//                     200,
//                     KibanaDevicesArchivedRepository.findAllData(),
//                     "Data retrieved successfully");

             List<InformationKibanaDeviceArchived> data =
                     KibanaDevicesArchivedRepository.findAllData(
                             size,
                             (page - 1) * size);

             Long totalRows = KibanaDevicesArchivedRepository.getTotalCount();

             return buildResponse(
                     200,
                     data,
                     page,
                     size,
                     totalRows,
                     "Data retrieved successfully");
         }

    }

    private InformationKibanaDeviceArchived mapToInfo(KibanaDevicesArchived KibanaDevicesArchived) {
        return modelMapper.map(KibanaDevicesArchived, InformationKibanaDeviceArchived.class);
    }

//    private ApiResponseKibanadeviceArchived buildResponse(int status, List<InformationKibanaDeviceArchived> data, String message) {
//        return new ApiResponseKibanadeviceArchived(status, new KibanaInformationData(data != null ? data : Collections.emptyList()), message);
//
//    }

    private ApiResponseKibanadeviceArchived buildResponse(
            int status,
            List<InformationKibanaDeviceArchived> data,
            Integer page,
            Integer size,
            Long totalRows,
            String message) {

        Long totalPages = (long) Math.ceil((double) totalRows / size);

        return new ApiResponseKibanadeviceArchived(
                status,
                new KibanaInformationData(
                        data == null ? Collections.emptyList() : data,
                        page,
                        size,
                        totalRows,
                        totalPages),
                message);
    }

}
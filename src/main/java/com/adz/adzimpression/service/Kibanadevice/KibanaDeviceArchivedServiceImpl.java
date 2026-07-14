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
    public ApiResponseKibanadeviceArchived getAllKibanaDevice(ApiRequestKibanaDeviceArchived request) {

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

             Query query = entityManager.createNativeQuery(sql.toString(), InformationKibanaDeviceArchived.class);

             // bind parameters dynamically
             params.forEach(query::setParameter);

             List<InformationKibanaDeviceArchived> results = query.getResultList();
             return buildResponse(200, results, "Data retrieved successfully");
         }
         else
         {
             return buildResponse(200, KibanaDevicesArchivedRepository.findAllData(), "Data retrieved successfully");
         }

    }

    private InformationKibanaDeviceArchived mapToInfo(KibanaDevicesArchived KibanaDevicesArchived) {
        return modelMapper.map(KibanaDevicesArchived, InformationKibanaDeviceArchived.class);
    }

    private ApiResponseKibanadeviceArchived buildResponse(int status, List<InformationKibanaDeviceArchived> data, String message) {
        return new ApiResponseKibanadeviceArchived(status, new KibanaInformationData(data != null ? data : Collections.emptyList()), message);

    }

}
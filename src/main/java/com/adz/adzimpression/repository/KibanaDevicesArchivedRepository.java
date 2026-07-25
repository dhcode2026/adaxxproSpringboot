package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaDevicesArchived;
import com.adz.adzimpression.payload.Kibanadevicearchived.InformationKibanaDeviceArchived;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KibanaDevicesArchivedRepository extends JpaRepository<KibanaDevicesArchived, Long> {

    @Query(value = """
SELECT DISTINCT
    MAX(device_type) AS deviceType,
    MAX(device_make) AS deviceMake,
    MAX(observedcpm)::text as observedCPM,
    MAX(device_model) AS deviceModel,
    MAX(device_os) AS deviceOs,
    MAX(device_os_version) AS deviceOsVersion,
    MAX(adz_type) AS adzType,
    MAX(exchange) AS exchange,
    COUNT(exchange) AS yesterdayAuction
FROM publish_inventory 
GROUP BY device_type, device_make, device_model, device_os, device_os_version
LIMIT :limit OFFSET :offset


            """,nativeQuery = true)
    List<InformationKibanaDeviceArchived> findAllData(
            @Param("limit") int limit,
            @Param("offset") int offset
    );



    @Query(value = """
SELECT COUNT(*) FROM (
    SELECT device_type,
           device_make,
           device_model,
           device_os,
           device_os_version
    FROM publish_inventory
    GROUP BY device_type,
             device_make,
             device_model,
             device_os,
             device_os_version
) t
""", nativeQuery = true)
    Long getTotalCount();

}

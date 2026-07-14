package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaCountryArchived;
import com.adz.adzimpression.payload.Kibanadevicearchived.InformationKibanaDeviceArchived;
import com.adz.adzimpression.payload.kibanacountryarchived.InformationKibanaCountryArchived;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface KibanaCountrtArchivedRepository extends JpaRepository<KibanaCountryArchived,Long> {

    @Query(value = """
  SELECT DISTINCT
    MAX(country) AS country,
    MAX(region) AS region,
    MAX(city) AS city,
    MAX(observedcpm)::text as observedCPM,
    MAX(adz_type) AS adzType,
    MAX(exchange) AS exchange,
    count(exchange) AS yesterdayAuction
FROM publish_inventory
GROUP BY country, region, city, adz_type, exchange, observedcpm
            """,nativeQuery = true)
    List<InformationKibanaCountryArchived> findAllData();



}

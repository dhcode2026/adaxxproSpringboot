package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.City;
import com.adz.adzimpression.payload.city.InformationCity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface CityRepository extends JpaRepository<City, Long> {

    @Query(value = """
        SELECT 
            city_id AS cityId,
            name,
            excluded,
                flag,
            latitude,
            longitude
        FROM city
        WHERE state_id = :stateId
        ORDER BY name ASC
    """, nativeQuery = true)
    List<InformationCity> findByStateId(Long stateId);


}

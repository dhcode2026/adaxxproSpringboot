package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.Country;
import com.adz.adzimpression.model.PrimaryRegion;
import com.adz.adzimpression.payload.primaryregion.InformationPrimaryRegion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrimaryRegionRepository extends JpaRepository<PrimaryRegion, Long> {


    @Query(value = """
        
        SELECT 
                id AS Id,
                name,
                iso2,
                latitude,
                longitude,
                iso3166_2
        FROM states
        WHERE country_id = :countryId
        ORDER BY name ASC
        
    """,nativeQuery = true)
    List<InformationPrimaryRegion> findByCountryId(Long countryId);

}

package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.Country;
import com.adz.adzimpression.payload.country.ApiResponseCountryFilter;
import com.adz.adzimpression.payload.country.InformationCountry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CountryRepository extends JpaRepository<Country,Long> {

    @Query(value = """
        SELECT 
            id,
            name,
            iso3,
            iso2,
            latitude,
            longitude
        FROM countries
        ORDER BY name ASC
    """,nativeQuery = true)
    List<InformationCountry> findAllData();


    @Query(value = """

           SELECT
                                                c.city_id as cityId,
                                                c.name as cityName,
                                                s.id as stateId,
                                                s.name as stateName,
                                                co.id as countryId,
                                                co.name as countryName,
                                            	 co.latitude AS countryLatitude,
                                                co.longitude AS countryLongitude,
                                            	co.iso2 AS countryiso2,
                                            	co.iso3 AS countryiso3,
                                             	s.latitude AS stateLatitude,
                                                s.longitude AS stateLongitude,
                                            	s.iso2 AS stateiso2,
                                            	s.iso3166_2 AS statusiso3,
                                             	 c.latitude AS cityLatitude,
                                                c.longitude AS cityLongitude
                                            
                                            FROM city c
                                            left JOIN states s
                                                ON c.state_id = s.id
                                            left JOIN countries co
                                                ON s.country_id = co.id
                                            WHERE
                                                c.name ILIKE :name
                                                OR s.name ILIKE :name
                                                OR co.name ILIKE :name
                                            
                                            ORDER BY co.name, s.name, c.name
 """,nativeQuery = true)
    List<ApiResponseCountryFilter> findCountryStateAndCity(String name);
}

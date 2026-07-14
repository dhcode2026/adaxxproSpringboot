package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaCountryCity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KibanaCountryCityRepository extends JpaRepository<KibanaCountryCity,Long> {
}

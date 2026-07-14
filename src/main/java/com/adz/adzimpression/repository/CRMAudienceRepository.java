package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.CRMAudience;
import com.adz.adzimpression.payload.crmaudience.InformationCRMAudience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Repository
public interface CRMAudienceRepository extends JpaRepository<CRMAudience,Long> {

    List<CRMAudience> findByNameContainingIgnoreCase(String name);

    @Query("SELECT c FROM CRMAudience c WHERE c.brand.brandId = :brandId AND c.status <> 3")
    List<CRMAudience> findByBrand_BrandId(Long brandId);

    List<CRMAudience> findByBrand_BrandIdAndCreatedAtBetween(Long brandId,Date fromDate, Date toDate);

    @Query("SELECT c FROM CRMAudience c WHERE c.status <> 3")
    List<CRMAudience> findByStatusNotAchieved();

    List<CRMAudience> findByStatus(Integer status);
}

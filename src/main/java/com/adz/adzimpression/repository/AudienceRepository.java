package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.Audience;
import com.adz.adzimpression.payload.audience.InformationAudience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Repository
public interface AudienceRepository extends JpaRepository<Audience, Long> {
    List<Audience> findByStatus(Integer status);

    List<Audience> findByNameContainingIgnoreCase(String name);


    @Query("SELECT a FROM Audience a WHERE a.brand.brandId = :brandId AND a.status <> 3")
    List<Audience> findByBrandIdExcludeStatus3(@Param("brandId") Long brandId);

    List<Audience> findByBrand_BrandIdAndCreatedAtBetween(Long brandId, Date fromDate, Date toDate);

    @Query("SELECT a FROM Audience a WHERE a.status <> 3")
    List<Audience> findByStatusNotAchieved();
}

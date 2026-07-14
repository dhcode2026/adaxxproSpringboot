package com.adz.adzimpression.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import com.adz.adzimpression.model.Brand;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Long> {


    @Query("""
SELECT DISTINCT b FROM Brand b
LEFT JOIN FETCH b.groups
LEFT JOIN FETCH b.crmAudience
LEFT JOIN FETCH b.audiences
LEFT JOIN FETCH b.universalPixels
LEFT JOIN FETCH b.bannerAudios
LEFT JOIN FETCH b.bannerImages
LEFT JOIN FETCH b.bannerNatives
LEFT JOIN FETCH b.bannerVideos
""")
    List<Brand> findAllWithGroups();



    @Query("SELECT b FROM Brand b LEFT JOIN FETCH b.groups g WHERE b.brandId = :brandId")
    List<Brand> findBrandWithGroupById(@Param("brandId") Long brandId);



    List<Brand> findByCreatedAtBetween(Date startDate,Date endDate);

    List<Brand> findByStatus(Integer status);

    @EntityGraph(attributePaths = {
            "audiences",
            "crmAudience",
            "conversions",
            "universalPixels"
    })
    @Query("""
        SELECT DISTINCT b FROM Brand b
        WHERE LOWER(b.brandName) LIKE LOWER(CONCAT('%', :value, '%'))
           OR CAST(b.brandId AS string) = :value
    """)
    List<Brand> searchByNameOrId(@Param("value") String value);}

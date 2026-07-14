package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.UniversalPixels;
import com.adz.adzimpression.payload.universalpixels.InformationUniversalPixels;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface UniversalPixelsRepository extends JpaRepository<UniversalPixels, Long> {
    List<UniversalPixels> findByStatus(Long status);

    @Query("SELECT u FROM UniversalPixels u WHERE u.brand.brandId = :brandId AND u.status <> 3")
    List<UniversalPixels> findByBrand_BrandId(Long brandId);

    List<UniversalPixels> findByBrand_BrandIdAndCreatedAtBetween(Long brandId,Date fromDate, Date toDate);

    @Query("SELECT u FROM UniversalPixels u LEFT JOIN FETCH u.newRuleSets")
    List<UniversalPixels> findAllWithNewRuleSetAndAddRule();

    @Query("SELECT u FROM UniversalPixels u LEFT JOIN FETCH u.newRuleSets WHERE u.universalPixelsId = :universalPixelsId")
    Optional<UniversalPixels> findByWithNewRuleSetAndAddRuleWhereUid(@Param("universalPixelsId")Long universalPixelsId);

    @Query("SELECT u FROM UniversalPixels u WHERE u.status <> 3")
    List<UniversalPixels> findByStatusNotAchieved();
}

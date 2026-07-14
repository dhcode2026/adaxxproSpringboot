package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.BannerNative;
import com.adz.adzimpression.model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BannerNativeRepository extends JpaRepository<BannerNative,Long> {

    @Query(
            value = "SELECT * FROM banner_natives WHERE brand_id = :brandId",
            nativeQuery = true
    )
    List<BannerNative> findAllByBrandIdNative(@Param("brandId") Long brandId);

    List<BannerNative> findByStatusAndTypeAndCreatedAtBetween(String status, String type, LocalDate minCreatedDate, LocalDate maxCreatedDate);

    BannerNative findByCreativesId(Long creativesId);

    Long findByCampaignId(Long campaignId);

    List<BannerNative> findAllByCreativesId(Long creativesId);
}

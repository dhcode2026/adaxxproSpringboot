package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.BannerVideos;
import com.adz.adzimpression.model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BannerVideosRepository extends JpaRepository<BannerVideos,Long> {
    List<BannerVideos> findByBrand_BrandId(Long brandId);

    List<BannerVideos> findByStatusAndTypeAndCreatedAtBetween(String status, String type, LocalDate minCreatedDate, LocalDate maxCreatedDate);

    BannerVideos findByCreativesId(Long creativesId);

    List<BannerVideos> findAllByCreativesId(Long creativesId);
}

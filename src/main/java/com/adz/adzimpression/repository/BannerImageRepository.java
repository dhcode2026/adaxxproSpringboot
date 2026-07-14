package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.BannerImage;
import com.adz.adzimpression.model.BannerNative;
import com.adz.adzimpression.model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BannerImageRepository extends JpaRepository<BannerImage,Long> {

    List<BannerImage> findByBrand_BrandId(Long brandId);

    List<BannerImage> findByStatusAndTypeAndCreatedAtBetween(String status, String type, LocalDate minCreatedDate, LocalDate maxCreatedDate);

    BannerImage findByCreativesId(Long creativesId);

    List<BannerImage> findAllByCreativesId(Long creativesId);
}

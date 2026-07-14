package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.BannerAudio;
import com.adz.adzimpression.model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface BannerAudioRepository extends JpaRepository<BannerAudio,Long> {
    List<BannerAudio> findByBrand_BrandId(Long brandId);

    List<BannerAudio> findByStatusAndTypeAndCreatedAtBetween(String status, String type, LocalDate minCreatedDate, LocalDate maxCreatedDate);

    BannerAudio findByCreativesId(Long creativesId);

    Long findByCampaignId(Long campaignId);

    List<BannerAudio> findAllByCreativesId(Long creativesId);
}

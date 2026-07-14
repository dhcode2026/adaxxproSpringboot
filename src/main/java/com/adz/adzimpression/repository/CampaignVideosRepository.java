package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.CampaignVideos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampaignVideosRepository extends JpaRepository<CampaignVideos, Long> {
    CampaignVideos findByCampaignId(Long id);
}

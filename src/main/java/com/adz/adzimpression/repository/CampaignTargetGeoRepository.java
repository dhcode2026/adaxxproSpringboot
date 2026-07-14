package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.CampaignTargetGeo;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public interface CampaignTargetGeoRepository extends JpaRepository<CampaignTargetGeo, Integer> {
    void deleteByCampaignId(Long id);
}

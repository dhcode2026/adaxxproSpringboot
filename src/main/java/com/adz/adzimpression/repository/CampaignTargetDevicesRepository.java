package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.CampaignTargetDevices;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampaignTargetDevicesRepository extends JpaRepository<CampaignTargetDevices, Long> {
    CampaignTargetDevices findByCampaignId(Long id);
}

package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.RecentCampaignUpdate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecentCampaignUpdateRepository extends JpaRepository<RecentCampaignUpdate,Long> {
    void deleteByCampaignId(Long id);
}

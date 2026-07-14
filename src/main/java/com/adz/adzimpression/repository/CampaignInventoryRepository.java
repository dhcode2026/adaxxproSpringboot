package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.CampaignInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampaignInventoryRepository extends JpaRepository<CampaignInventory,Long> {
}

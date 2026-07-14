package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.CampaignLocations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampaignLocationsRepository extends JpaRepository<CampaignLocations,Long> {
}

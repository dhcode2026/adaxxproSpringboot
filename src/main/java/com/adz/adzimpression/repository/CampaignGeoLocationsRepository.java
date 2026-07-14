package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.CampaignGeoLocations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CampaignGeoLocationsRepository extends JpaRepository<CampaignGeoLocations,Long> {
    List<CampaignGeoLocations> findAllByCampaignId(Long id);
}

package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.CampaignConversionEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampaignConversionEventRepository extends JpaRepository<CampaignConversionEvent,Long> {
}

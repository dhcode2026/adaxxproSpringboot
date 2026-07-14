package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.CampaignOsVersions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampaignOsVersionsRepository extends JpaRepository<CampaignOsVersions, Long> {
}

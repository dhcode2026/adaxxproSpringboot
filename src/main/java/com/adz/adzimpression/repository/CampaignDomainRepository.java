package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.CampaignDomain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CampaignDomainRepository extends JpaRepository<CampaignDomain,Long> {
}

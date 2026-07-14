package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.Pacing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PacingRepository extends JpaRepository<Pacing,Long> {
    Pacing findByCampaignId(Long id);
}

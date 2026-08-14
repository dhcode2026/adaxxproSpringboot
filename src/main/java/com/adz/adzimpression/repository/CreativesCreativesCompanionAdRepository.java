package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.CreativesCompanionAd;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreativesCreativesCompanionAdRepository extends JpaRepository<CreativesCompanionAd, Long> {

    CreativesCompanionAd findByCreativesId(Long creativesId);
}

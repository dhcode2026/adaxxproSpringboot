package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.CreativesEventTrackingUrl;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreativesEventTrackingUrlRepository extends JpaRepository<CreativesEventTrackingUrl, Long> {


    CreativesEventTrackingUrl findByCreativesId(Long creativesId);
}

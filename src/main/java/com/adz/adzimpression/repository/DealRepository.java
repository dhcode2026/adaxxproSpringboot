package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.Deal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DealRepository extends JpaRepository<Deal, Long> {
    boolean existsByDealTypeId(String dealTypeId);
}

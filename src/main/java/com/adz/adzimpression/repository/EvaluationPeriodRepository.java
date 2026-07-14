package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.EvaluationPeriod;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EvaluationPeriodRepository extends JpaRepository<EvaluationPeriod,Long> {
}

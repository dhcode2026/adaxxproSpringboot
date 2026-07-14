package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.Billing;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BillingRepository extends JpaRepository<Billing,Long> {

    Optional<Billing> findByUserId(long userId);
}

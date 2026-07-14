package com.adz.adzimpression.repository;
import com.adz.adzimpression.model.MobileCarriers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MobileCarriersRepository extends JpaRepository<MobileCarriers, Long> {
}
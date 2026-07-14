package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaTotalBidData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KibanaTotalBidDataRepository extends JpaRepository<KibanaTotalBidData, Long> {
    KibanaTotalBidData findByExchangeName(String exchange);
}

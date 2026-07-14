package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.Exchange;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ExchangeRepository extends JpaRepository<Exchange,Long> {

    @Query(value = """
     select max(exchange_id)+1 from exchange
""",nativeQuery = true)
    long findExchangeId();

    boolean existsByName(String name);
    boolean existsByExchangeEKey(String exchangeEKey);
    boolean existsByExchangeIKey(String exchangeIKey);
}

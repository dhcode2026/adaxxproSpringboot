package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.SmartBid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SmartBidRepository extends JpaRepository<SmartBid,Long> {
}

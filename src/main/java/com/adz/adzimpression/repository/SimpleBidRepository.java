package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.SimpleBid;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SimpleBidRepository extends JpaRepository<SimpleBid, Long> {
}

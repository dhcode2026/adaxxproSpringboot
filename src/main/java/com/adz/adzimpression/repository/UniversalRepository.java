package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.Universal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface UniversalRepository extends JpaRepository<Universal, Long> {

    List<Universal> findByCreatedAtBetween(Date startDate, Date endDate);

    List<Universal> findByStatus(Integer status);

    List<Universal> findByUniversalNameContainingIgnoreCase(String name);

}

package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.PublishInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface PublishInventoryRepository extends JpaRepository<PublishInventory,Long> {

    boolean existsByExecutionDate(LocalDate today);
}

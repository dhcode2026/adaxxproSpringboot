package com.adz.adzimpression.repository;

import com.adz.adzimpression.payload.groups.InformationGroups;
import org.springframework.data.jpa.repository.JpaRepository;
import com.adz.adzimpression.model.Groups;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<Groups, Long> {

    List<Groups> findByNameContainingIgnoreCase(String name);

    @Query("SELECT g FROM Groups g WHERE g.brand.brandId = :brandId AND g.status <> 3")
    List<Groups> findByBrand_BrandId(Long brandId);

    List<Groups> findByBrand_BrandIdAndCreatedAtBetween(Long brandId,Date fromDate, Date toDate);

    @Query("SELECT g FROM Groups g WHERE g.status <> 3")
    List<Groups> findByStatusNotAchieved();

    List<Groups> findByStatus(Integer status);
}

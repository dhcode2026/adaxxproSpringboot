package com.adz.adzimpression.repository;
import com.adz.adzimpression.model.ReportDimensions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReportDimensionsRepository extends JpaRepository<ReportDimensions, Long> {
    
}

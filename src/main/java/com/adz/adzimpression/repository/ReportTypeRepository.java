package com.adz.adzimpression.repository;
import com.adz.adzimpression.model.ReportType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface ReportTypeRepository extends JpaRepository<ReportType, Long> {
    
}

package com.adz.adzimpression.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.adz.adzimpression.model.GeneratedReport;
import java.util.List;

@Repository
public interface GeneratedReportRepository extends JpaRepository<GeneratedReport, Long> {
    List<GeneratedReport> findByScheduleIdOrderByGeneratedTimeDesc(Long scheduleId);
}

package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.ReportSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReportScheduleRepository extends JpaRepository<ReportSchedule, Long> {
    List<ReportSchedule> findByUserIdOrderByCreatedAtDesc(Long userId);
    List<ReportSchedule> findByStatus(String status);
}


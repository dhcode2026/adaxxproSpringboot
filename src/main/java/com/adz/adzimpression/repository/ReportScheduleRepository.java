package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.ReportSchedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReportScheduleRepository extends JpaRepository<ReportSchedule, Long> {
    Page<ReportSchedule> findByUserIdOrderByCreatedAtDesc(Long userId, Pageable pageable);
    List<ReportSchedule> findByStatus(String status);
}


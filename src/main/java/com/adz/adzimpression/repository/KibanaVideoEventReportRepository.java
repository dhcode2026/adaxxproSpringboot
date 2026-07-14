package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaVideoEventReport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KibanaVideoEventReportRepository extends JpaRepository<KibanaVideoEventReport, Long> {
}

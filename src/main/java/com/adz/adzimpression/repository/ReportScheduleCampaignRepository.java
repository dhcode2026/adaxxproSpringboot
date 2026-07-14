package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.ReportScheduleCampaign;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReportScheduleCampaignRepository extends JpaRepository<ReportScheduleCampaign, Long> {
    List<ReportScheduleCampaign> findByScheduleId(Long scheduleId);
}


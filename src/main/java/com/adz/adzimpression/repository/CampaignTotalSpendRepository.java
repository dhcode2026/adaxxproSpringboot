package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.CampaignTotalSpend;
import com.adz.adzimpression.payload.Campaign.CampaignReportDto;
import com.adz.adzimpression.service.campaign.CampaignTotalSpendDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CampaignTotalSpendRepository extends JpaRepository<CampaignTotalSpend, Long> {

    @Query(value = """

         SELECT
             campaign_id,
             SUM(hourly_cost) AS total_hourly_cost
             FROM public.campaign_hourly_history_table
             GROUP BY campaign_id
             ORDER BY campaign_id
    """, nativeQuery = true)
    List<CampaignTotalSpendDto> findAllCampaign();

}

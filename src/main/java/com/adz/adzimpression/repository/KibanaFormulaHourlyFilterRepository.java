package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaFormulaArchive;
import com.adz.adzimpression.payload.kibanaformula.SummaryHourlyDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface KibanaFormulaHourlyFilterRepository extends JpaRepository<KibanaFormulaArchive, Long> {

    @Query(value = """
           SELECT C.id as campaignId, C.name as campaignName,CAST(C.budget_limit_hourly AS DOUBLE PRECISION) AS campaignBudget,
               TO_CHAR( C.activate_time, 'YYYY-MM-DD') AS campaignStartDate, TO_CHAR(  C.expire_time, 'YYYY-MM-DD') AS campaignEndDate,
            MAx(C.status) as campaignStatus,CAST(C.cpm_bid AS DOUBLE PRECISION) AS campaignCpmBid,CAST(SUM(D.total_request) AS DOUBLE PRECISION) AS totalRequest,CAST(SUM(D.total_response) AS DOUBLE PRECISION) AS totalResponse,CAST(AVG(D.ctr) AS DOUBLE PRECISION) AS totalCtr,CAST(SUM(D.epc) AS DOUBLE PRECISION) AS totalEpc,CAST(SUM(D.impressions_won) AS DOUBLE PRECISION) AS totalImpressionsWon,CAST(SUM(D.platform_margin) AS DOUBLE PRECISION) AS totalPlatformMargin, CAST(SUM(D.total_clicks) AS DOUBLE PRECISION) AS totalClicks,CAST(SUM(D.total_cost) AS DOUBLE PRECISION) AS totalCost,CAST(SUM(D.total_revenue) AS DOUBLE PRECISION)  AS totalRevenue, CAST(SUM(D.total_spend) AS DOUBLE PRECISION)    AS totalSpend,CAST(AVG(D.win_percentage) AS DOUBLE PRECISION) AS totalWinPercentage,CAST(SUM(D.media_spend) AS DOUBLE PRECISION)    AS mediaSpend,CAST(SUM(D.total_win) AS DOUBLE PRECISION)  AS totalWin,CAST(SUM(D.platform_ecpm) AS DOUBLE PRECISION)   AS platformEcpm ,CAST(SUM(D.media_ecpm) AS DOUBLE PRECISION)   AS mediaEcpm , CAST(SUM(D.platform_spend) AS DOUBLE PRECISION)   AS platformSpend, CAST(SUM(D.ecpm) AS DOUBLE PRECISION)   AS ecpm,
             CAST(20 AS DOUBLE PRECISION)   AS groupPercentage,TO_CHAR(MAX(DATE(D.created_at)), 'YYYY-MM-DD') as  reportDate ,TO_CHAR(DATE_TRUNC('hour', D.created_at), 'YYYY-MM-DD HH24:MI:SS') as hourBucket    FROM campaigns C LEFT JOIN kibana_formula D ON D.campaign_id = C.id
               WHERE D.campaign_id IN (:campaignId) and Date(D.created_at) BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
               GROUP BY C.id,DATE_TRUNC('hour', D.created_at)  """, nativeQuery = true)
    List<SummaryHourlyDTO> findBrandSummaryByCampaignByDateByDetails(
            @Param("campaignId") List<Long> campaignId,
            @Param("startDate") String startDate,
            @Param("endDate") String endDate
    );



    @Query(value = """

            SELECT C.id as campaignId, C.name as campaignName,CAST(C.budget_limit_hourly AS DOUBLE PRECISION)            AS campaignBudget,
               TO_CHAR( C.activate_time, 'YYYY-MM-DD')             AS campaignStartDate,
             TO_CHAR(  C.expire_time, 'YYYY-MM-DD')                 AS campaignEndDate,
                MAx(C.status)                                                 as campaignStatus,
               CAST(C.cpm_bid AS DOUBLE PRECISION)                 AS campaignCpmBid,
               CAST(SUM(D.total_request) AS DOUBLE PRECISION)      AS totalRequest,
               CAST(SUM(D.total_response) AS DOUBLE PRECISION)     AS totalResponse,
               CAST(AVG(D.ctr) AS DOUBLE PRECISION)                AS totalCtr,
               CAST(SUM(D.epc) AS DOUBLE PRECISION)                AS totalEpc,
               CAST(SUM(D.impressions_won) AS DOUBLE PRECISION)    AS totalImpressionsWon,
               CAST(SUM(D.platform_margin) AS DOUBLE PRECISION)    AS totalPlatformMargin,
               CAST(SUM(D.total_clicks) AS DOUBLE PRECISION)       AS totalClicks,
               CAST(SUM(D.total_cost) AS DOUBLE PRECISION)         AS totalCost,
               CAST(SUM(D.total_revenue) AS DOUBLE PRECISION)      AS totalRevenue,
               CAST(SUM(D.total_spend) AS DOUBLE PRECISION)        AS totalSpend,
               CAST(AVG(D.win_percentage) AS DOUBLE PRECISION)     AS totalWinPercentage,
               CAST(SUM(D.media_spend) AS DOUBLE PRECISION)        AS mediaSpend,
               CAST(SUM(D.total_win) AS DOUBLE PRECISION)          AS totalWin,
             CAST(SUM(D.platform_ecpm) AS DOUBLE PRECISION)   AS platformEcpm ,
          CAST(SUM(D.media_ecpm) AS DOUBLE PRECISION)   AS mediaEcpm ,
          CAST(SUM(D.platform_spend) AS DOUBLE PRECISION)   AS platformSpend,
         CAST(SUM(D.ecpm) AS DOUBLE PRECISION)   AS ecpm,
                 CAST(20 AS DOUBLE PRECISION)   AS groupPercentage,
         TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') as  reportDate ,
		TO_CHAR(DATE_TRUNC('hour', D.created_at), 'YYYY-MM-DD HH24:MI:SS') as hourBucket
        FROM campaigns C
                 LEFT JOIN kibana_formula D ON D.campaign_id = C.id
        WHERE D.campaign_id IN (:campaignId)
          and  DATE(D.date) = CURRENT_DATE
        GROUP BY C.id,DATE_TRUNC('hour', D.created_at)
		        """, nativeQuery = true)
    List<SummaryHourlyDTO> findBrandSummaryByCampaignByDetails(
            @Param("campaignId") List<Long> campaignId
    );


}

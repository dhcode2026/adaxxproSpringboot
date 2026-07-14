package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaFormulaArchive;
import com.adz.adzimpression.payload.dayofweek.DayOfWeekAdsBasedResponse;
import com.adz.adzimpression.payload.dayofweek.DayOfWeekBasedResponse;
import com.adz.adzimpression.payload.dayofweek.DayOfWeekCampaignBasedResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

@Repository
public interface DayOfWeekRepository extends JpaRepository<KibanaFormulaArchive, Long> {

    @Query(value = """
           SELECT k.exchange AS exchangeName,TO_CHAR(k.date, 'Day') AS dayName,
            CAST(EXTRACT(DOW FROM k.date) AS INTEGER) AS dayOrder, COALESCE(SUM(k.total_win), 0)::bigint AS totalImpressions,
             COALESCE(SUM(k.total_clicks), 0)::bigint AS totalClicks,COALESCE(SUM(k.total_spend), 0) AS totalSpend,
             COALESCE(SUM(k.conversion), 0)::bigint AS totalConversion,
            CASE  WHEN COALESCE(SUM(k.total_win), 0) = 0 THEN 0::numeric
            ELSE ROUND((COALESCE(SUM(k.total_clicks), 0) * 100.0 / SUM(k.total_win))::numeric, 2)
            END AS totalCtr
            FROM kibana_formula_archive k
            WHERE k.date BETWEEN :startDate AND :endDate
            GROUP BY k.exchange, TO_CHAR(k.date, 'Day'), EXTRACT(DOW FROM k.date)
            ORDER BY k.exchange, dayOrder
                 
""", nativeQuery = true)
    List<DayOfWeekBasedResponse> dayOfWeekBased(Date startDate, Date endDate);

    @Query(value = """

            SELECT k.campaign_id AS campaignId,MAX(c.name) AS campaignName,
            TO_CHAR(k.date, 'Day') AS dayName,CAST(EXTRACT(DOW FROM k.date) AS INTEGER) AS dayOrder,
            COALESCE(SUM(k.total_spend), 0) AS totalSpend,COALESCE(SUM(k.total_clicks), 0)::bigint AS totalClicks,
            COALESCE(SUM(k.conversion), 0)::bigint AS totalConversion,COALESCE(SUM(k.total_win), 0)::bigint AS totalImpressions,
            CASE  WHEN COALESCE(SUM(k.total_win), 0) = 0 THEN 0
            ELSE ROUND((SUM(k.total_clicks) * 100.0 / SUM(k.total_win))::numeric, 2)
            END AS totalCtr
            FROM kibana_formula_archive k
            LEFT JOIN campaigns c ON c.id = k.campaign_id
            WHERE k.date BETWEEN :startDate AND :endDate
            AND k.exchange = :exchangeName
            GROUP BY k.exchange, k.campaign_id, TO_CHAR(k.date, 'Day'), EXTRACT(DOW FROM k.date)
            ORDER BY k.campaign_id, dayOrder
            """, nativeQuery = true)
    List<DayOfWeekCampaignBasedResponse> dayOfWeekBasedCampaign(Date startDate, Date endDate, String exchangeName);

    @Query(value = """
 
 	 SELECT A.creative_id AS creativeId,TO_CHAR(DATE(A.created_at), 'Day') AS dayName,
        EXTRACT(DOW FROM DATE(A.created_at))::int AS dayOrder,SUM(A.total_request)::bigint AS totalRequest,
        SUM(A.total_response)::bigint AS totalResponse,SUM(A.total_win)::bigint AS totalWin,
        MAX(B.name) AS name,MAX(B.type) AS type,
        SUM(A.clicks)::bigint AS totalClicks,MAX(CP.price)::numeric AS price,
        MAX(G.rate)::numeric AS rate FROM kibana_creatives_report AS A
         JOIN creatives AS B ON A.creative_id = B.creatives_id
        LEFT JOIN banners AS BA ON A.creative_id = BA.creatives_id
        LEFT JOIN banner_videos AS BV ON A.creative_id = BV.creatives_id
        LEFT JOIN banner_natives AS BN ON A.creative_id = BN.creatives_id
        LEFT JOIN banner_audios AS BAU ON A.creative_id = BAU.creatives_id
        LEFT JOIN campaigns AS CP ON CP.id = COALESCE(BA.campaign_id, BV.campaign_id, BN.campaign_id, BAU.campaign_id)
        LEFT JOIN groups AS G ON G.group_id = CP.group_id
        WHERE A.creative_id IN (
        SELECT creatives_id FROM banners WHERE campaign_id = :campaignId
        UNION
        SELECT creatives_id FROM banner_audios WHERE campaign_id = :campaignId
        UNION
        SELECT creatives_id FROM banner_natives WHERE campaign_id = :campaignId
        UNION
        SELECT creatives_id FROM banner_videos WHERE campaign_id = :campaignId
        )
        AND DATE(A.created_at) BETWEEN :startDate AND :endDate
        AND A.exchange_name = :exchangeName
        GROUP BY A.creative_id, DATE(A.created_at)
        ORDER BY A.creative_id, EXTRACT(DOW FROM DATE(A.created_at))
 	
""", nativeQuery = true)
    List<DayOfWeekAdsBasedResponse> dayOfWeekBasedCreative(Date startDate, Date endDate, String exchangeName, Long campaignId);
}

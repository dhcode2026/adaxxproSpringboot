

package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaFormulaArchive;
import com.adz.adzimpression.payload.dashboard.AdData;
import com.adz.adzimpression.payload.dashboard.CampaignData;
import com.adz.adzimpression.payload.dashboard.ExchangeNameBasedResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface DashboardRepository extends JpaRepository<KibanaFormulaArchive, Long> {

    @Query(value = """
            SELECT k.exchange AS exchangeName,e.exchange_unique_id AS exchangeUniqueId,
            COALESCE(SUM(k.total_win), 0)::bigint AS totalImpressions,COALESCE(SUM(k.total_clicks), 0)::bigint AS totalClicks,
            COALESCE(SUM(k.total_spend), 0) AS totalSpend,COALESCE(SUM(k.conversion), 0)::bigint AS totalConversion,
            CASE WHEN COALESCE(SUM(k.total_win), 0) = 0 THEN 0::numeric
            ELSE ROUND((COALESCE(SUM(k.total_clicks), 0) * 100.0 / SUM(k.total_win))::numeric,2) END AS totalCtr
            FROM kibana_formula_archive k
            LEFT JOIN public.exchange e ON TRIM(LOWER(e.name)) = TRIM(LOWER(k.exchange))
            WHERE k.date BETWEEN :startDate AND :endDate
            GROUP BY k.exchange,e.exchange_unique_id;
            """, nativeQuery = true)
    List<ExchangeNameBasedResponse> dashboard(Date startDate, Date endDate);

    @Query(value = """
            SELECT max(k.date) AS date ,  max(k.campaign_id  ) AS campaignId, max(c.name) as campaignName, max(k.total_spend) as totalSpend,
            SUM(k.total_clicks) AS totalClicks,SUM(k.conversion) AS totalConversion,SUM(k.total_win) AS totalImpressions,
            CASE WHEN SUM(k.total_win) = 0 THEN 0 ELSE ROUND((SUM(k.total_clicks) * 100.0 / SUM(k.total_win))::numeric,2)
            END AS totalCtr
            FROM kibana_formula_archive k
            LEFT JOIN campaigns c ON c.id = k.campaign_id WHERE DATE BETWEEN :startDate AND :endDate and k.exchange=:exchangeName
            group by k.exchange,k.campaign_id
            """, nativeQuery = true)
    List<CampaignData> findAllExchangeNameBasedResponse(Date startDate, Date endDate, String exchangeName);

    @Query(value = """
            SELECT MAX(A.creative_id) AS creativeId,SUM(A.total_request) AS totalRequest,SUM(A.total_response) AS totalResponse,
            SUM(A.total_win) AS totalWin,MAX(B.name) AS name,MAX(B.type) AS type,SUM(A.clicks) AS totalClicks,
            MAX(CP.price) AS price,MAX(G.rate) AS rate FROM kibana_creatives_report AS A
            LEFT JOIN creatives AS B ON A.creative_id = B.creatives_id
            LEFT JOIN banners AS BA ON A.creative_id = BA.creatives_id
            LEFT JOIN banner_videos AS BV ON A.creative_id = BV.creatives_id
            LEFT JOIN banner_natives AS BN ON A.creative_id = BN.creatives_id
            LEFT JOIN banner_audios AS BAU ON A.creative_id = BAU.creatives_id
            LEFT JOIN campaigns AS CP ON CP.id = COALESCE(BA.campaign_id,BV.campaign_id,BN.campaign_id,BAU.campaign_id)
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
               AND DATE(A.created_at)BETWEEN :startDate AND :endDate and A.exchange_name = :exchangeName
               GROUP BY A.creative_id;
            """, nativeQuery = true)
    List<AdData> findAllAds(Date startDate, Date endDate, String exchangeName, Long campaignId);
}
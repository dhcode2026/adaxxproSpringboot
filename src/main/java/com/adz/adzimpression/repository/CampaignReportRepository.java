package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaFormulaArchive;
import com.adz.adzimpression.payload.campaignreport.CampaignAllAds;
import com.adz.adzimpression.payload.campaignreport.CampaignExchangeResponseData;
import com.adz.adzimpression.payload.campaignreport.CampaignResponseData;
import com.adz.adzimpression.payload.campaignreport.CampaignCountryCityData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface CampaignReportRepository extends JpaRepository<KibanaFormulaArchive, Long> {

    @Query(value = """
        SELECT k.date,k.exchange AS exchangeName,e.exchange_unique_id AS exchangeUniqueId,
         COALESCE(SUM(k.total_win), 0)::bigint AS totalImpressions,COALESCE(SUM(k.total_clicks), 0)::bigint AS totalClicks,
         COALESCE(SUM(k.total_spend), 0) AS totalSpend,COALESCE(SUM(k.conversion), 0)::bigint AS totalConversion,
         CASE WHEN COALESCE(SUM(k.total_win), 0) = 0 THEN 0::numeric ELSE ROUND((COALESCE(SUM(k.total_clicks), 0) * 100.0 / SUM(k.total_win))::numeric, 2)
         END AS totalCtr FROM kibana_formula k
         LEFT JOIN public.exchange e ON TRIM(LOWER(e.name)) = TRIM(LOWER(k.exchange))
         WHERE k.date BETWEEN :startDate AND :endDate
         GROUP BY k.date,k.exchange,e.exchange_unique_id
         ORDER BY k.date,k.exchange;
            """, nativeQuery = true)
    List<CampaignExchangeResponseData> getCampaignReportData(Date startDate, Date endDate);

    @Query(value = """
            SELECT k.date AS date ,  k.campaign_id AS campaignId, MAX(c.name) AS campaignName, max(k.total_spend) as totalSpend,
            SUM(k.total_clicks) AS totalClicks,SUM(k.conversion) AS totalConversion,SUM(k.total_win) AS totalImpressions,
            CASE WHEN SUM(k.total_win) = 0 THEN 0 ELSE ROUND((SUM(k.total_clicks) * 100.0 / SUM(k.total_win))::numeric,2)
            END AS totalCtr
            FROM kibana_formula k
            LEFT JOIN campaigns c ON c.id = k.campaign_id WHERE DATE BETWEEN :startDate AND :endDate and k.exchange=:exchangeName
            group by k.date,k.exchange,k.campaign_id
            """, nativeQuery = true)
    List<CampaignResponseData> findAllExchangeNameBasedResponse(Date startDate, Date endDate, String exchangeName);

    @Query(value = """
        SELECT DATE(A.created_at) AS reportDate,A.creative_id AS creativeId,SUM(A.total_request) AS totalRequest,
          SUM(A.total_response) AS totalResponse,SUM(A.total_win) AS totalWin,MAX(B.name) AS name,
          MAX(B.type) AS type,SUM(A.clicks) AS totalClicks,MAX(CP.price) AS price,MAX(G.rate) AS rate
      FROM kibana_creatives_report A
      LEFT JOIN creatives B ON A.creative_id = B.creatives_id
      LEFT JOIN banners BA ON A.creative_id = BA.creatives_id
      LEFT JOIN banner_videos BV ON A.creative_id = BV.creatives_id
      LEFT JOIN banner_natives BN ON A.creative_id = BN.creatives_id
      LEFT JOIN banner_audios BAU ON A.creative_id = BAU.creatives_id
      LEFT JOIN campaigns CP ON CP.id = COALESCE(BA.campaign_id, BV.campaign_id, BN.campaign_id, BAU.campaign_id)
      LEFT JOIN groups G ON G.group_id = CP.group_id
      WHERE A.creative_id IN (SELECT creatives_id FROM banners WHERE campaign_id = :campaignId
      UNION SELECT creatives_id FROM banner_audios WHERE campaign_id = :campaignId
      UNION SELECT creatives_id FROM banner_natives WHERE campaign_id = :campaignId
      UNION SELECT creatives_id FROM banner_videos WHERE campaign_id = :campaignId)
      AND DATE(A.created_at) BETWEEN :startDate AND :endDate AND A.exchange_name = :exchangeName
      GROUP BY DATE(A.created_at), A.creative_id
      ORDER BY DATE(A.created_at),A.creative_id;
            """, nativeQuery = true)
    List<CampaignAllAds> findCampaignAllAds(Date startDate, Date endDate, String exchangeName, Long campaignId);

    @Query(value = """

        SELECT k.date,k.campaign_id AS campaignId,MAX(c.name) AS campaignName,k.exchange AS exchangeName,
             k.country AS country,k.adz_type AS adzType,COALESCE(SUM(k.wins_docs), 0)::bigint AS totalImpressions
          FROM kibana_country_city k
          LEFT JOIN campaigns c ON c.id = k.campaign_id
          WHERE k.campaign_id = :campaignId AND k.date BETWEEN :startDate AND :endDate AND k.exchange = :exchangeName
          GROUP BY k.date,k.campaign_id,k.exchange,k.country,k.adz_type
          ORDER BY k.date,totalImpressions DESC;
            """, nativeQuery = true)
    List<CampaignCountryCityData> findCampaignCountryCityData(Date startDate, Date endDate, String exchangeName, Long campaignId);
}

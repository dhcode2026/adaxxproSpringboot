package com.adz.adzimpression.repository;


import com.adz.adzimpression.model.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SpendRevenueRepository extends JpaRepository<Campaign, Long> {

    @Query(value = """

        SELECT kfa.exchange,SUM(kfa.total_win) AS total_win,SUM(kfa.total_clicks) AS total_clicks,SUM((kfa.total_win / 1000.0) * cm.price) AS revenue,
            SUM((kfa.total_win / 1000.0) * kfa.media_ecpm) AS media_spend,SUM((kfa.total_win / 1000.0) * kfa.platform_ecpm) AS platform_spend,
            SUM((kfa.total_win / 1000.0) * kfa.media_ecpm) + SUM((kfa.total_win / 1000.0) * kfa.platform_ecpm) AS total_spend
        FROM public.kibana_formula kfa
        LEFT JOIN campaigns cm ON cm.id = kfa.campaign_id
        WHERE kfa.date BETWEEN CAST(:startDate AS date) AND CAST(:endDate AS date)
        GROUP BY kfa.exchange ORDER BY kfa.exchange;
                 """,nativeQuery = true)

    List<Object[]> findSpendRevenue(@Param("startDate") String startDate, @Param("endDate") String endDate);

    @Query(value = """
SELECT
    B.campaign_id AS campaign_id, cm.name AS campaign_name, B.exchange, SUM(B.total_win) AS total_win, SUM(B.total_clicks) AS total_clicks,
    SUM((B.total_win / 1000.0) * B.media_ecpm) AS media_spend, SUM((B.total_win / 1000.0) * B.platform_ecpm) AS platform_spend,
    SUM((B.total_win / 1000.0) * (B.media_ecpm + B.platform_ecpm)) AS total_spend, SUM((B.total_win / 1000.0) * cm.price) AS revenue
FROM kibana_formula B
LEFT JOIN campaigns cm ON cm.id = B.campaign_id
WHERE B.date BETWEEN CAST(:startDate AS date) AND CAST(:endDate AS date) and B.exchange=:exchangeName
GROUP BY B.campaign_id, cm.name, B.exchange
ORDER BY cm.name, B.exchange;
""", nativeQuery = true)
    List<Object[]> findCampaignSpendRevenue(@Param("startDate") String startDate, @Param("endDate") String endDate, @Param("exchangeName") String exchangeName);

    @Query(value = """

        WITH campaign_rates AS ( SELECT campaign_id,exchange,SUM((total_win / 1000.0) * media_ecpm) AS campaign_media_spend,
            SUM((total_win / 1000.0) * platform_ecpm) AS campaign_platform_spend,SUM(total_win) AS campaign_total_win
        FROM kibana_formula
        WHERE campaign_id = :campaignId AND date BETWEEN CAST(:startDate AS date) AND CAST(:endDate AS date) AND exchange = :exchangeName
        GROUP BY campaign_id, exchange)
    SELECT A.creative_id AS creativeId,MAX(B.name) AS name,MAX(B.type) AS type,
        SUM(A.total_win) AS totalWin,SUM(A.clicks) AS totalClicks,(SUM(A.total_win) / 1000.0) * MAX(CP.price) AS revenue,
        SUM(A.total_win) * (MAX(CR.campaign_media_spend) / NULLIF(MAX(CR.campaign_total_win), 0)) AS media_spend,
        SUM(A.total_win) * (MAX(CR.campaign_platform_spend) / NULLIF(MAX(CR.campaign_total_win), 0)) AS platform_spend,
        SUM(A.total_win) * ((MAX(CR.campaign_media_spend) + MAX(CR.campaign_platform_spend)) / NULLIF(MAX(CR.campaign_total_win), 0)
        ) AS total_spend,MAX(CP.price) AS price
    FROM kibana_creatives_report AS A
    LEFT JOIN creatives AS B ON A.creative_id = B.creatives_id
    LEFT JOIN ( SELECT creatives_id, campaign_id FROM banners
        UNION ALL
        SELECT creatives_id, campaign_id FROM banner_videos
        UNION ALL
        SELECT creatives_id, campaign_id FROM banner_natives
        UNION ALL
        SELECT creatives_id, campaign_id FROM banner_audios
    ) AS CRJ ON CRJ.creatives_id = A.creative_id
    LEFT JOIN campaigns AS CP ON CP.id = CRJ.campaign_id
    LEFT JOIN campaign_rates AS CR ON CR.campaign_id = CRJ.campaign_id AND CR.exchange = A.exchange_name
    
    WHERE A.creative_id IN (SELECT creatives_id FROM banners WHERE campaign_id = :campaignId
        UNION
        SELECT creatives_id FROM banner_audios WHERE campaign_id = :campaignId
        UNION
        SELECT creatives_id FROM banner_natives WHERE campaign_id = :campaignId
        UNION
        SELECT creatives_id FROM banner_videos WHERE campaign_id = :campaignId )
    AND DATE(A.created_at) BETWEEN CAST(:startDate AS date) AND CAST(:endDate AS date) AND A.exchange_name = :exchangeName GROUP BY A.creative_id
    """,nativeQuery = true)

    List<Object[]> findCreativeSpendRevenue(@Param("startDate") String startDate, @Param("endDate") String endDate, @Param("exchangeName") String exchangeName, @Param("campaignId") Long campaignId);
}
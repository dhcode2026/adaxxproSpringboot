package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaCountryCity;
import com.adz.adzimpression.payload.impressionctr.CreativeImpCtrData;
import com.adz.adzimpression.payload.impressionctr.ImpressionCtrData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface ImpressionCtrRepository extends JpaRepository<KibanaCountryCity, Long> {

    @Query(value = """
            WITH wins AS (
                SELECT exchange_name AS exchange,SUM(total_win) AS total_win
                FROM kibana_creatives_report
                WHERE created_at >= :startDate AND created_at < :endDate
                GROUP BY exchange_name
            ),
            clicks AS (
                SELECT exchange,SUM(creative_clicks) AS total_clicks
                FROM kibana_country_clicks
                WHERE created_at >= :startDate AND created_at < :endDate
                GROUP BY exchange
            )
            SELECT COALESCE(w.exchange, c.exchange) AS exchange,
                   COALESCE(w.total_win, 0) AS total_win,
                   COALESCE(c.total_clicks, 0) AS clicks,
                   CASE WHEN COALESCE(w.total_win, 0) = 0 THEN 0::numeric
                        ELSE ROUND((COALESCE(c.total_clicks, 0) * 100.0 / COALESCE(w.total_win, 0))::numeric, 2)
                   END AS total_ctr
            FROM wins w FULL OUTER JOIN clicks c ON w.exchange = c.exchange
            ORDER BY total_win DESC
            """, nativeQuery = true)
    List<ImpressionCtrData> findExchangeWiseImpressionCtr(@Param("startDate") Date startDate,
            @Param("endDate") Date endDate);

    @Query(value = """
            WITH wins AS (
                SELECT creative_id,SUM(total_win) AS total_win
                FROM kibana_creatives_report
                WHERE created_at >= :startDate AND created_at < :endDate
                  AND exchange_name = :exchangeName
                GROUP BY creative_id
            ),
            clicks AS (
                SELECT country,creative_id,SUM(creative_clicks) AS total_clicks
                FROM kibana_country_clicks
                WHERE created_at >= :startDate AND created_at < :endDate
                  AND exchange = :exchangeName
                GROUP BY country, creative_id
            ),
            creative_country_map AS (
                SELECT DISTINCT country, creative_id
                FROM kibana_country_clicks
                WHERE created_at >= :startDate AND created_at < :endDate
                  AND exchange = :exchangeName
            ),
            combined AS (
                SELECT COALESCE(c.country, m.country) AS country,
                       COALESCE(w.creative_id, c.creative_id) AS creative_id,
                       COALESCE(w.total_win, 0) AS total_win,
                       COALESCE(c.total_clicks, 0) AS total_clicks
                FROM wins w
                FULL OUTER JOIN clicks c ON w.creative_id = c.creative_id::bigint
                LEFT JOIN creative_country_map m ON w.creative_id = m.creative_id::bigint
            )
            SELECT country,
                   SUM(total_win) AS total_win,
                   SUM(total_clicks) AS clicks,
                   CASE WHEN SUM(total_win) = 0 THEN 0::numeric
                        ELSE ROUND((SUM(total_clicks) * 100.0 / SUM(total_win))::numeric, 2)
                   END AS total_ctr
            FROM combined
            WHERE country IS NOT NULL
            GROUP BY country
            ORDER BY total_win DESC
            """, nativeQuery = true)
    List<ImpressionCtrData> findCountryWiseImpressionCtr(@Param("startDate") Date startDate,
            @Param("endDate") Date endDate, @Param("exchangeName") String exchangeName);

    @Query(value = """
            WITH wins AS (
                SELECT creative_id,SUM(total_win) AS total_win
                FROM kibana_creatives_report
                WHERE created_at >= :startDate AND created_at < :endDate
                  AND exchange_name = :exchangeName
                GROUP BY creative_id
            ),
            clicks AS (
                SELECT campaign_id,creative_id,SUM(creative_clicks) AS total_clicks
                FROM kibana_country_clicks
                WHERE created_at >= :startDate AND created_at < :endDate
                  AND exchange = :exchangeName AND country = :country
                GROUP BY campaign_id, creative_id
            ),
            creative_campaign_map AS (
                SELECT DISTINCT campaign_id, creative_id
                FROM kibana_country_clicks
                WHERE created_at >= :startDate AND created_at < :endDate
                  AND exchange = :exchangeName AND country = :country
            ),
            combined AS (
                SELECT COALESCE(c.campaign_id, m.campaign_id) AS campaign_id,
                       COALESCE(w.creative_id, c.creative_id) AS creative_id,
                       COALESCE(w.total_win, 0) AS total_win,
                       COALESCE(c.total_clicks, 0) AS total_clicks
                FROM wins w
                FULL OUTER JOIN clicks c ON w.creative_id = c.creative_id::bigint
                LEFT JOIN creative_campaign_map m ON w.creative_id = m.creative_id::bigint
            )
            SELECT cb.campaign_id,
                   cp.name AS campaign_name,
                   SUM(cb.total_win) AS total_win,
                   SUM(cb.total_clicks) AS clicks,
                   CASE WHEN SUM(cb.total_win) = 0 THEN 0::numeric
                        ELSE ROUND((SUM(cb.total_clicks) * 100.0 / SUM(cb.total_win))::numeric, 2)
                   END AS total_ctr
            FROM combined cb
            LEFT JOIN campaigns cp ON cp.id = cb.campaign_id
            WHERE cb.campaign_id IS NOT NULL
            GROUP BY cb.campaign_id, cp.name
            ORDER BY cb.campaign_id
            """, nativeQuery = true)
    List<ImpressionCtrData> findCampaignWiseImpressionCtr(@Param("startDate") Date startDate,
            @Param("endDate") Date endDate, @Param("exchangeName") String exchangeName,
            @Param("country") String country);

    @Query(value = """
            WITH wins AS (
                SELECT creative_id,SUM(total_win) AS total_win
                FROM kibana_creatives_report
                WHERE created_at >= :startDate AND created_at < :endDate
                  AND exchange_name = :exchangeName
                GROUP BY creative_id
            ),
            clicks AS (
                SELECT creative_id,SUM(creative_clicks) AS total_clicks
                FROM kibana_country_clicks
                WHERE created_at >= :startDate AND created_at < :endDate
                  AND exchange = :exchangeName AND country = :country AND campaign_id = :campaignId
                GROUP BY creative_id
            )
            SELECT COALESCE(w.creative_id, c.creative_id) AS creative_id,
                   cr.name AS ads_name,
                   COALESCE(w.total_win, 0) AS total_win,
                   COALESCE(c.total_clicks, 0) AS clicks,
                   CASE WHEN COALESCE(w.total_win, 0) = 0 THEN 0::numeric
                        ELSE ROUND((COALESCE(c.total_clicks, 0) * 100.0 / COALESCE(w.total_win, 0))::numeric, 2)
                   END AS total_ctr
            FROM wins w
            FULL OUTER JOIN clicks c ON w.creative_id = c.creative_id::bigint
            LEFT JOIN creatives cr ON cr.creatives_id = COALESCE(w.creative_id, c.creative_id)::bigint
            ORDER BY creative_id
            """, nativeQuery = true)
    List<ImpressionCtrData> findAdsWiseImpressionCtr(@Param("startDate") Date startDate, @Param("endDate") Date endDate,
            @Param("exchangeName") String exchangeName, @Param("country") String country,
            @Param("campaignId") Long campaignId);
}

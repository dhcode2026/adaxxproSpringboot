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

            WITH kfa_agg AS (
              SELECT campaign_id,
                  LOWER(exchange) AS exchange,
                  SUM(total_spend) AS total_spend,
                  SUM(conversion) AS total_conversions,
                  SUM((total_win / 1000.0) * (ecpm - (ecpm * platform_margin))) AS media_spend_revenue
              FROM kibana_formula_archive
              WHERE date BETWEEN CAST(:startdate AS date) AND CAST(:enddate AS date)
              GROUP BY campaign_id, LOWER(exchange)
          ),
          
          kcr_agg AS (
              SELECT
                  b.campaign_id,
                  LOWER(kcr.exchange_name)                                                    AS exchange,
                  kcr.creative_id,
                  'banner'                                                                    AS adz_type,
                  b.id                                                                        AS ad_id,
                  b.name                                                                      AS ad_name,
                  SUM(kcr.total_win)                                                          AS creative_wins
              FROM kibana_creatives_report kcr
              JOIN banners b
                  ON b.creatives_id = kcr.creative_id
              WHERE kcr.creative_id IS NOT NULL
              GROUP BY b.campaign_id, LOWER(kcr.exchange_name), kcr.creative_id, b.id, b.name
          
              UNION ALL
          
              SELECT
                  bv.campaign_id,
                  LOWER(kcr.exchange_name),
                  kcr.creative_id,
                  'video',
                  bv.id,
                  bv.name,
                  SUM(kcr.total_win)
              FROM kibana_creatives_report kcr
              JOIN banner_videos bv
                  ON bv.creatives_id = kcr.creative_id
              WHERE kcr.creative_id IS NOT NULL
              GROUP BY bv.campaign_id, LOWER(kcr.exchange_name), kcr.creative_id, bv.id, bv.name
          
              UNION ALL
          
              SELECT
                  ba.campaign_id,
                  LOWER(kcr.exchange_name),
                  kcr.creative_id,
                  'audio',
                  ba.id,
                  ba.name,
                  SUM(kcr.total_win)
              FROM kibana_creatives_report kcr
              JOIN banner_audios ba
                  ON ba.creatives_id = kcr.creative_id
              WHERE kcr.creative_id IS NOT NULL
              GROUP BY ba.campaign_id, LOWER(kcr.exchange_name), kcr.creative_id, ba.id, ba.name
          
              UNION ALL
          
              SELECT
                  bn.campaign_id,
                  LOWER(kcr.exchange_name),
                  kcr.creative_id,
                  'native',
                  bn.id,
                  bn.name,
                  SUM(kcr.total_win)
              FROM kibana_creatives_report kcr
              JOIN banner_natives bn
                  ON bn.creatives_id = kcr.creative_id
              WHERE kcr.creative_id IS NOT NULL
              GROUP BY bn.campaign_id, LOWER(kcr.exchange_name), kcr.creative_id, bn.id, bn.name
          ),
          
          kcr_campaign_wins AS (
              SELECT
                  campaign_id,
                  exchange,
                  SUM(creative_wins)                                                          AS total_creative_wins
              FROM kcr_agg
              GROUP BY campaign_id, exchange
          ),
          
          kcc_country AS (
              SELECT
                  campaign_id,
                  LOWER(exchange)                                                             AS exchange,
                  creative_id,
                  STRING_AGG(DISTINCT country, ', ' ORDER BY country)                        AS countries
              FROM kibana_country_city
              WHERE date BETWEEN CAST(:startdate AS date) AND CAST(:enddate AS date)
                AND creative_id IS NOT NULL
              GROUP BY campaign_id, LOWER(exchange), creative_id
          ),
          
          base AS (
              SELECT
                  kcr.exchange,
                  kcc.countries                                                               AS country,
                  c.id                                                                        AS campaign_id,
                  c.name                                                                      AS campaign_name,
                  kcr.adz_type                                                                AS ad_type,
                  kcr.ad_id,
                  kcr.ad_name,
                  CASE
                      WHEN cw.total_creative_wins > 0
                      THEN ROUND((kcr.creative_wins::numeric / cw.total_creative_wins * ka.total_spend)::numeric, 6)
                      ELSE 0
                  END                                                                         AS total_spend,
                  CASE
                      WHEN cw.total_creative_wins > 0
                      THEN ROUND((kcr.creative_wins::numeric / cw.total_creative_wins * ka.media_spend_revenue)::numeric, 6)
                      ELSE 0
                  END                                                                         AS media_spend_revenue,
                  CASE
                      WHEN cw.total_creative_wins > 0
                      THEN ROUND((kcr.creative_wins::numeric / cw.total_creative_wins * ka.total_conversions)::numeric, 6)
                      ELSE 0
                  END                                                                         AS total_conversions
              FROM kcr_agg kcr
              JOIN campaigns c
                  ON  c.id           = kcr.campaign_id
              JOIN kfa_agg ka
                  ON  ka.campaign_id = kcr.campaign_id
                  AND ka.exchange    = kcr.exchange
              JOIN kcr_campaign_wins cw
                  ON  cw.campaign_id = kcr.campaign_id
                  AND cw.exchange    = kcr.exchange
              LEFT JOIN kcc_country kcc
                  ON  kcc.campaign_id = kcr.campaign_id
                  AND kcc.exchange    = kcr.exchange
                  AND kcc.creative_id = kcr.creative_id
          )
          SELECT
              exchange,
              country,
              campaign_id,
              campaign_name,
              ad_type,
              ad_id,
              ad_name,
              total_spend,
              media_spend_revenue                                                             AS revenue,
              total_conversions,
              CASE WHEN total_conversions > 0
                  THEN ROUND((total_spend / total_conversions)::numeric, 4)
              END                                                                             AS cost_per_conversion,
              CASE WHEN total_conversions > 0
                  THEN ROUND((media_spend_revenue / total_conversions)::numeric, 4)
              END                                                                             AS revenue_per_conversion
          FROM base
          ORDER BY exchange, country, campaign_id, ad_type, ad_id;
                 """,nativeQuery = true)

    List<Object[]> findSpendRevenue(@Param("startdate") String startDate, @Param("enddate") String endDate);


    
}
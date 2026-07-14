package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaCountryCity;
import com.adz.adzimpression.payload.impressionctr.CreativeImpCtrData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

@Repository
public interface ImpressionCtrRepository extends JpaRepository<KibanaCountryCity, Long> {
    @Query(value = """

            WITH impressions AS (
                SELECT exchange, country, campaign_id,creative_id,
                SUM(wins_docs) AS totalImpressions
                FROM kibana_country_city
                WHERE date BETWEEN :startDate AND :endDate
                GROUP BY exchange, country, campaign_id, creative_id),
                clicks AS (
                SELECT campaign_id,SUM(total_clicks) AS totalClicks,SUM(conversion) AS totalConversion
                FROM kibana_formula_archive
                WHERE date BETWEEN :startDate AND :endDate GROUP BY campaign_id)
                
                SELECT i.exchange,i.country,i.campaign_id,cm.name AS campaign_name,i.creative_id,i.totalImpressions,
                COALESCE(c.totalClicks, 0) AS totalClicks, COALESCE(c.totalConversion, 0) AS totalConversion,
                CASE WHEN i.totalImpressions = 0 THEN 0 ELSE ROUND(COALESCE(c.totalClicks, 0) * 100.0 / i.totalImpressions, 2)
                END AS totalCtr
                FROM impressions i
                LEFT JOIN clicks c ON c.campaign_id = i.campaign_id
                LEFT JOIN campaigns cm ON cm.id = i.campaign_id;
     """, nativeQuery = true)
    List<CreativeImpCtrData> impressionByCreative(Date startDate, Date endDate);
}
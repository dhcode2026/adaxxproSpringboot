//package com.adz.adzimpression.repository;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//import com.adz.adzimpression.model.OneTimeReport;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//@Repository
//public interface OneTimeReportRepository extends JpaRepository<OneTimeReport, Long> {
//
//    @Query(value = """
//
//           SELECT a.id,a.name,a.ad_domain,a.page_position,b.impressions_won,b.total_clicks,b.ctr,
//            Sum(b.total_spend)as totalspend,Sum(b.media_spend) as mediaspend,Sum(b.conversion) as conversion,
//             v.start_count_sum,v.percent25_sum,v.percent50_sum,v.percent75_sum,v.complete_count_sum
//           FROM campaigns AS a
//          LEFT JOIN kibana_formula_archive AS b ON a.id = b.campaign_id
//             AND b.created_at BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
//          LEFT JOIN kibana_formula AS c ON c.campaign_id = a.id
//             AND c.created_at BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
//          LEFT JOIN (
//             SELECT
//                 campaign_id, SUM(start_count) AS start_count_sum, SUM(percent25) AS percent25_sum,SUM(percent50) AS percent50_sum,
//                 SUM(percent75) AS percent75_sum,SUM(complete_count) AS complete_count_sum
//          FROM public.kibana_video_event_report
//          WHERE created_at BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
//          GROUP BY campaign_id) AS v ON v.campaign_id = a.id
//          WHERE a.id IN (:campaignIds)
//          GROUP BY a.id,a.name,a.ad_domain,a.page_position,a.campaign_type,b.impressions_won,b.total_clicks,b.ctr,c.media_spend,
//                 v.start_count_sum,v.percent25_sum,v.percent50_sum,v.percent75_sum,v.complete_count_sum;
//    """,
//            nativeQuery = true
//    )
//    List<Object[]> getCampaignReportData(
//            @Param("campaignIds") List<Integer> campaignIds,
//            @Param("startDate") String startDate,
//            @Param("endDate") String endDate);
//
//    @Query(value = """
//            SELECT
//                camp.id AS campaign_id,
//                a.creatives_id,
//                a.name,
//                a.type AS creative_type,
//                c.total_win,
//                v.start_count_sum,
//                v.percent25_sum,
//                v.percent50_sum,
//                v.percent75_sum,
//                v.complete_count_sum,
//            	d.media_spend,
//            	d.conversion,
//            	d.total_win,
//            	d.total_clicks,
//            	d.impressions_won
//            FROM campaigns AS camp
//            JOIN creatives AS a
//                ON a.creatives_id = ANY(camp.linked_ads)
//            LEFT JOIN banners AS b
//                ON a.creatives_id = b.creatives_id
//            LEFT JOIN banner_audios AS ba
//                ON a.creatives_id = ba.creatives_id
//            LEFT JOIN banner_natives AS bn
//                ON a.creatives_id = bn.creatives_id
//            LEFT JOIN banner_videos AS bv
//                ON a.creatives_id = bv.creatives_id
//            LEFT JOIN kibana_creatives_report AS c
//                ON c.creative_id = a.creatives_id
//                AND c.created_at::date BETWEEN CAST(:startDate AS DATE)
//                                 AND CAST(:endDate AS DATE)
//            LEFT JOIN kibana_formula_archive AS d
//            	ON a.campaign_id=d.campaign_id
//            LEFT JOIN (
//                SELECT
//                    campaign_id,
//                    SUM(start_count) AS start_count_sum,
//                    SUM(percent25) AS percent25_sum,
//                    SUM(percent50) AS percent50_sum,
//                    SUM(percent75) AS percent75_sum,
//                    SUM(complete_count) AS complete_count_sum
//                FROM public.kibana_video_event_report
//                WHERE created_at::date BETWEEN CAST(:startDate AS DATE)
//                                 AND CAST(:endDate AS DATE)
//                GROUP BY campaign_id
//            ) AS v
//                ON v.campaign_id = camp.id
//            WHERE camp.id IN (:campaignIds);
//    """, nativeQuery = true)
//    List<Object[]> getCreativeReportData(
//            @Param("campaignIds") List<Integer> campaignIds,
//            @Param("startDate") String startDate,
//            @Param("endDate") String endDate);
//
//    @Query(value = """
//            SELECT camp.id AS campaign_id,a.creatives_id,
//                a.name,
//                a.type AS creative_type,
//                b.height,
//                b.width,
//                bv.vast_video_height,
//                bv.vast_video_width,
//                c.total_win,
//                v.start_count_sum,
//                v.percent25_sum,
//                v.percent50_sum,
//                v.percent75_sum,
//                v.complete_count_sum,
//            	d.media_spend,
//            	d.conversion,
//            	d.total_win,
//            	d.total_clicks,
//            	d.impressions_won
//            FROM campaigns AS camp
//            JOIN creatives AS a
//                ON a.creatives_id = ANY(camp.linked_ads)
//            LEFT JOIN banners AS b
//                ON a.creatives_id = b.creatives_id
//            LEFT JOIN banner_audios AS ba
//                ON a.creatives_id = ba.creatives_id
//            LEFT JOIN banner_natives AS bn
//                ON a.creatives_id = bn.creatives_id
//            LEFT JOIN banner_videos AS bv
//                ON a.creatives_id = bv.creatives_id
//            LEFT JOIN kibana_creatives_report AS c
//                ON c.creative_id = a.creatives_id
//                AND c.created_at::date BETWEEN CAST(:startDate AS DATE)
//                                 AND CAST(:endDate AS DATE)
//            LEFT JOIN kibana_formula_archive AS d
//            	ON a.campaign_id=d.campaign_id
//            LEFT JOIN (
//                SELECT
//                    campaign_id,
//                    SUM(start_count) AS start_count_sum,
//                    SUM(percent25) AS percent25_sum,
//                    SUM(percent50) AS percent50_sum,
//                    SUM(percent75) AS percent75_sum,
//                    SUM(complete_count) AS complete_count_sum
//                FROM public.kibana_video_event_report
//                WHERE created_at::date BETWEEN CAST(:startDate AS DATE)
//                                 AND CAST(:endDate AS DATE)
//                GROUP BY campaign_id
//            ) AS v
//                ON v.campaign_id = camp.id
//            WHERE camp.id IN (:campaignIds);
//    """, nativeQuery = true)
//    List<Object[]> getAdsSizeReportData(
//            @Param("campaignIds") List<Integer> campaignIds,
//            @Param("startDate") String startDate,
//            @Param("endDate") String endDate);
//
//    List<OneTimeReport> findByUserIdOrderByCreatedTimeDesc(Long userId);
//
//    List<OneTimeReport> findByExpireTimeBeforeAndStatusNot(LocalDateTime time, String status);
//}
//


package com.adz.adzimpression.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.adz.adzimpression.model.OneTimeReport;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OneTimeReportRepository extends JpaRepository<OneTimeReport, Long> {

    @Query(value = """
   SELECT a.id,a.name,a.ad_domain,a.page_position,b.impressions_won,b.total_clicks,b.ctr,
   MAX(b.total_spend),c.media_spend,MAX(b.conversion),v.start_count_sum,v.percent25_sum,
   v.percent50_sum,v.percent75_sum,v.complete_count_sum
   FROM campaigns AS a LEFT JOIN kibana_formula_archive AS b
   ON a.id = b.campaign_id AND b.created_at BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
   LEFT JOIN kibana_formula AS c ON c.campaign_id = a.id AND c.created_at  BETWEEN CAST(:startDate AS DATE)
   AND CAST(:endDate AS DATE)
   LEFT JOIN ( SELECT campaign_id,SUM(start_count) AS start_count_sum,SUM(percent25) AS percent25_sum,
   SUM(percent50) AS percent50_sum,SUM(percent75) AS percent75_sum,SUM(complete_count) AS complete_count_sum
   FROM public.kibana_video_event_report WHERE created_at  BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
   GROUP BY campaign_id ) AS v ON v.campaign_id = a.id WHERE a.id IN (:campaignIds)
   GROUP BY a.id,a.name,a.ad_domain,a.page_position,a.campaign_type,b.impressions_won,b.total_clicks,b.ctr,
   c.media_spend,v.start_count_sum,v.percent25_sum,v.percent50_sum,v.percent75_sum,v.complete_count_sum;
    """, nativeQuery = true)
    List<Object[]> getCampaignReportData(@Param("campaignIds") List<Integer> campaignIds,@Param("startDate") String startDate,@Param("endDate") String endDate);

    @Query(value = """
    SELECT camp.id AS campaign_id,a.creatives_id,a.name,a.type AS creative_type,c.total_win,v.start_count_sum,
    v.percent25_sum,v.percent50_sum,v.percent75_sum,v.complete_count_sum,d.media_spend,d.conversion,
    d.total_win,d.total_clicks,d.impressions_won
    FROM campaigns AS camp JOIN creatives AS a ON a.creatives_id = ANY(camp.linked_ads)
    LEFT JOIN banners AS b ON a.creatives_id = b.creatives_id
    LEFT JOIN banner_audios AS ba ON a.creatives_id = ba.creatives_id
    LEFT JOIN banner_natives AS bn ON a.creatives_id = bn.creatives_id
    LEFT JOIN banner_videos AS bv ON a.creatives_id = bv.creatives_id
    LEFT JOIN kibana_creatives_report AS c ON c.creative_id = a.creatives_id
    AND c.created_at::date BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
    LEFT JOIN kibana_formula_archive AS d ON a.campaign_id=d.campaign_id 
    LEFT JOIN (SELECT campaign_id,SUM(start_count) AS start_count_sum,SUM(percent25) AS percent25_sum,
    SUM(percent50) AS percent50_sum,SUM(percent75) AS percent75_sum,SUM(complete_count) AS complete_count_sum
    FROM public.kibana_video_event_report WHERE created_at::date BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
    GROUP BY campaign_id ) AS v ON v.campaign_id = camp.id WHERE camp.id IN (:campaignIds);
    """, nativeQuery = true)
    List<Object[]> getCreativeReportData(@Param("campaignIds") List<Integer> campaignIds,@Param("startDate") String startDate,@Param("endDate") String endDate);

    @Query(value = """
            SELECT camp.id AS campaign_id,a.creatives_id,a.name,a.type AS creative_type,b.height,b.width,
            bv.vast_video_height,bv.vast_video_width,c.total_win,v.start_count_sum,v.percent25_sum,
            v.percent50_sum,v.percent75_sum,v.complete_count_sum,d.media_spend,d.conversion,d.total_win,
            d.total_clicks,d.impressions_won FROM campaigns AS camp
            JOIN creatives AS a ON a.creatives_id = ANY(camp.linked_ads)
            LEFT JOIN banners AS b ON a.creatives_id = b.creatives_id
            LEFT JOIN banner_audios AS ba ON a.creatives_id = ba.creatives_id
            LEFT JOIN banner_natives AS bn ON a.creatives_id = bn.creatives_id
            LEFT JOIN banner_videos AS bv ON a.creatives_id = bv.creatives_id
            LEFT JOIN kibana_creatives_report AS c ON c.creative_id = a.creatives_id
            AND c.created_at::date BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
            LEFT JOIN kibana_formula_archive AS d ON a.campaign_id=d.campaign_id 
            LEFT JOIN (SELECT campaign_id,SUM(start_count) AS start_count_sum,SUM(percent25) AS percent25_sum,
            SUM(percent50) AS percent50_sum,SUM(percent75) AS percent75_sum,SUM(complete_count) AS complete_count_sum
            FROM public.kibana_video_event_report WHERE created_at::date BETWEEN CAST(:startDate AS DATE)
            AND CAST(:endDate AS DATE) GROUP BY campaign_id ) AS v ON v.campaign_id = camp.id
            WHERE camp.id IN (:campaignIds);
    """, nativeQuery = true)
    List<Object[]> getAdsSizeReportData(@Param("campaignIds") List<Integer> campaignIds,@Param("startDate") String startDate,@Param("endDate") String endDate);

    @Query(value = """
            WITH win_cte AS (
                SELECT campaign_id, country, creative_id, SUM(wins_docs) AS total_win
                FROM kibana_country_city
                WHERE date BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
                GROUP BY campaign_id, country, creative_id
            ),
            clicks_cte AS (
                SELECT campaign_id, country, creative_id, SUM(creative_clicks) AS clicks
                FROM kibana_country_clicks
                WHERE created_at::date BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
                GROUP BY campaign_id, country, creative_id
            ),
            report_cte AS (
                SELECT creative_id,
                       SUM(total_request)  AS total_request,
                       SUM(total_response) AS total_response
                FROM kibana_creatives_report
                WHERE created_at::date BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
                GROUP BY creative_id
            )
            SELECT
                w.campaign_id,
                camp.name                          AS campaign_name,
                w.country,
                COALESCE(SUM(r.total_request), 0)  AS request,
                COALESCE(SUM(r.total_response), 0) AS response,
                COALESCE(SUM(w.total_win), 0)      AS total_win,
                COALESCE(SUM(c.clicks), 0)         AS clicks
            FROM win_cte w
            LEFT JOIN clicks_cte c
                ON c.campaign_id = w.campaign_id
               AND c.country     = w.country
               AND c.creative_id = w.creative_id
            LEFT JOIN report_cte r
                ON r.creative_id = w.creative_id
            LEFT JOIN campaigns camp
                ON camp.id = w.campaign_id
            WHERE w.campaign_id IN (:campaignIds)
            GROUP BY w.campaign_id, camp.name, w.country
            ORDER BY w.campaign_id, w.country;
    """, nativeQuery = true)
    List<Object[]> getCountryReportData(
            @Param("campaignIds") List<Integer> campaignIds,
            @Param("startDate") String startDate,
            @Param("endDate") String endDate);

    @Query(value = """
            WITH win_cte AS (
                SELECT
                    campaign_id,
                    country,
                    INITCAP(TRIM(city)) AS city,  
                    creative_id,
                    SUM(wins_docs) AS total_win
                FROM kibana_country_city
                WHERE date BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
                GROUP BY campaign_id, country, INITCAP(TRIM(city)), creative_id
            ),
            clicks_cte AS (
                SELECT campaign_id, country, creative_id, SUM(creative_clicks) AS clicks
                FROM kibana_country_clicks
                WHERE created_at::date BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
                GROUP BY campaign_id, country, creative_id
            ),
            report_cte AS (
                SELECT creative_id,
                       SUM(total_request)  AS total_request,
                       SUM(total_response) AS total_response
                FROM kibana_creatives_report
                WHERE created_at::date BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
                GROUP BY creative_id
            )
            SELECT
                w.campaign_id,
                camp.name                          AS campaign_name,
                w.country,
                w.city,
                COALESCE(SUM(r.total_request), 0)  AS request,
                COALESCE(SUM(r.total_response), 0) AS response,
                COALESCE(SUM(w.total_win), 0)      AS total_win,
                COALESCE(SUM(c.clicks), 0)         AS clicks
            FROM win_cte w
            LEFT JOIN clicks_cte c
                ON c.campaign_id = w.campaign_id
               AND c.country     = w.country
               AND c.creative_id = w.creative_id
            LEFT JOIN report_cte r
                ON r.creative_id = w.creative_id
            LEFT JOIN campaigns camp
                ON camp.id = w.campaign_id
            WHERE w.campaign_id IN (:campaignIds)
            GROUP BY w.campaign_id, camp.name, w.country, w.city
            ORDER BY w.campaign_id, w.country, w.city;
    """, nativeQuery = true)
    List<Object[]> getCityReportData(
            @Param("campaignIds") List<Integer> campaignIds,
            @Param("startDate") String startDate,
            @Param("endDate") String endDate);

    @Query(value = """
            SELECT
                t.campaign_id,
                c.name AS campaign_name,
                t.kibana_device_type_id,
                CASE t.kibana_device_type_id
                    WHEN 0 THEN 'Unknown'
                    WHEN 1 THEN 'Mobile/Tablet (legacy)'
                    WHEN 2 THEN 'Desktop / Laptop'
                    WHEN 3 THEN 'Smart TV / Connected TV'
                    WHEN 4 THEN 'Android Phone / iPhone'
                    WHEN 5 THEN 'Android Tablet / iPad'
                    WHEN 6 THEN 'Gaming Console, Smart Speaker, IoT Device'
                    WHEN 7 THEN 'Set-Top Box'
                    ELSE 'Unknown Device Type'
                END AS device_type_name,
                SUM(t.clicks)    AS impressions,
                SUM(t.requests)  AS requests,
                SUM(t.responses) AS responses,
                SUM(t.wins)      AS wins
            FROM kibana_device_type_report t
            INNER JOIN campaigns c
                ON c.id = t.campaign_id
            WHERE t.date >= CAST(:startDate AS DATE)
              AND t.date <= CAST(:endDate AS DATE)
              AND t.campaign_id IN (:campaignIds)
            GROUP BY
                t.campaign_id,
                c.name,
                t.kibana_device_type_id
            ORDER BY
                t.campaign_id,
                t.kibana_device_type_id;
    """, nativeQuery = true)
    List<Object[]> getDeviceTypeReportData(
            @Param("campaignIds") List<Integer> campaignIds,
            @Param("startDate") String startDate,
            @Param("endDate") String endDate);

    Page<OneTimeReport> findByUserIdOrderByCreatedTimeDesc(Long userId, Pageable pageable);

    List<OneTimeReport> findByExpireTimeBeforeAndStatusNot(LocalDateTime time, String status);
}


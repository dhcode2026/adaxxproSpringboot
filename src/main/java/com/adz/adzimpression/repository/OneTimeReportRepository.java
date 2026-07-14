package com.adz.adzimpression.repository;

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

           SELECT
                a.id,
                a.name,
                a.ad_domain,
                a.page_position,
                b.impressions_won,
                b.total_clicks,
                b.ctr,
                MAX(b.total_spend),
                c.media_spend,
                MAX(b.conversion),
                v.start_count_sum,
                v.percent25_sum,
                v.percent50_sum,
                v.percent75_sum,
                v.complete_count_sum
            
            FROM campaigns AS a
            
            LEFT JOIN kibana_formula_archive AS b
                ON a.id = b.campaign_id
                AND b.created_at BETWEEN CAST(:startDate AS DATE)
                                 AND CAST(:endDate AS DATE)
            
            LEFT JOIN kibana_formula AS c
                ON c.campaign_id = a.id
                AND c.created_at  BETWEEN CAST(:startDate AS DATE)
                                 AND CAST(:endDate AS DATE)
            
            LEFT JOIN (
                SELECT\s
                    campaign_id,
            
                    SUM(start_count) AS start_count_sum,
                    SUM(percent25) AS percent25_sum,
                    SUM(percent50) AS percent50_sum,
                    SUM(percent75) AS percent75_sum,
                    SUM(complete_count) AS complete_count_sum
            
                FROM public.kibana_video_event_report
            
                WHERE created_at  BETWEEN CAST(:startDate AS DATE)
                                 AND CAST(:endDate AS DATE)
            
                GROUP BY campaign_id
            
            ) AS v
                ON v.campaign_id = a.id
            
                WHERE a.id IN (:campaignIds)
            
            GROUP BY
                a.id,
                a.name,
                a.ad_domain,
                a.page_position,
                a.campaign_type,
            
                b.impressions_won,
                b.total_clicks,
                b.ctr,
            
                c.media_spend,
            
                v.start_count_sum,
                v.percent25_sum,
                v.percent50_sum,
                v.percent75_sum,
                v.complete_count_sum;
    """,
            nativeQuery = true
    )
    List<Object[]> getCampaignReportData(
            @Param("campaignIds") List<Integer> campaignIds,
            @Param("startDate") String startDate,
            @Param("endDate") String endDate);

    @Query(value = """
            SELECT 
                camp.id AS campaign_id,
                a.creatives_id,
                a.name,
                a.type AS creative_type,
                c.total_win,
                v.start_count_sum,
                v.percent25_sum,
                v.percent50_sum,
                v.percent75_sum,
                v.complete_count_sum,
            	d.media_spend,
            	d.conversion,
            	d.total_win,
            	d.total_clicks,
            	d.impressions_won
            FROM campaigns AS camp
            JOIN creatives AS a
                ON a.creatives_id = ANY(camp.linked_ads)
            LEFT JOIN banners AS b
                ON a.creatives_id = b.creatives_id
            LEFT JOIN banner_audios AS ba
                ON a.creatives_id = ba.creatives_id
            LEFT JOIN banner_natives AS bn
                ON a.creatives_id = bn.creatives_id
            LEFT JOIN banner_videos AS bv
                ON a.creatives_id = bv.creatives_id
            LEFT JOIN kibana_creatives_report AS c
                ON c.creative_id = a.creatives_id
                AND c.created_at::date BETWEEN CAST(:startDate AS DATE)
                                 AND CAST(:endDate AS DATE)
            LEFT JOIN kibana_formula_archive AS d
            	ON a.campaign_id=d.campaign_id 
            LEFT JOIN (
                SELECT 
                    campaign_id,
                    SUM(start_count) AS start_count_sum,
                    SUM(percent25) AS percent25_sum,
                    SUM(percent50) AS percent50_sum,
                    SUM(percent75) AS percent75_sum,
                    SUM(complete_count) AS complete_count_sum
                FROM public.kibana_video_event_report
                WHERE created_at::date BETWEEN CAST(:startDate AS DATE)
                                 AND CAST(:endDate AS DATE)
                GROUP BY campaign_id
            ) AS v
                ON v.campaign_id = camp.id
            WHERE camp.id IN (:campaignIds);
    """, nativeQuery = true)
    List<Object[]> getCreativeReportData(
            @Param("campaignIds") List<Integer> campaignIds,
            @Param("startDate") String startDate,
            @Param("endDate") String endDate);

    @Query(value = """
            SELECT camp.id AS campaign_id,a.creatives_id,
                a.name,
                a.type AS creative_type,
                b.height,
                b.width,
                bv.vast_video_height,
                bv.vast_video_width,
                c.total_win,
                v.start_count_sum,
                v.percent25_sum,
                v.percent50_sum,
                v.percent75_sum,
                v.complete_count_sum,
            	d.media_spend,
            	d.conversion,
            	d.total_win,
            	d.total_clicks,
            	d.impressions_won
            FROM campaigns AS camp
            JOIN creatives AS a
                ON a.creatives_id = ANY(camp.linked_ads)
            LEFT JOIN banners AS b
                ON a.creatives_id = b.creatives_id
            LEFT JOIN banner_audios AS ba
                ON a.creatives_id = ba.creatives_id
            LEFT JOIN banner_natives AS bn
                ON a.creatives_id = bn.creatives_id
            LEFT JOIN banner_videos AS bv
                ON a.creatives_id = bv.creatives_id
            LEFT JOIN kibana_creatives_report AS c
                ON c.creative_id = a.creatives_id
                AND c.created_at::date BETWEEN CAST(:startDate AS DATE)
                                 AND CAST(:endDate AS DATE)
            LEFT JOIN kibana_formula_archive AS d
            	ON a.campaign_id=d.campaign_id 
            LEFT JOIN (
                SELECT 
                    campaign_id,
                    SUM(start_count) AS start_count_sum,
                    SUM(percent25) AS percent25_sum,
                    SUM(percent50) AS percent50_sum,
                    SUM(percent75) AS percent75_sum,
                    SUM(complete_count) AS complete_count_sum
                FROM public.kibana_video_event_report
                WHERE created_at::date BETWEEN CAST(:startDate AS DATE)
                                 AND CAST(:endDate AS DATE)
                GROUP BY campaign_id
            ) AS v
                ON v.campaign_id = camp.id
            WHERE camp.id IN (:campaignIds);
    """, nativeQuery = true)
    List<Object[]> getAdsSizeReportData(
            @Param("campaignIds") List<Integer> campaignIds,
            @Param("startDate") String startDate,
            @Param("endDate") String endDate);

    List<OneTimeReport> findByUserIdOrderByCreatedTimeDesc(Long userId);

    List<OneTimeReport> findByExpireTimeBeforeAndStatusNot(LocalDateTime time, String status);
}


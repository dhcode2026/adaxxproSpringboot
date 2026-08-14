package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaCreativesReport;
import com.adz.adzimpression.payload.kibanacreative.KibanaCreativeDTO;
import com.adz.adzimpression.payload.kibanacreative.KibanaCreativeDailyDTO;
import com.adz.adzimpression.payload.kibanacreative.KibanaCreativeHourlyDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

@Repository
public interface KibanaCreativesReportRepository extends JpaRepository<KibanaCreativesReport, Long> {


	@Query(
			value = """
                SELECT
                    MAX(A.creative_id) AS creativeId,
                    SUM(A.total_request) AS totalRequest,
                    SUM(A.total_response) AS totalResponse,
                    SUM(A.total_win) AS totalWin,
                    MAX(B.name) AS name,
                    MAX(B.type) AS type,
                    MAX(B.impression_tracking_url) AS impressionTrackingUrl,
                    MAX(B.width) AS width,
                    MAX(B.height) AS height,
                    MAX(B.destination_url) AS destinationUrl,
                    MAX(B.vast_video_duration) AS vastVideoDuration,
                    MAX(C.start_count) AS startCount,
                    MAX(C.percent25) AS percent25,
                    MAX(C.percent50) AS percent50,
                    MAX(C.percent75) AS percent75,
                    MAX(C.complete_count) AS completeCount,
                    MAX(C.resume_count) AS resumeCount,
                    MAX(C.mute_count) AS muteCount,
                    MAX(C.unmute_count) AS unmuteCount,
                    MAX(C.pause_count) AS pauseCount,
                    MAX(C.fullscreen_count) AS fullscreenCount,
                    MAX(A.clicks) AS click
                FROM kibana_creatives_report A
                LEFT JOIN creatives B
                    ON A.creative_id = B.creatives_id
                LEFT JOIN Kibana_video_event_report C
                    ON C.creative_id = A.creative_id
                WHERE A.creative_id IN (

                    SELECT creatives_id
                    FROM banners
                    WHERE campaign_id = :campaignId

                    UNION

                    SELECT creatives_id
                    FROM banner_audios
                    WHERE campaign_id = :campaignId

                    UNION

                    SELECT creatives_id
                    FROM banner_natives
                    WHERE campaign_id = :campaignId

                    UNION

                    SELECT creatives_id
                    FROM banner_videos
                    WHERE campaign_id = :campaignId
                )
                GROUP BY A.creative_id
                """,
			countQuery = """
                SELECT COUNT(*)
                FROM (
                    SELECT A.creative_id
                    FROM kibana_creatives_report A
                    WHERE A.creative_id IN (

                        SELECT creatives_id
                        FROM banners
                        WHERE campaign_id = :campaignId

                        UNION

                        SELECT creatives_id
                        FROM banner_audios
                        WHERE campaign_id = :campaignId

                        UNION

                        SELECT creatives_id
                        FROM banner_natives
                        WHERE campaign_id = :campaignId

                        UNION

                        SELECT creatives_id
                        FROM banner_videos
                        WHERE campaign_id = :campaignId
                    )
                    GROUP BY A.creative_id
                ) AS count_table
                """,
			nativeQuery = true
	)
	Page<KibanaCreativeDTO> findAllData(
			@Param("campaignId") Long campaignId,
			Pageable pageable
	);


    @Query(value = """
        
        SELECT
                              MAX(A.creative_id) AS creativeId,
                              SUM(A.total_request) AS totalRequest,
                              SUM(A.total_response) AS totalResponse,
                              SUM(A.total_win) AS totalWin,
      						MAX(B.name) AS name,
      						MAX(B.type) AS type,
      						MAX(B.impression_tracking_url) AS impressionTrackingUrl,
      						MAX(B.width) AS width,
      						MAX(B.height) AS height,
      						MAX(B.destination_url) AS destinationUrl,
      						MAX(B.vast_video_duration) AS vastVideoDuration,
  							MAX(C.start_count) AS startCount,
  							MAX(C.percent25) AS percent25,
  							MAX(C.percent50) AS percent50,
  							MAX(C.percent75) AS percent75,
  							MAX(C.complete_count) AS completeCount,
  							MAX(C.resume_count) AS resumeCount,
  							MAX(C.mute_count) AS mute_count,
  							MAX(C.unmute_count) AS unmuteCount,
  							MAX(C.pause_count) AS pauseCount,
  							MAX(C.fullscreen_count) AS fullscreenCount,
  							MAX(A.created_at::Date) AS repostDate,
  							MAX(A.clicks) AS click
  
                          FROM kibana_creatives_report AS A
      					LEFT JOIN creatives AS B on A.creative_id=B.creatives_id
  						LEFT JOIN Kibana_video_event_report AS C on C.creative_id=A.creative_id
                          WHERE A.creative_id =:creativeId
                          GROUP BY Date(A.created_at) ORDER BY  DATE(A.created_at) DESC
""",nativeQuery = true)
	Page<KibanaCreativeDailyDTO> findDailyReport(Long creativeId, Pageable pageable);

	@Query(value = """

                                 SELECT
                                    MAX(A.creative_id) AS creativeId,
                                    SUM(A.total_request) AS totalRequest,
                                    SUM(A.total_response) AS totalResponse,
                                    SUM(A.total_win) AS totalWin,
            						MAX(B.name) AS name,
            						MAX(B.type) AS type,
            						MAX(B.impression_tracking_url) AS impressionTrackingUrl,
            						MAX(B.width) AS width,
            						MAX(B.height) AS height,
            						MAX(B.destination_url) AS destinationUrl,
            						MAX(B.vast_video_duration) AS vastVideoDuration,
        							MAX(C.start_count) AS startCount,
        							MAX(C.percent25) AS percent25,
        							MAX(C.percent50) AS percent50,
        							MAX(C.percent75) AS percent75,
        							MAX(C.complete_count) AS completeCount,
        							MAX(C.resume_count) AS resumeCount,
        							MAX(C.mute_count) AS mute_count,
        							MAX(C.unmute_count) AS unmuteCount,
        							MAX(C.pause_count) AS pauseCount,
        							MAX(C.fullscreen_count) AS fullscreenCount,
        							TO_CHAR(DATE_TRUNC('hour', A.created_at), 'YYYY-MM-DD HH24:MI:SS') as hourlyReport,
        							MAX(A.clicks) AS click
      
                                FROM kibana_creatives_report AS A
            					LEFT JOIN creatives AS B on A.creative_id=B.creatives_id
        						LEFT JOIN Kibana_video_event_report AS C on C.creative_id=A.creative_id
                                WHERE A.creative_id =:creativeId
			                   AND DATE(A.created_at) between :startDate and :endDate                              
                                GROUP BY DATE_TRUNC('hour', A.created_at)	
                                 """,
			countQuery = """
        SELECT COUNT(*)
        FROM kibana_creatives_report A
        WHERE A.creative_id = :creativeId
          AND DATE(A.created_at) BETWEEN :startDate AND :endDate
    """,
			nativeQuery = true)
	Page<KibanaCreativeHourlyDTO> findAllHourlyData(Long creativeId, Date startDate, Date endDate, Pageable pageable);
}

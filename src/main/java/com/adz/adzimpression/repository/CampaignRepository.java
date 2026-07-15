package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.Campaign;
import com.adz.adzimpression.payload.Campaign.*;
import com.adz.adzimpression.payload.Campaign.log.ApiResponseClickLog;
import com.adz.adzimpression.payload.Campaign.log.ApiResponseConversionLog;
import com.adz.adzimpression.payload.Campaign.log.ApiResponsePostBackConversionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign, Long> {


    @Query("SELECT c.totalBudget FROM Campaign c WHERE c.id = :id")
    Integer findTotalBudgetById(@Param("id") Long id);

    @Modifying
    @Transactional
    @Query(value = "UPDATE campaigns SET total_spend = :totalSpend WHERE id = :campaignId", nativeQuery = true)
    void updateTotalSpend(@Param("campaignId") Long campaignId, @Param("totalSpend") Double totalSpend);

    List<Campaign> findByStatus(String status);

    @Query(value = """

            SELECT id 
    FROM campaigns 
    WHERE status = 'runnable'
    """, nativeQuery = true)
    List<Long> findCampaign();


    @Query(value = """
            
    		SELECT
    		MAX(B.date) as date,
            max( A.name) as name,
        	 max(A.status) as status,
        	 max(A.total_budget) as totalBudget,
        	 max(A.price) as price,
        	 
        	 max(A.campaign_type) as campaignType,
        	 max(A.target_cpc) as targetCpc,
        	 Max(A.actual_price) as actualPrice,
        	 SUM(B.total_clicks) as totalClicks,
        	 SUM(B.total_response) as totalResponse,
        	 SUM(B.total_win) as impressionsWon,
            Max((B.total_win / NULLIF(B.total_response, 0))*100) AS winRate,
            Max(A.id) as campaignId,
            MAX(B.total_spend) AS totalSpend,
            MAX(A.activate_time) AS activateTime,
             MAX(A.expire_time) AS expireTime,
              MAX(A.created_user_id) AS createdUserId
            
        FROM campaigns AS A
        LEFT JOIN  Kibana_formula_archive AS B ON B.campaign_id=A.id 
        AND B.created_at >= CAST(:startDate AS DATE) AND B.created_at < (CAST(:endDate AS DATE) + INTERVAL '1 day') group by A.id
""",nativeQuery = true)
    List<CampaignReportDto> findAllCampaignWithDateSuperAdmin(@Param("startDate") String startDate ,@Param("endDate") String endDate);


    @Query(value = """
    SELECT
                		MAX(B.date) as date,

          MAX(A.name) AS name,
        MAX(A.status) AS status,

        CAST(SUM(A.total_budget) AS DOUBLE PRECISION) AS totalBudget,
        CAST(MAX(A.price) AS DOUBLE PRECISION) AS price,

        MAX(A.campaign_type) AS campaignType,

        CAST(MAX(A.target_cpc) AS DOUBLE PRECISION) AS targetCpc,
        CAST(MAX(A.actual_price) AS DOUBLE PRECISION) AS actualPrice,

        CAST(SUM(B.total_clicks) AS INTEGER) AS totalClicks,
        CAST(SUM(B.total_response) AS INTEGER) AS totalResponse,

        CAST(SUM(B.total_win) AS DOUBLE PRECISION) AS impressionsWon,

        CAST(
            (SUM(B.total_win) * 100.0 /
             NULLIF(SUM(B.total_response), 0))
            AS DOUBLE PRECISION
        ) AS winRate,

        CAST(MAX(A.id) AS BIGINT) AS campaignId,
        MAX(B.total_spend) AS totalSpend,
        MAX(A.activate_time) AS activateTime,
        MAX(A.expire_time) AS expireTime,
         MAX(A.created_user_id) AS createdUserId

    FROM campaigns A
    LEFT JOIN kibana_formula_archive B
        ON B.campaign_id = A.id

    WHERE B.campaign_id IN (:campaignId)
      AND B.date BETWEEN CAST(:startDate AS DATE)
                     AND CAST(:endDate AS DATE)

    GROUP BY B.date
    """, nativeQuery = true)
    List<CampaignReportDto> findCampaignByIdSuperAdmin(
            @Param("campaignId") List<Integer> campaignId,
            @Param("startDate") String startDate,
            @Param("endDate") String endDate);




    @Query(value = """

            
    		SELECT
    		    max(B.date) as date,
            max( A.name) as name,
        	 max(A.status) as status,
        	 max(A.total_budget) as totalBudget,
        	 max(A.price) as price,
        	 max(A.campaign_type) as campaignType,
        	 max(A.target_cpc) as targetCpc,
        	 Max(A.actual_price) as actualPrice,
        	 SUM(B.total_clicks) as totalClicks,
        	 Max(B.total_response) as totalResponse,
        	 SUM(B.total_win) as impressionsWon,
            Max((B.total_win * 100.0 / NULLIF(B.total_response, 0))) AS winRate,
    		Max(A.id) as campaignId,
    		MAX(B.total_spend) AS totalSpend,
    		MAX(A.activate_time) AS activateTime,
             MAX(A.expire_time) AS expireTime,
             MAX(A.created_user_id) AS createdUserId
        FROM campaigns AS A
        LEFT JOIN  Kibana_formula_archive AS B ON B.campaign_id=A.id group by A.id
""",nativeQuery = true)
    List<CampaignReportDto> findAllCampaignSuperAdmin();



    @Query(value = """
            
      SELECT
          max(B.date) as date,
            max( A.name) as name,
        	 max(A.status) as status,
        	 max(A.total_budget) as totalBudget,
        	 max(A.price) as price,
        	 max(A.campaign_type) as campaignType,
        	 max(A.target_cpc) as targetCpc,
        	 Max(A.actual_price) as actualPrice,
        	 SUM(B.total_clicks) as totalClicks,
        	 SUM(B.total_response) as totalResponse,
        	 SUM(B.total_win) as impressionsWon,
            Max((B.total_win * 100.0 / NULLIF(B.total_response, 0))) AS winRate,
    		Max(A.id) as campaignId,
    		MAX(B.total_spend) AS totalSpend,
    		MAX(A.activate_time) AS activateTime,
             MAX(A.expire_time) AS expireTime,
              MAX(A.created_user_id) AS createdUserId
        FROM campaigns AS A
        LEFT JOIN  Kibana_formula_archive AS B ON B.campaign_id=A.id 
        WHERE A.agency_id=:userId group by A.id
""",nativeQuery = true)
    List<CampaignReportDto> findAllCampaignAgency(Long userId);

    @Query(value = """

SELECT
             max(B.date) as date,
             max( A.name) as name,
        	 max(A.status) as status,
        	 max(A.total_budget) as totalBudget,
        	 max(A.price) as price,
        	 max(A.campaign_type) as campaignType,
        	 max(A.target_cpc) as targetCpc,
        	 Max(A.actual_price) as actualPrice,
        	 SUM(B.total_clicks) as totalClicks,
        	 Max(B.total_response) as totalResponse,
        	 SUM(B.total_win) as impressionsWon,
            Max((B.total_win * 100.0 / NULLIF(B.total_response, 0))) AS winRate,
    		Max(A.id) as campaignId,
    		MAX(B.total_spend) AS totalSpend,
    		MAX(A.activate_time) AS activateTime,
             MAX(A.expire_time) AS expireTime,
              MAX(A.created_user_id) AS createdUserId
        FROM campaigns AS A
        LEFT JOIN  Kibana_formula_archive AS B ON B.campaign_id=A.id 
        WHERE A.advertiser_id=:userId group by A.id
""",nativeQuery = true)
    List<CampaignReportDto> findAllCampaignAdvertiser(Long userId);

    @Query(value = """
            
     SELECT
            max(B.date) as date,
             max( A.name) as name,
        	 max(A.status) as status,
        	 max(A.total_budget) as totalBudget,
        	 max(A.price) as price,
        	 max(A.campaign_type) as campaignType,
        	 max(A.target_cpc) as targetCpc,
        	 Max(A.actual_price) as actualPrice,
        	 SUM(B.total_clicks) as totalClicks,
        	 Max(B.total_response) as totalResponse,
        	 SUM(B.total_win) as impressionsWon,
            Max((B.total_win * 100.0 / NULLIF(B.total_response, 0))) AS winRate,
    		Max(A.id) as campaignId,
    		MAX(B.total_spend) AS totalSpend,
    		MAX(A.activate_time) AS activateTime,
             MAX(A.expire_time) AS expireTime,
              MAX(A.created_user_id) AS createdUserId
        FROM campaigns AS A
        LEFT JOIN  Kibana_formula_archive AS B ON B.campaign_id=A.id 
        WHERE A.user_id=:userId
        OR A.advertiser_id=:advertiserId group by A.id
""",nativeQuery = true)
    List<CampaignReportDto> findAllCampaignUserWithAdvertiser(Long userId, Long advertiserId);

    @Query(value = """

            
     SELECT
             max(B.date) as date,
             max( A.name) as name,
        	 max(A.status) as status,
        	 max(A.total_budget) as totalBudget,
        	 max(A.price) as price,
        	 max(A.campaign_type) as campaignType,
        	 max(A.target_cpc) as targetCpc,
        	 Max(A.actual_price) as actualPrice,
        	 SUM(B.total_clicks) as totalClicks,
        	 Max(B.total_response) as totalResponse,
        	 SUM(B.total_win) as impressionsWon,
            Max((B.total_win * 100.0 / NULLIF(B.total_response, 0))) AS winRate,
    		Max(A.id) as campaignId,
    		MAX(B.total_spend) AS totalSpend,
    		MAX(A.activate_time) AS activateTime,
             MAX(A.expire_time) AS expireTime,
              MAX(A.created_user_id) AS createdUserId
        FROM campaigns AS A
        LEFT JOIN  Kibana_formula_archive AS B ON B.campaign_id=A.id 
        WHERE A.user_id=:userId
        OR A.agency_id=:agencyId group by A.id
""",nativeQuery = true)
    List<CampaignReportDto> findAllCampaignUserWithAgency(Long userId, Long agencyId);

    @Query(value = """
            

         SELECT
                MAX(B.date) as date, 
             MAX(A.name) AS name,
        MAX(A.status) AS status,

        CAST(SUM(A.total_budget) AS DOUBLE PRECISION) AS totalBudget,
        CAST(MAX(A.price) AS DOUBLE PRECISION) AS price,

        MAX(A.campaign_type) AS campaignType,

        CAST(MAX(A.target_cpc) AS DOUBLE PRECISION) AS targetCpc,
        CAST(MAX(A.actual_price) AS DOUBLE PRECISION) AS actualPrice,

        CAST(SUM(B.total_clicks) AS INTEGER) AS totalClicks,
        CAST(SUM(B.total_response) AS INTEGER) AS totalResponse,

        CAST(SUM(B.total_win) AS DOUBLE PRECISION) AS impressionsWon,

        CAST(
            (SUM(B.total_win) * 100.0 /
             NULLIF(SUM(B.total_response), 0))
            AS DOUBLE PRECISION
        ) AS winRate,

        CAST(MAX(A.id) AS BIGINT) AS campaignId,
        MAX(B.total_spend) AS totalSpend,
        MAX(A.activate_time) AS activateTime,
        MAX(A.expire_time) AS expireTime,
         MAX(A.created_user_id) AS createdUserId

    FROM campaigns A
    LEFT JOIN kibana_formula_archive B
        ON B.campaign_id = A.id

    WHERE B.campaign_id IN (:campaignId)
      AND B.date BETWEEN CAST(:startDate AS DATE)
                     AND CAST(:endDate AS DATE)
    AND A.agency_id=:userId

    GROUP BY B.date
""",nativeQuery = true)
    List<CampaignReportDto> findCampaignByIdAgency(List<Integer> campaignId, String startDate, String endDate, Long userId);


    @Query(value = """

            
    		SELECT
    		        MAX(B.date) as date,    
            max( A.name) as name,
        	 max(A.status) as status,
        	 max(A.total_budget) as totalBudget,
        	 max(A.price) as price,
        	 
        	 max(A.campaign_type) as campaignType,
        	 max(A.target_cpc) as targetCpc,
        	 Max(A.actual_price) as actualPrice,
        	 SUM(B.total_clicks) as totalClicks,
        	 Max(B.total_response) as totalResponse,
        	 SUM(B.total_win) as impressionsWon,
            Max((B.total_win * 100.0 / NULLIF(B.total_response, 0))) AS winRate,
            Max(A.id) as campaignId,
            MAX(B.total_spend) AS totalSpend,
            MAX(A.activate_time) AS activateTime,
             MAX(A.expire_time) AS expireTime,
              MAX(A.created_user_id) AS createdUserId
            
        FROM campaigns AS A
        LEFT JOIN  Kibana_formula_archive AS B ON B.campaign_id=A.id 
        AND B.created_at >= CAST(:startDate AS DATE) AND B.created_at < (CAST(:endDate AS DATE) + INTERVAL '1 day') 
        WHERE A.agency_id=:userId  group by A.id
""",nativeQuery = true)
    List<CampaignReportDto> findAllCampaignWithDateAgency(String startDate, String endDate, Long userId);


    @Query(value = """
            

         SELECT
                MAX(B.date) as date,
        MAX(A.name) AS name,
        MAX(A.status) AS status,

        CAST(SUM(A.total_budget) AS DOUBLE PRECISION) AS totalBudget,
        CAST(MAX(A.price) AS DOUBLE PRECISION) AS price,

        MAX(A.campaign_type) AS campaignType,

        CAST(MAX(A.target_cpc) AS DOUBLE PRECISION) AS targetCpc,
        CAST(MAX(A.actual_price) AS DOUBLE PRECISION) AS actualPrice,

        CAST(SUM(B.total_clicks) AS INTEGER) AS totalClicks,
        CAST(SUM(B.total_response) AS INTEGER) AS totalResponse,

        CAST(SUM(B.total_win) AS DOUBLE PRECISION) AS impressionsWon,

        CAST(
            (SUM(B.total_win) * 100.0 /
             NULLIF(SUM(B.total_response), 0))
            AS DOUBLE PRECISION
        ) AS winRate,

        CAST(MAX(A.id) AS BIGINT) AS campaignId,
        MAX(B.total_spend) AS totalSpend,
        MAX(A.activate_time) AS activateTime,
        MAX(A.expire_time) AS expireTime,
         MAX(A.created_user_id) AS createdUserId

    FROM campaigns A
    LEFT JOIN kibana_formula_archive B
        ON B.campaign_id = A.id

    WHERE B.campaign_id IN (:campaignId)
      AND B.date BETWEEN CAST(:startDate AS DATE)
                     AND CAST(:endDate AS DATE)
    AND A.advertiser_id=:userId

    GROUP BY B.date
""",nativeQuery = true)
    List<CampaignReportDto> findCampaignByIdAdvertiser(List<Integer> campaignId, String startDate, String endDate, Long userId);


    @Query(value = """

            
    		SELECT
    	   MAX(B.date) as date,
            max( A.name) as name,
        	 max(A.status) as status,
        	 max(A.total_budget) as totalBudget,
        	 max(A.price) as price,
        	 
        	 max(A.campaign_type) as campaignType,
        	 max(A.target_cpc) as targetCpc,
        	 Max(A.actual_price) as actualPrice,
        	 SUM(B.total_clicks) as totalClicks,
        	 Max(B.total_response) as totalResponse,
        	 SUM(B.total_win) as impressionsWon,
            Max((B.total_win * 100.0 / NULLIF(B.total_response, 0))) AS winRate,
            Max(A.id) as campaignId,
            MAX(B.total_spend) AS totalSpend,
            MAX(A.activate_time) AS activateTime,
             MAX(A.expire_time) AS expireTime,
              MAX(A.created_user_id) AS createdUserId
            
        FROM campaigns AS A
        LEFT JOIN  Kibana_formula_archive AS B ON B.campaign_id=A.id 
        AND B.created_at >= CAST(:startDate AS DATE) AND B.created_at < (CAST(:endDate AS DATE) + INTERVAL '1 day') 
        WHERE  A.advertiser_id=:userId  group by A.id
""",nativeQuery = true)
    List<CampaignReportDto> findAllCampaignWithDateAdvertiser(String startDate, String endDate, Long userId);


    @Query(value = """
            

         SELECT
                     MAX(B.date) as date,
        MAX(A.name) AS name,
        MAX(A.status) AS status,

        CAST(SUM(A.total_budget) AS DOUBLE PRECISION) AS totalBudget,
        CAST(MAX(A.price) AS DOUBLE PRECISION) AS price,

        MAX(A.campaign_type) AS campaignType,

        CAST(MAX(A.target_cpc) AS DOUBLE PRECISION) AS targetCpc,
        CAST(MAX(A.actual_price) AS DOUBLE PRECISION) AS actualPrice,

        CAST(SUM(B.total_clicks) AS INTEGER) AS totalClicks,
        CAST(SUM(B.total_response) AS INTEGER) AS totalResponse,

        CAST(SUM(B.total_win) AS DOUBLE PRECISION) AS impressionsWon,

        CAST(
            (SUM(B.total_win) * 100.0 /
             NULLIF(SUM(B.total_response), 0))
            AS DOUBLE PRECISION
        ) AS winRate,

        CAST(MAX(A.id) AS BIGINT) AS campaignId,
        MAX(B.total_spend) AS totalSpend,
        MAX(A.activate_time) AS activateTime,
        MAX(A.expire_time) AS expireTime,
         MAX(A.created_user_id) AS createdUserId

    FROM campaigns A
    LEFT JOIN kibana_formula_archive B
        ON B.campaign_id = A.id

    WHERE B.campaign_id IN (:campaignId)
      AND B.date BETWEEN CAST(:startDate AS DATE)
                     AND CAST(:endDate AS DATE)
    AND A.user_id=:userId
    OR A.advertiser_id=:advertiserId

    GROUP BY B.date
""",nativeQuery = true)
    List<CampaignReportDto> findCampaignByIdUserWithAdvertiser(List<Integer> campaignId, String startDate, String endDate, Long userId, Long advertiserId);


    @Query(value = """

            
    		SELECT
    		        MAX(B.date) as date,
            max( A.name) as name,
        	 max(A.status) as status,
        	 max(A.total_budget) as totalBudget,
        	 max(A.price) as price,
        	 
        	 max(A.campaign_type) as campaignType,
        	 max(A.target_cpc) as targetCpc,
        	 Max(A.actual_price) as actualPrice,
        	 SUM(B.total_clicks) as totalClicks,
        	 Max(B.total_response) as totalResponse,
        	 SUM(B.total_win) as impressionsWon,
            Max((B.total_win * 100.0 / NULLIF(B.total_response, 0))) AS winRate,
            Max(A.id) as campaignId,
            MAX(B.total_spend) AS totalSpend,
            MAX(A.activate_time) AS activateTime,
             MAX(A.expire_time) AS expireTime,
              MAX(A.created_user_id) AS createdUserId
            
        FROM campaigns AS A
        LEFT JOIN  Kibana_formula_archive AS B ON B.campaign_id=A.id 
        AND B.created_at >= CAST(:startDate AS DATE) AND B.created_at < (CAST(:endDate AS DATE) + INTERVAL '1 day') 
        WHERE A.user_id=:userId  
         OR A.advertiser_id=:advertiserId
        group by A.id
""",nativeQuery = true)
    List<CampaignReportDto> findAllCampaignWithDateUserWithAdvertiser(String startDate, String endDate, Long userId, Long advertiserId);

    @Query(value = """
            

         SELECT
                MAX(B.date) as date,
        MAX(A.name) AS name,
        MAX(A.status) AS status,

        CAST(SUM(A.total_budget) AS DOUBLE PRECISION) AS totalBudget,
        CAST(MAX(A.price) AS DOUBLE PRECISION) AS price,

        MAX(A.campaign_type) AS campaignType,

        CAST(MAX(A.target_cpc) AS DOUBLE PRECISION) AS targetCpc,
        CAST(MAX(A.actual_price) AS DOUBLE PRECISION) AS actualPrice,

        CAST(SUM(B.total_clicks) AS INTEGER) AS totalClicks,
        CAST(SUM(B.total_response) AS INTEGER) AS totalResponse,

        CAST(SUM(B.total_win) AS DOUBLE PRECISION) AS impressionsWon,

        CAST(
            (SUM(B.total_win) * 100.0 /
             NULLIF(SUM(B.total_response), 0))
            AS DOUBLE PRECISION
        ) AS winRate,

        CAST(MAX(A.id) AS BIGINT) AS campaignId,
        MAX(B.total_spend) AS totalSpend,
        MAX(A.activate_time) AS activateTime,
        MAX(A.expire_time) AS expireTime,
         MAX(A.created_user_id) AS createdUserId

    FROM campaigns A
    LEFT JOIN kibana_formula_archive B
        ON B.campaign_id = A.id

    WHERE B.campaign_id IN (:campaignId)
      AND B.date BETWEEN CAST(:startDate AS DATE)
                     AND CAST(:endDate AS DATE)
    AND A.user_id=:userId
    OR A.agency_id=:agencyId

    GROUP BY B.date
""",nativeQuery = true)
    List<CampaignReportDto> findCampaignByIdUserWithAgency(List<Integer> campaignId, String startDate, String endDate, Long userId, Long agencyId);



    @Query(value = """
            
    		SELECT
    		        MAX(B.date) as date,
            max( A.name) as name,
        	 max(A.status) as status,
        	 max(A.total_budget) as totalBudget,
        	 max(A.price) as price,
        	 
        	 max(A.campaign_type) as campaignType,
        	 max(A.target_cpc) as targetCpc,
        	 Max(A.actual_price) as actualPrice,
        	 SUM(B.total_clicks) as totalClicks,
        	 Max(B.total_response) as totalResponse,
        	 SUM(B.total_win) as impressionsWon,
            Max((B.total_win * 100.0 / NULLIF(B.total_response, 0))) AS winRate,
            Max(A.id) as campaignId,
            MAX(B.total_spend) AS totalSpend,
            MAX(A.activate_time) AS activateTime,
             MAX(A.expire_time) AS expireTime,
              MAX(A.created_user_id) AS createdUserId
            
        FROM campaigns AS A
        LEFT JOIN  Kibana_formula_archive AS B ON B.campaign_id=A.id 
        AND B.created_at >= CAST(:startDate AS DATE) AND B.created_at < (CAST(:endDate AS DATE) + INTERVAL '1 day') 
        WHERE A.user_id=:userId  
         OR A.agency_id=:agencyId
        group by A.id
""",nativeQuery = true)
    List<CampaignReportDto> findAllCampaignWithDateUserWithAgency(String startDate, String endDate, Long userId, Long agencyId);

    @Query(value = """
    
    SELECT 
            A.timestamp AS timestamp,
            B.app_web_name AS appName,
    		A.camp_id AS campaignId,
    		B.name AS campaignName,
    		A.click_id AS clickId,
    		A.exchange_name AS exchangeName,
    		A.ip AS ip,
    		A.publisher_id AS publisherId,
    		A.user_agent AS userAgent,
    		A.event_revenu AS eventRevenu,
    		A.appsflyer_url AS appsflyerUrl,
    		A.external_campaign_id AS externalCampaignId,
    		B.externd_name AS externdName,
    		A.imp_id AS impId,
    		A.creative_id AS creativeId,
    		C.name AS creativesName,
    		C.destination_url AS destinationUrl,
    		C.type AS type,
    		A.osv AS osv
    FROM postback_conversion AS A
    LEFT JOIN campaigns AS B ON A.camp_id=B.id
    LEFT JOIN creatives AS C ON A.creative_id=C.creatives_id
    WHERE A.event_type='click'
     AND A.created_at::date BETWEEN CAST(:startDate AS DATE)
      AND CAST(:endDate AS DATE)
""" ,nativeQuery = true)
    List<ApiResponseClickLog> findAllClickLog(String startDate, String endDate);



    @Query(value = """
            
    SELECT \s
           A.timestamp AS clickTime,
           A.event_type AS eventType,
    	   A.camp_id AS campaignId,
    	   A.event_revenu AS eventRevenu,
    	   B.name AS campaignName,
    	   A.app_name AS appName,
    	   A.click_id AS clickId,
    	   A.ip AS ip,
    	   A.external_campaign_id AS externalCampaignId,
    	   A.imp_id AS impId,
    	   A.creative_id AS creativeId,
    	   C.name AS creativeName,
    	   C.type AS creativeType,
    	   A.app_web_id AS AppId,
    	   A.osv AS OsVersion
    FROM postback_conversion AS A
    LEFT JOIN campaigns AS B ON A.camp_id=B.id
    LEFT JOIN creatives AS C ON A.creative_id=C.creatives_id
    AND A.created_at::date BETWEEN CAST(:startDate AS DATE)
          AND CAST(:endDate AS DATE)
    where A.event_type in(
    
    SELECT event_name FROM public.conversion_event
    where conversion_event_id in(
    select event_id from campaign_conversion_event
    where primary_conversion='true'
    )
    
    )
""",nativeQuery = true)
    List<ApiResponseConversionLog> findAllConversionLog(String startDate, String endDate);

    @Query(value = """
    
    SELECT 
           A.timestamp AS clickTime,
           A.event_type AS eventType,
    	   A.camp_id AS campaignId,
    	   B.name AS campaignName,
    	   A.click_id AS clickId
    FROM postback_conversion AS A
    LEFT JOIN campaigns AS B ON A.camp_id=B.id
     AND A.created_at::date BETWEEN CAST(:startDate AS DATE)
          AND CAST(:endDate AS DATE)
""" ,nativeQuery = true)
    List<ApiResponsePostBackConversionLog> findAllPostBackConversionLog(String startDate, String endDate);



    @Query(value = """
    
   SELECT id
   FROM public.campaigns
   WHERE agency_id = :agencyid ;
""" ,nativeQuery = true)
    List<Long> findAgencyCampaign(Long agencyid);

@Query(value = """

            
    SELECT id
    FROM public.campaigns
    WHERE advertiser_id = :advertiserId ;
""",nativeQuery = true)
    List<Long> findAdvertiserCampaign(Long advertiserId);

    @Query(value = """

            
    SELECT id
    FROM public.campaigns
    WHERE user_id = :userId ;
""",nativeQuery = true)
    List<Long> findUserCampaign(Long userId);


    @Query(value = """
    
    SELECT 
            A.timestamp AS timestamp,
            B.app_web_name AS appName,
    		A.camp_id AS campaignId,
    		B.name AS campaignName,
    		A.click_id AS clickId,
    		A.exchange_name AS exchangeName,
    		A.ip AS ip,
    		A.publisher_id AS publisherId,
    		A.user_agent AS userAgent,
    		A.event_revenu AS eventRevenu,
    		A.appsflyer_url AS appsflyerUrl,
    		A.external_campaign_id AS externalCampaignId,
    		B.externd_name AS externdName,
    		A.imp_id AS impId,
    		A.creative_id AS creativeId,
    		C.name AS creativesName,
    		C.destination_url AS destinationUrl,
    		C.type AS type,
    		A.osv AS osv
    FROM postback_conversion AS A
    LEFT JOIN campaigns AS B ON A.camp_id=B.id
    LEFT JOIN creatives AS C ON A.creative_id=C.creatives_id
    WHERE A.event_type='click'
     AND A.created_at::date BETWEEN CAST(:startDate AS DATE)
      AND CAST(:endDate AS DATE)
    AND B.id IN :campaignId
""" ,nativeQuery = true)
    List<ApiResponseClickLog> findAllClickLogforAgency(String startDate, String endDate ,List<Long> campaignId);

    @Query(value = """

            
    SELECT \s
           A.timestamp AS clickTime,
           A.event_type AS eventType,
    	   A.camp_id AS campaignId,
    	   A.event_revenu AS eventRevenu,
    	   B.name AS campaignName,
    	   A.app_name AS appName,
    	   A.click_id AS clickId,
    	   A.ip AS ip,
    	   A.external_campaign_id AS externalCampaignId,
    	   A.imp_id AS impId,
    	   A.creative_id AS creativeId,
    	   C.name AS creativeName,
    	   C.type AS creativeType,
    	   A.app_web_id AS AppId,
    	   A.osv AS OsVersion
    FROM postback_conversion AS A
    LEFT JOIN campaigns AS B ON A.camp_id=B.id
    LEFT JOIN creatives AS C ON A.creative_id=C.creatives_id
    AND A.created_at::date BETWEEN CAST(:startDate AS DATE)
          AND CAST(:endDate AS DATE)
    where A.event_type in(
    
    SELECT event_name FROM public.conversion_event
    where conversion_event_id in(
    select event_id from campaign_conversion_event
    where primary_conversion='true'
     AND B.id IN :campaignId
    )
    
    )
""",nativeQuery = true)
    List<ApiResponseConversionLog> findAllConversionLogforAgency(String startDate, String endDate ,List<Long> campaignId);

    @Query(value = """
    
    SELECT 
           A.timestamp AS clickTime,
           A.event_type AS eventType,
    	   A.camp_id AS campaignId,
    	   B.name AS campaignName,
    	   A.click_id AS clickId
    FROM postback_conversion AS A
    LEFT JOIN campaigns AS B ON A.camp_id=B.id
     AND A.created_at::date BETWEEN CAST(:startDate AS DATE)
          AND CAST(:endDate AS DATE)
         AND B.id IN :campaignId

    
""" ,nativeQuery = true)
    List<ApiResponsePostBackConversionLog> findAllPostBackConversionLogforAgency(String startDate, String endDate , List<Long> campaignId);


@Query(value = """
    
    SELECT 
            A.timestamp AS timestamp,
            B.app_web_name AS appName,
    		A.camp_id AS campaignId,
    		B.name AS campaignName,
    		A.click_id AS clickId,
    		A.exchange_name AS exchangeName,
    		A.ip AS ip,
    		A.publisher_id AS publisherId,
    		A.user_agent AS userAgent,
    		A.event_revenu AS eventRevenu,
    		A.appsflyer_url AS appsflyerUrl,
    		A.external_campaign_id AS externalCampaignId,
    		B.externd_name AS externdName,
    		A.imp_id AS impId,
    		A.creative_id AS creativeId,
    		C.name AS creativesName,
    		C.destination_url AS destinationUrl,
    		C.type AS type,
    		A.osv AS osv
    FROM postback_conversion AS A
    LEFT JOIN campaigns AS B ON A.camp_id=B.id
    LEFT JOIN creatives AS C ON A.creative_id=C.creatives_id
    WHERE A.event_type='click'
     AND A.created_at::date BETWEEN CAST(:startDate AS DATE)
      AND CAST(:endDate AS DATE)
    AND B.id IN :campaignId
""" ,nativeQuery = true)
List<ApiResponseClickLog> findAllClickLogforUser(String startDate, String endDate ,List<Long> campaignId);

    @Query(value = """

            
    SELECT \s
           A.timestamp AS clickTime,
           A.event_type AS eventType,
    	   A.camp_id AS campaignId,
    	   A.event_revenu AS eventRevenu,
    	   B.name AS campaignName,
    	   A.app_name AS appName,
    	   A.click_id AS clickId,
    	   A.ip AS ip,
    	   A.external_campaign_id AS externalCampaignId,
    	   A.imp_id AS impId,
    	   A.creative_id AS creativeId,
    	   C.name AS creativeName,
    	   C.type AS creativeType,
    	   A.app_web_id AS AppId,
    	   A.osv AS OsVersion
    FROM postback_conversion AS A
    LEFT JOIN campaigns AS B ON A.camp_id=B.id
    LEFT JOIN creatives AS C ON A.creative_id=C.creatives_id
    AND A.created_at::date BETWEEN CAST(:startDate AS DATE)
          AND CAST(:endDate AS DATE)
    where A.event_type in(
    
    SELECT event_name FROM public.conversion_event
    where conversion_event_id in(
    select event_id from campaign_conversion_event
    where primary_conversion='true'
     AND B.id IN :campaignId
    )
    
    )
""",nativeQuery = true)
    List<ApiResponseConversionLog> findAllConversionLogforUser(String startDate, String endDate ,List<Long> campaignId);

    @Query(value = """
    
    SELECT 
           A.timestamp AS clickTime,
           A.event_type AS eventType,
    	   A.camp_id AS campaignId,
    	   B.name AS campaignName,
    	   A.click_id AS clickId
    FROM postback_conversion AS A
    LEFT JOIN campaigns AS B ON A.camp_id=B.id
     AND A.created_at::date BETWEEN CAST(:startDate AS DATE)
          AND CAST(:endDate AS DATE)
""" ,nativeQuery = true)
    List<ApiResponsePostBackConversionLog> findAllPostBackConversionLogforUser(String startDate, String endDate,List<Long> campaignId);

    @Query(value = """

            SELECT

          max(B.date) as date,
            max( A.name) as name,
        	 max(A.status) as status,
        	 max(A.total_budget) as totalBudget,
        	 max(A.price) as price,
        	 max(A.campaign_type) as campaignType,
        	 max(A.target_cpc) as targetCpc,
        	 Max(A.actual_price) as actualPrice,
        	 SUM(B.total_clicks) as totalClicks,
        	 Max(B.total_response) as totalResponse,
        	 SUM(B.total_win) as impressionsWon,
            Max((B.total_win * 100.0 / NULLIF(B.total_response, 0))) AS winRate,
    		Max(A.id) as campaignId,
    		MAX(B.total_spend) AS totalSpend,
    		MAX(A.activate_time) AS activateTime,
             MAX(A.expire_time) AS expireTime,
              MAX(A.created_user_id) AS createdUserId
        FROM campaigns AS A
        LEFT JOIN  Kibana_formula_archive AS B ON B.campaign_id=A.id\s
        WHERE A.created_user_id=:userId OR A.user_id IN :advertiserIds
		group by A.id""",
            nativeQuery = true)

    List<CampaignReportDto> findAllCampaignAccountManager( Long userId, List<Long> advertiserIds);

    @Query(value = """
    SELECT
        MAX(B.date) AS date,
        MAX(A.name) AS name,
        MAX(A.status) AS status,
        MAX(A.total_budget) AS totalBudget,
        MAX(A.price) AS price,
        MAX(A.campaign_type) AS campaignType,
        MAX(A.target_cpc) AS targetCpc,
        MAX(A.actual_price) AS actualPrice,
        SUM(B.total_clicks) AS totalClicks,
        MAX(B.total_response) AS totalResponse,
        SUM(B.total_win) AS impressionsWon,
        MAX((B.total_win * 100.0 / NULLIF(B.total_response, 0))) AS winRate,
        MAX(A.id) AS campaignId,
        MAX(B.total_spend) AS totalSpend,
        MAX(A.activate_time) AS activateTime,
        MAX(A.expire_time) AS expireTime,
        MAX(A.created_user_id) AS createdUserId
    FROM campaigns A
    LEFT JOIN Kibana_formula_archive B
        ON B.campaign_id = A.id
        AND B.created_at >= CAST(:startDate AS DATE)
        AND B.created_at < (CAST(:endDate AS DATE) + INTERVAL '1 day')
    WHERE A.created_user_id = :userId
       OR A.user_id IN (:advertiserIds)
    GROUP BY A.id
    """, nativeQuery = true)
    List<CampaignReportDto> findAllCampaignAccountManagerWithDate(
            @Param("userId") Long userId,
            @Param("advertiserIds") List<Long> advertiserIds,
            @Param("startDate") String startDate,
            @Param("endDate") String endDate
    );

    @Query(value = """
    SELECT
        MAX(B.date) AS date,
        MAX(A.name) AS name,
        MAX(A.status) AS status,
        MAX(A.total_budget) AS totalBudget,
        MAX(A.price) AS price,
        MAX(A.campaign_type) AS campaignType,
        MAX(A.target_cpc) AS targetCpc,
        MAX(A.actual_price) AS actualPrice,
        SUM(B.total_clicks) AS totalClicks,
        MAX(B.total_response) AS totalResponse,
        SUM(B.total_win) AS impressionsWon,
        MAX((B.total_win * 100.0 / NULLIF(B.total_response, 0))) AS winRate,
        MAX(A.id) AS campaignId,
        MAX(B.total_spend) AS totalSpend,
        MAX(A.activate_time) AS activateTime,
        MAX(A.expire_time) AS expireTime,
        MAX(A.created_user_id) AS createdUserId
    FROM campaigns A
    LEFT JOIN Kibana_formula_archive B
        ON B.campaign_id = A.id
       AND B.created_at >= CAST(:startDate AS DATE)
       AND B.created_at < (CAST(:endDate AS DATE) + INTERVAL '1 day')
    WHERE B.campaign_id = :campaignId
      AND B.created_at >= CAST(:startDate AS DATE)
      AND B.created_at < (CAST(:endDate AS DATE) + INTERVAL '1 day')
    GROUP BY A.id
    """, nativeQuery = true)
    List<CampaignReportDto> AcountmanagerCampaingWithID(
            @Param("campaignId") List<Integer> campaignId,
            @Param("startDate") String startDate,
            @Param("endDate") String endDate
    );

    @Query(value = """
    SELECT a.id
    FROM campaigns a
    WHERE a.user_id IN (:advertiserIds)
    """, nativeQuery = true)
    List<Long> findCampaignIdsByAdvertiserIds(List<Long> advertiserIds);





}


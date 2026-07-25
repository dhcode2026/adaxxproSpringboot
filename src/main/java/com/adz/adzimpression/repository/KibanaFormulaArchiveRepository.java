package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaFormulaArchive;
import com.adz.adzimpression.payload.kibanaformula.SummaryDailyDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface KibanaFormulaArchiveRepository extends JpaRepository<KibanaFormulaArchive, Long> {


	KibanaFormulaArchive findByCampaignIdAndDateAndExchange(Long campaignId, LocalDate now,String exchange);

	@Query(value = """
        SELECT A.brand_id AS brandId,
               A.brand_name AS brandName,
               A.status AS brandStatus,
               CAST(0 AS BIGINT) AS groupId,
               '' AS groupName,
               CAST(0 AS DOUBLE PRECISION) AS groupBudget,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS startDate,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS endDate,
               0 AS groupStatus,
               CAST(0 AS BIGINT) AS campaignId,
               '' AS campaignName,
               CAST(0 AS DOUBLE PRECISION) AS campaignBudget,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS campaignStartDate,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS campaignEndDate,
               MAX(C.status) AS campaignStatus,
               CAST(0 AS DOUBLE PRECISION) AS campaignCpmBid,
               CAST(SUM(D.total_request) AS DOUBLE PRECISION) AS totalRequest,
               CAST(SUM(D.total_response) AS DOUBLE PRECISION) AS totalResponse,
               CAST(AVG(D.ctr) AS DOUBLE PRECISION) AS totalCtr,
               CAST(SUM(D.epc) AS DOUBLE PRECISION) AS totalEpc,
               CAST(SUM(D.impressions_won) AS DOUBLE PRECISION) AS totalImpressionsWon,
               CAST(SUM(D.platform_margin) AS DOUBLE PRECISION) AS totalPlatformMargin,
               CAST(SUM(D.total_clicks) AS DOUBLE PRECISION) AS totalClicks,
               CAST(SUM(D.total_cost) AS DOUBLE PRECISION) AS totalCost,
               CAST(SUM(D.total_revenue) AS DOUBLE PRECISION) AS totalRevenue,
               CAST(SUM(D.total_spend) AS DOUBLE PRECISION) AS totalSpend,
               CAST(AVG(D.win_percentage) AS DOUBLE PRECISION) AS totalWinPercentage,
               CAST(SUM(D.media_spend) AS DOUBLE PRECISION) AS mediaSpend,
               CAST(SUM(D.total_win) AS DOUBLE PRECISION) AS totalWin,
               CAST(SUM(D.platform_ecpm) AS DOUBLE PRECISION) AS platformEcpm,
               CAST(SUM(D.media_ecpm) AS DOUBLE PRECISION) AS mediaEcpm,
               CAST(SUM(D.platform_spend) AS DOUBLE PRECISION) AS platformSpend,
               CAST(SUM(D.ecpm) AS DOUBLE PRECISION) AS ecpm,
               CAST(MAX(B.rate) AS DOUBLE PRECISION) AS groupPercentage,
               CAST(SUM(V.percent25) AS DOUBLE PRECISION) AS percent25,
               CAST(SUM(V.complete_count) AS DOUBLE PRECISION) AS completedview,
               CAST(SUM(V.percent50) AS DOUBLE PRECISION) AS percent50,
               CAST(SUM(V.percent75) AS DOUBLE PRECISION) AS percent75,
               CAST(SUM(V.start_count) AS DOUBLE PRECISION) AS AudioVideostarts,
               CAST(SUM(V.complete_count) AS DOUBLE PRECISION) AS Completeviews,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS reportDate,
               MAX(B.mmp_token) AS mmpToken
        FROM brands A
        LEFT JOIN groups B ON B.brand_id = A.brand_id
        LEFT JOIN campaigns C ON C.group_id = B.group_id
        LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
        LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
        WHERE A.status = 1
        GROUP BY A.brand_id
        """,
			countQuery = """
        SELECT COUNT(*)
        FROM (
            SELECT A.brand_id
            FROM brands A
            LEFT JOIN groups B ON B.brand_id = A.brand_id
            LEFT JOIN campaigns C ON C.group_id = B.group_id
            LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
            LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
            WHERE A.status = 1
            GROUP BY A.brand_id
        ) count_table
        """,
			nativeQuery = true)
	Page<SummaryDailyDTO> findBrandSummary(Pageable pageable);

	@Query(value = """
        SELECT A.brand_id AS brandId,
               A.brand_name AS brandName,
               A.status AS brandStatus,
               0 AS groupId,
               '' AS groupName,
               CAST(0 AS DOUBLE PRECISION) AS groupBudget,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS startDate,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS endDate,
               0 AS groupStatus,
               0 AS campaignId,
               '' AS campaignName,
               CAST(0 AS DOUBLE PRECISION) AS campaignBudget,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS campaignStartDate,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS campaignEndDate,
               MAX(C.status) AS campaignStatus,
               CAST(0 AS DOUBLE PRECISION) AS campaignCpmBid,
               CAST(SUM(D.total_request) AS DOUBLE PRECISION) AS totalRequest,
               CAST(SUM(D.total_response) AS DOUBLE PRECISION) AS totalResponse,
               CAST(AVG(D.ctr) AS DOUBLE PRECISION) AS totalCtr,
               CAST(SUM(D.epc) AS DOUBLE PRECISION) AS totalEpc,
               CAST(SUM(D.impressions_won) AS DOUBLE PRECISION) AS totalImpressionsWon,
               CAST(SUM(D.platform_margin) AS DOUBLE PRECISION) AS totalPlatformMargin,
               CAST(SUM(D.total_clicks) AS DOUBLE PRECISION) AS totalClicks,
               CAST(SUM(D.total_cost) AS DOUBLE PRECISION) AS totalCost,
               CAST(SUM(D.total_revenue) AS DOUBLE PRECISION) AS totalRevenue,
               CAST(SUM(D.total_spend) AS DOUBLE PRECISION) AS totalSpend,
               CAST(AVG(D.win_percentage) AS DOUBLE PRECISION) AS totalWinPercentage,
               CAST(SUM(D.media_spend) AS DOUBLE PRECISION) AS mediaSpend,
               CAST(SUM(D.total_win) AS DOUBLE PRECISION) AS totalWin,
               CAST(SUM(D.platform_ecpm) AS DOUBLE PRECISION) AS platformEcpm,
               CAST(SUM(D.media_ecpm) AS DOUBLE PRECISION) AS mediaEcpm,
               CAST(SUM(D.platform_spend) AS DOUBLE PRECISION) AS platformSpend,
               CAST(SUM(D.ecpm) AS DOUBLE PRECISION) AS ecpm,
               CAST(MAX(B.rate) AS DOUBLE PRECISION) AS groupPercentage,
               CAST(SUM(V.percent25) AS DOUBLE PRECISION) AS percent25,
               CAST(SUM(V.complete_count) AS DOUBLE PRECISION) AS completedview,
               CAST(SUM(V.percent50) AS DOUBLE PRECISION) AS percent50,
               CAST(SUM(V.percent75) AS DOUBLE PRECISION) AS percent75,
               CAST(SUM(V.start_count) AS DOUBLE PRECISION) AS AudioVideostarts,
               CAST(SUM(V.complete_count) AS DOUBLE PRECISION) AS Completeviews,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS reportDate,
               MAX(B.mmp_token) AS mmpToken
        FROM brands A
        LEFT JOIN admin F ON A.brand_id = ANY(F.brand_id)
        LEFT JOIN groups B ON B.brand_id = A.brand_id
        LEFT JOIN campaigns C ON C.group_id = B.group_id
        LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
        LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
        WHERE A.status = 1
          AND F.user_id = :userId
        GROUP BY A.brand_id
        """,
			countQuery = """
        SELECT COUNT(*)
        FROM (
            SELECT A.brand_id
            FROM brands A
            LEFT JOIN admin F ON A.brand_id = ANY(F.brand_id)
            LEFT JOIN groups B ON B.brand_id = A.brand_id
            LEFT JOIN campaigns C ON C.group_id = B.group_id
            LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
            LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
            WHERE A.status = 1
              AND F.user_id = :userId
            GROUP BY A.brand_id
        ) count_table
        """,
			nativeQuery = true)
	Page<SummaryDailyDTO> findBrandSummaryByUser(
			@Param("userId") Long userId,
			Pageable pageable
	);

@Query(value = """
WITH brand_campaign_avg AS (
    SELECT B.brand_id, AVG(C.price) AS avg_price
    FROM groups B
    JOIN campaigns C ON C.group_id = B.group_id
    GROUP BY B.brand_id
)
SELECT
    A.brand_id AS brandId,
    A.brand_name AS brandName,
    A.status AS brandStatus,
    CAST(CAST(B.group_id AS DOUBLE PRECISION) AS BIGINT) AS groupId,
    B.name AS groupName,
    CAST(B.budget AS DOUBLE PRECISION) AS groupBudget,
    TO_CHAR(B.start_date, 'YYYY-MM-DD') AS startDate,
    TO_CHAR(B.end_date, 'YYYY-MM-DD') AS endDate,
    B.status AS groupStatus,
    CAST(CAST(0 AS DOUBLE PRECISION) AS BIGINT) AS campaignId,
    '' AS campaignName,
    CAST(0 AS DOUBLE PRECISION) AS campaignBudget,
    TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS campaignStartDate,
    TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS campaignEndDate,
    '0' AS campaignStatus,
    CAST(BCA.avg_price AS DOUBLE PRECISION) AS campaignCpmBid,
    CAST(SUM(D.total_request) AS DOUBLE PRECISION) AS totalRequest,
    CAST(SUM(D.total_response) AS DOUBLE PRECISION) AS totalResponse,
    CAST(AVG(D.ctr) AS DOUBLE PRECISION) AS totalCtr,
    CAST(SUM(D.epc) AS DOUBLE PRECISION) AS totalEpc,
    CAST(SUM(D.impressions_won) AS DOUBLE PRECISION) AS totalImpressionsWon,
    CAST(SUM(D.platform_margin) AS DOUBLE PRECISION) AS totalPlatformMargin,
    CAST(SUM(D.total_clicks) AS DOUBLE PRECISION) AS totalClicks,
    CAST(SUM(D.total_cost) AS DOUBLE PRECISION) AS totalCost,
    CAST(SUM(D.total_revenue) AS DOUBLE PRECISION) AS totalRevenue,
    CAST(SUM(D.total_spend) AS DOUBLE PRECISION) AS totalSpend,
    CAST(AVG(D.win_percentage) AS DOUBLE PRECISION) AS totalWinPercentage,
    CAST(SUM(D.media_spend) AS DOUBLE PRECISION) AS mediaSpend,
    CAST(SUM(D.total_win) AS DOUBLE PRECISION) AS totalWin,
    CAST(SUM(D.platform_ecpm) AS DOUBLE PRECISION) AS platformEcpm,
    CAST(SUM(D.media_ecpm) AS DOUBLE PRECISION) AS mediaEcpm,
    CAST(SUM(D.platform_spend) AS DOUBLE PRECISION) AS platformSpend,
    CAST(SUM(D.ecpm) AS DOUBLE PRECISION) AS ecpm,
    CAST(MAX(B.rate) AS DOUBLE PRECISION) AS groupPercentage,
    CAST(SUM(V.percent25) AS DOUBLE PRECISION) AS percent25,
    CAST(SUM(V.complete_count) AS DOUBLE PRECISION) AS percent100,
    CAST(SUM(V.percent50) AS DOUBLE PRECISION) AS percent50,
    CAST(SUM(V.percent75) AS DOUBLE PRECISION) AS percent75,
    CAST(SUM(V.start_count) AS DOUBLE PRECISION) AS AudioVideostarts,
    TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS reportDate,
    MAX(B.mmp_token) AS mmpToken
FROM brands A
LEFT JOIN groups B ON B.brand_id = A.brand_id
LEFT JOIN campaigns C ON C.group_id = B.group_id
LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
LEFT JOIN brand_campaign_avg BCA ON BCA.brand_id = A.brand_id
WHERE A.brand_id IN (:brandId)
GROUP BY A.brand_id, B.group_id, BCA.avg_price
""",
		countQuery = """
SELECT COUNT(*)
FROM (
    SELECT A.brand_id, B.group_id
    FROM brands A
    LEFT JOIN groups B ON B.brand_id = A.brand_id
    LEFT JOIN campaigns C ON C.group_id = B.group_id
    WHERE A.brand_id IN (:brandId)
    GROUP BY A.brand_id, B.group_id
) count_table
""",
		nativeQuery = true)
Page<SummaryDailyDTO> findBrandSummaryByBrand(
		@Param("brandId") List<Long> brandId,
		Pageable pageable
);

	@Query(value = """
        SELECT
            A.brand_id AS brandId,
            A.brand_name AS brandName,
            A.status AS brandStatus,
            B.group_id AS groupId,
            B.name AS groupName,
            CAST(B.budget AS DOUBLE PRECISION) AS groupBudget,
            TO_CHAR(B.start_date, 'YYYY-MM-DD') AS startDate,
            TO_CHAR(B.end_date, 'YYYY-MM-DD') AS endDate,
            B.status AS groupStatus,
            C.id AS campaignId,
            C.name AS campaignName,
            CAST(C.budget_limit_daily AS DOUBLE PRECISION) AS campaignBudget,
            TO_CHAR(C.activate_time, 'YYYY-MM-DD') AS campaignStartDate,
            TO_CHAR(C.expire_time, 'YYYY-MM-DD') AS campaignEndDate,
            MAX(C.status) AS campaignStatus,
            CAST(C.cpm_bid AS DOUBLE PRECISION) AS campaignCpmBid,
            CAST(SUM(D.total_request) AS DOUBLE PRECISION) AS totalRequest,
            CAST(SUM(D.total_response) AS DOUBLE PRECISION) AS totalResponse,
            CAST(AVG(D.ctr) AS DOUBLE PRECISION) AS totalCtr,
            CAST(SUM(D.epc) AS DOUBLE PRECISION) AS totalEpc,
            CAST(SUM(D.impressions_won) AS DOUBLE PRECISION) AS totalImpressionsWon,
            CAST(SUM(D.platform_margin) AS DOUBLE PRECISION) AS totalPlatformMargin,
            CAST(SUM(D.total_clicks) AS DOUBLE PRECISION) AS totalClicks,
            CAST(SUM(D.total_cost) AS DOUBLE PRECISION) AS totalCost,
            CAST(SUM(D.total_revenue) AS DOUBLE PRECISION) AS totalRevenue,
            CAST(SUM(D.total_spend) AS DOUBLE PRECISION) AS totalSpend,
            CAST(AVG(D.win_percentage) AS DOUBLE PRECISION) AS totalWinPercentage,
            CAST(SUM(D.media_spend) AS DOUBLE PRECISION) AS mediaSpend,
            CAST(SUM(D.total_win) AS DOUBLE PRECISION) AS totalWin,
            CAST(SUM(D.ecpm) AS DOUBLE PRECISION) AS ecpm,
            CAST(SUM(D.platform_ecpm) AS DOUBLE PRECISION) AS platformEcpm,
            CAST(SUM(D.media_ecpm) AS DOUBLE PRECISION) AS mediaEcpm,
            CAST(SUM(D.platform_spend) AS DOUBLE PRECISION) AS platformSpend,
            CAST(MAX(B.rate) AS DOUBLE PRECISION) AS groupPercentage,
            CAST(SUM(V.percent25) AS DOUBLE PRECISION) AS percent25,
            CAST(SUM(V.complete_count) AS DOUBLE PRECISION) AS percent100,
            CAST(SUM(V.percent50) AS DOUBLE PRECISION) AS percent50,
            CAST(SUM(V.percent75) AS DOUBLE PRECISION) AS percent75,
            CAST(SUM(V.start_count) AS DOUBLE PRECISION) AS AudioVideostarts,
            TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS reportDate,
            MAX(B.mmp_token) AS mmpToken
        FROM brands A
        LEFT JOIN groups B ON B.brand_id = A.brand_id
        LEFT JOIN campaigns C ON C.group_id = B.group_id
        LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
        LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
        WHERE B.group_id IN (:groupId)
        GROUP BY A.brand_id, B.group_id, C.id
        """,
			countQuery = """
        SELECT COUNT(*)
        FROM (
            SELECT A.brand_id, B.group_id, C.id
            FROM brands A
            LEFT JOIN groups B ON B.brand_id = A.brand_id
            LEFT JOIN campaigns C ON C.group_id = B.group_id
            WHERE B.group_id IN (:groupId)
            GROUP BY A.brand_id, B.group_id, C.id
        ) count_table
        """,
			nativeQuery = true)
	Page<SummaryDailyDTO> findBrandSummaryByGroup(
			@Param("groupId") List<Long> groupId,
			Pageable pageable
	);

	@Query(value = """
        SELECT
            A.brand_id AS brandId,
            A.brand_name AS brandName,
            A.status AS brandStatus,
            B.group_id AS groupId,
            B.name AS groupName,
            CAST(B.budget AS DOUBLE PRECISION) AS groupBudget,
            TO_CHAR(B.start_date, 'YYYY-MM-DD') AS startDate,
            TO_CHAR(B.end_date, 'YYYY-MM-DD') AS endDate,
            B.status AS groupStatus,
            C.id AS campaignId,
            C.name AS campaignName,
            CAST(C.budget_limit_daily AS DOUBLE PRECISION) AS campaignBudget,
            TO_CHAR(C.activate_time, 'YYYY-MM-DD') AS campaignStartDate,
            TO_CHAR(C.expire_time, 'YYYY-MM-DD') AS campaignEndDate,
            MAX(C.status) AS campaignStatus,
            CAST(C.cpm_bid AS DOUBLE PRECISION) AS campaignCpmBid,
            CAST(SUM(D.total_request) AS DOUBLE PRECISION) AS totalRequest,
            CAST(SUM(D.total_response) AS DOUBLE PRECISION) AS totalResponse,
            CAST(AVG(D.ctr) AS DOUBLE PRECISION) AS totalCtr,
            CAST(SUM(D.epc) AS DOUBLE PRECISION) AS totalEpc,
            CAST(SUM(D.impressions_won) AS DOUBLE PRECISION) AS totalImpressionsWon,
            CAST(SUM(D.platform_margin) AS DOUBLE PRECISION) AS totalPlatformMargin,
            CAST(SUM(D.total_clicks) AS DOUBLE PRECISION) AS totalClicks,
            CAST(SUM(D.total_cost) AS DOUBLE PRECISION) AS totalCost,
            CAST(SUM(D.total_revenue) AS DOUBLE PRECISION) AS totalRevenue,
            CAST(SUM(D.total_spend) AS DOUBLE PRECISION) AS totalSpend,
            CAST(AVG(D.win_percentage) AS DOUBLE PRECISION) AS totalWinPercentage,
            CAST(SUM(D.media_spend) AS DOUBLE PRECISION) AS mediaSpend,
            CAST(SUM(D.total_win) AS DOUBLE PRECISION) AS totalWin,
            CAST(SUM(D.platform_ecpm) AS DOUBLE PRECISION) AS platformEcpm,
            CAST(SUM(D.media_ecpm) AS DOUBLE PRECISION) AS mediaEcpm,
            CAST(SUM(D.platform_spend) AS DOUBLE PRECISION) AS platformSpend,
            CAST(SUM(D.ecpm) AS DOUBLE PRECISION) AS ecpm,
            CAST(MAX(B.rate) AS DOUBLE PRECISION) AS groupPercentage,
            CAST(SUM(V.percent25) AS DOUBLE PRECISION) AS percent25,
            CAST(SUM(V.complete_count) AS DOUBLE PRECISION) AS percent100,
            CAST(SUM(V.percent50) AS DOUBLE PRECISION) AS percent50,
            CAST(SUM(V.percent75) AS DOUBLE PRECISION) AS percent75,
            CAST(SUM(V.start_count) AS DOUBLE PRECISION) AS AudioVideostarts,
            MAX(C.flight_startdate) AS reportDate,
            MAX(B.mmp_token) AS mmpToken
        FROM brands A
        LEFT JOIN groups B ON B.brand_id = A.brand_id
        LEFT JOIN campaigns C ON C.group_id = B.group_id
        LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
        LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
        WHERE C.id IN (:campaignId)
        GROUP BY A.brand_id, B.group_id, C.id
        """,
			countQuery = """
        SELECT COUNT(*)
        FROM (
            SELECT A.brand_id, B.group_id, C.id
            FROM brands A
            LEFT JOIN groups B ON B.brand_id = A.brand_id
            LEFT JOIN campaigns C ON C.group_id = B.group_id
            WHERE C.id IN (:campaignId)
            GROUP BY A.brand_id, B.group_id, C.id
        ) count_table
        """,
			nativeQuery = true)
	Page<SummaryDailyDTO> findBrandSummaryByCampaign(
			@Param("campaignId") List<Long> campaignId,
			Pageable pageable
	);




	@Query(value = """
        SELECT 0 AS brandId, 'default' AS brandName, 1 as brandStatus,
               CAST(0 AS BIGINT) as groupId, '' as groupName, CAST(0 AS DOUBLE PRECISION) AS groupBudget,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS startDate, TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS endDate,
               0 as groupStatus, CAST(0 AS BIGINT) as campaignId, '' as campaignName,
               CAST(0 AS DOUBLE PRECISION) AS campaignBudget,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS campaignStartDate,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS campaignEndDate,
               MAX(C.status) as campaignStatus, CAST(0 AS DOUBLE PRECISION) AS campaignCpmBid,
               CAST(SUM(D.total_request) AS DOUBLE PRECISION)      AS totalRequest,
               CAST(SUM(D.total_response) AS DOUBLE PRECISION)     AS totalResponse,
               CAST(AVG(D.ctr) AS DOUBLE PRECISION)                AS totalCtr,
               CAST(SUM(D.epc) AS DOUBLE PRECISION)                AS totalEpc,
               CAST(SUM(D.impressions_won) AS DOUBLE PRECISION)    AS totalImpressionsWon,
               CAST(SUM(D.platform_margin) AS DOUBLE PRECISION)    AS totalPlatformMargin,
               CAST(SUM(D.total_clicks) AS DOUBLE PRECISION)       AS totalClicks,
               CAST(SUM(D.total_cost) AS DOUBLE PRECISION)         AS totalCost,
               CAST(SUM(D.total_revenue) AS DOUBLE PRECISION)      AS totalRevenue,
               CAST(SUM(D.total_spend) AS DOUBLE PRECISION)        AS totalSpend,
               CAST(AVG(D.win_percentage) AS DOUBLE PRECISION)     AS totalWinPercentage,
               CAST(SUM(D.media_spend) AS DOUBLE PRECISION)        AS mediaSpend,
               CAST(SUM(D.total_win) AS DOUBLE PRECISION)          AS totalWin,
               CAST(SUM(D.platform_ecpm) AS DOUBLE PRECISION)      AS platformEcpm,
               CAST(SUM(D.media_ecpm) AS DOUBLE PRECISION)         AS mediaEcpm,
               CAST(SUM(D.platform_spend) AS DOUBLE PRECISION)     AS platformSpend,
               CAST(SUM(D.ecpm) AS DOUBLE PRECISION)               AS ecpm,
               CAST(MAX(B.rate) AS DOUBLE PRECISION)               AS groupPercentage,
               CAST(SUM(V.percent25) AS DOUBLE PRECISION)          AS percent25,
               CAST(SUM(V.complete_count) AS DOUBLE PRECISION)     AS percent100,
               CAST(SUM(V.percent50) AS DOUBLE PRECISION)          AS percent50,
               CAST(SUM(V.percent75) AS DOUBLE PRECISION)          AS percent75,
               CAST(SUM(V.start_count) AS DOUBLE PRECISION)        AS AudioVideostarts,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') as reportDate,
               MAX(B.mmp_token) AS mmpToken
        FROM brands A
        LEFT JOIN groups B ON B.brand_id = A.brand_id
        LEFT JOIN campaigns C ON C.group_id = B.group_id
        LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
        LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
        WHERE DATE(D.date) BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
        GROUP BY A.brand_id
        """,
			countQuery = """
        SELECT COUNT(*)
        FROM (
            SELECT A.brand_id
            FROM brands A
            LEFT JOIN groups B ON B.brand_id = A.brand_id
            LEFT JOIN campaigns C ON C.group_id = B.group_id
            LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
            LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
            WHERE DATE(D.date) BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
            GROUP BY A.brand_id
        ) count_table
        """,
			nativeQuery = true)
	Page<SummaryDailyDTO> findBrandSummaryByDate(
			@Param("startDate") String startDate,
			@Param("endDate") String endDate,
			Pageable pageable
	);


	@Query(value = """
        SELECT A.brand_id AS brandId,
               A.brand_name AS brandName,
               A.status AS brandStatus,
               0 AS groupId,
               '' AS groupName,
               CAST(0 AS DOUBLE PRECISION) AS groupBudget,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS startDate,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS endDate,
               0 AS groupStatus,
               0 AS campaignId,
               '' AS campaignName,
               CAST(0 AS DOUBLE PRECISION) AS campaignBudget,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS campaignStartDate,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS campaignEndDate,
               MAX(C.status) AS campaignStatus,
               CAST(0 AS DOUBLE PRECISION) AS campaignCpmBid,
               CAST(SUM(D.total_request) AS DOUBLE PRECISION) AS totalRequest,
               CAST(SUM(D.total_response) AS DOUBLE PRECISION) AS totalResponse,
               CAST(AVG(D.ctr) AS DOUBLE PRECISION) AS totalCtr,
               CAST(SUM(D.epc) AS DOUBLE PRECISION) AS totalEpc,
               CAST(SUM(D.impressions_won) AS DOUBLE PRECISION) AS totalImpressionsWon,
               CAST(SUM(D.platform_margin) AS DOUBLE PRECISION) AS totalPlatformMargin,
               CAST(SUM(D.total_clicks) AS DOUBLE PRECISION) AS totalClicks,
               CAST(SUM(D.total_cost) AS DOUBLE PRECISION) AS totalCost,
               CAST(SUM(D.total_revenue) AS DOUBLE PRECISION) AS totalRevenue,
               CAST(SUM(D.total_spend) AS DOUBLE PRECISION) AS totalSpend,
               CAST(AVG(D.win_percentage) AS DOUBLE PRECISION) AS totalWinPercentage,
               CAST(SUM(D.media_spend) AS DOUBLE PRECISION) AS mediaSpend,
               CAST(SUM(D.total_win) AS DOUBLE PRECISION) AS totalWin,
               CAST(SUM(D.platform_ecpm) AS DOUBLE PRECISION) AS platformEcpm,
               CAST(SUM(D.media_ecpm) AS DOUBLE PRECISION) AS mediaEcpm,
               CAST(SUM(D.platform_spend) AS DOUBLE PRECISION) AS platformSpend,
               CAST(SUM(D.ecpm) AS DOUBLE PRECISION) AS ecpm,
               CAST(MAX(B.rate) AS DOUBLE PRECISION) AS groupPercentage,
               CAST(SUM(V.percent25) AS DOUBLE PRECISION) AS percent25,
               CAST(SUM(V.complete_count) AS DOUBLE PRECISION) AS percent100,
               CAST(SUM(V.percent50) AS DOUBLE PRECISION) AS percent50,
               CAST(SUM(V.percent75) AS DOUBLE PRECISION) AS percent75,
               CAST(SUM(V.start_count) AS DOUBLE PRECISION) AS AudioVideostarts,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS reportDate,
               MAX(B.mmp_token) AS mmpToken
        FROM brands A
        LEFT JOIN admin F ON A.brand_id = ANY(F.brand_id)
        LEFT JOIN groups B ON B.brand_id = A.brand_id
        LEFT JOIN campaigns C ON C.group_id = B.group_id
        LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
        LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
        WHERE F.user_id = :userId
          AND DATE(D.date) BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
        GROUP BY A.brand_id
        """,
			countQuery = """
        SELECT COUNT(*)
        FROM (
            SELECT A.brand_id
            FROM brands A
            LEFT JOIN admin F ON A.brand_id = ANY(F.brand_id)
            LEFT JOIN groups B ON B.brand_id = A.brand_id
            LEFT JOIN campaigns C ON C.group_id = B.group_id
            LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
            LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
            WHERE F.user_id = :userId
              AND DATE(D.date) BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
            GROUP BY A.brand_id
        ) count_table
        """,
			nativeQuery = true)
	Page<SummaryDailyDTO> findBrandSummaryByUserByDate(
			@Param("userId") Long userId,
			@Param("startDate") String startDate,
			@Param("endDate") String endDate,
			Pageable pageable
	);


@Query(value = """
        SELECT A.brand_id AS brandId, A.brand_name AS brandName, A.status as brandStatus,
               CAST(CAST(B.group_id AS DOUBLE PRECISION) AS BIGINT) as groupId,
               B.name as groupName, CAST(B.budget AS DOUBLE PRECISION) AS groupBudget,
               TO_CHAR(B.start_date, 'YYYY-MM-DD') AS startDate,
               TO_CHAR(B.end_date, 'YYYY-MM-DD') AS endDate,
               B.status as groupStatus,
               CAST(CAST(0 AS DOUBLE PRECISION) AS BIGINT) as campaignId,
               '' as campaignName,
               CAST(0 AS DOUBLE PRECISION) AS campaignBudget,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS campaignStartDate,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS campaignEndDate,
               MAX(C.status) as campaignStatus,
               CAST(0 AS DOUBLE PRECISION) AS campaignCpmBid,
               CAST(SUM(D.total_request) AS DOUBLE PRECISION) AS totalRequest,
               CAST(SUM(D.total_response) AS DOUBLE PRECISION) AS totalResponse,
               CAST(AVG(D.ctr) AS DOUBLE PRECISION) AS totalCtr,
               CAST(SUM(D.epc) AS DOUBLE PRECISION) AS totalEpc,
               CAST(SUM(D.impressions_won) AS DOUBLE PRECISION) AS totalImpressionsWon,
               CAST(SUM(D.platform_margin) AS DOUBLE PRECISION) AS totalPlatformMargin,
               CAST(SUM(D.total_clicks) AS DOUBLE PRECISION) AS totalClicks,
               CAST(SUM(D.total_cost) AS DOUBLE PRECISION) AS totalCost,
               CAST(SUM(D.total_revenue) AS DOUBLE PRECISION) AS totalRevenue,
               CAST(SUM(D.total_spend) AS DOUBLE PRECISION) AS totalSpend,
               CAST(AVG(D.win_percentage) AS DOUBLE PRECISION) AS totalWinPercentage,
               CAST(SUM(D.media_spend) AS DOUBLE PRECISION) AS mediaSpend,
               CAST(SUM(D.total_win) AS DOUBLE PRECISION) AS totalWin,
               CAST(SUM(D.platform_ecpm) AS DOUBLE PRECISION) AS platformEcpm,
               CAST(SUM(D.media_ecpm) AS DOUBLE PRECISION) AS mediaEcpm,
               CAST(SUM(D.platform_spend) AS DOUBLE PRECISION) AS platformSpend,
               CAST(SUM(D.ecpm) AS DOUBLE PRECISION) AS ecpm,
               CAST(MAX(B.rate) AS DOUBLE PRECISION) AS groupPercentage,
               CAST(SUM(V.percent25) AS DOUBLE PRECISION) AS percent25,
               CAST(SUM(V.complete_count) AS DOUBLE PRECISION) AS percent100,
               CAST(SUM(V.percent50) AS DOUBLE PRECISION) AS percent50,
               CAST(SUM(V.percent75) AS DOUBLE PRECISION) AS percent75,
               CAST(SUM(V.start_count) AS DOUBLE PRECISION) AS AudioVideostarts,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') as reportDate,
               MAX(B.mmp_token) AS mmpToken
        FROM brands A
        LEFT JOIN groups B ON B.brand_id = A.brand_id
        LEFT JOIN campaigns C ON C.group_id = B.group_id
        LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
        LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
        WHERE A.brand_id IN (:brandId)
          AND DATE(D.date) BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
        GROUP BY A.brand_id, B.group_id
        """,
		countQuery = """
        SELECT COUNT(*)
        FROM (
            SELECT A.brand_id, B.group_id
            FROM brands A
            LEFT JOIN groups B ON B.brand_id = A.brand_id
            LEFT JOIN campaigns C ON C.group_id = B.group_id
            LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
            LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
            WHERE A.brand_id IN (:brandId)
              AND DATE(D.date) BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
            GROUP BY A.brand_id, B.group_id
        ) count_table
        """,
		nativeQuery = true)
Page<SummaryDailyDTO> findBrandSummaryByBrandByDate(
		@Param("brandId") List<Long> brandId,
		@Param("startDate") String startDate,
		@Param("endDate") String endDate,
		Pageable pageable
);


@Query(value = """
        SELECT A.brand_id AS brandId,
               A.brand_name AS brandName,
               A.status AS brandStatus,
               B.group_id AS groupId,
               B.name AS groupName,
               CAST(B.budget AS DOUBLE PRECISION) AS groupBudget,
               TO_CHAR(B.start_date, 'YYYY-MM-DD') AS startDate,
               TO_CHAR(B.end_date, 'YYYY-MM-DD') AS endDate,
               B.status AS groupStatus,
               C.id AS campaignId,
               C.name AS campaignName,
               CAST(C.budget_limit_daily AS DOUBLE PRECISION) AS campaignBudget,
               TO_CHAR(C.activate_time, 'YYYY-MM-DD') AS campaignStartDate,
               TO_CHAR(C.expire_time, 'YYYY-MM-DD') AS campaignEndDate,
               MAX(C.status) AS campaignStatus,
               CAST(C.cpm_bid AS DOUBLE PRECISION) AS campaignCpmBid,
               CAST(SUM(D.total_request) AS DOUBLE PRECISION) AS totalRequest,
               CAST(SUM(D.total_response) AS DOUBLE PRECISION) AS totalResponse,
               CAST(AVG(D.ctr) AS DOUBLE PRECISION) AS totalCtr,
               CAST(SUM(D.epc) AS DOUBLE PRECISION) AS totalEpc,
               CAST(SUM(D.impressions_won) AS DOUBLE PRECISION) AS totalImpressionsWon,
               CAST(SUM(D.platform_margin) AS DOUBLE PRECISION) AS totalPlatformMargin,
               CAST(SUM(D.total_clicks) AS DOUBLE PRECISION) AS totalClicks,
               CAST(SUM(D.total_cost) AS DOUBLE PRECISION) AS totalCost,
               CAST(SUM(D.total_revenue) AS DOUBLE PRECISION) AS totalRevenue,
               CAST(SUM(D.total_spend) AS DOUBLE PRECISION) AS totalSpend,
               CAST(AVG(D.win_percentage) AS DOUBLE PRECISION) AS totalWinPercentage,
               CAST(SUM(D.media_spend) AS DOUBLE PRECISION) AS mediaSpend,
               CAST(SUM(D.total_win) AS DOUBLE PRECISION) AS totalWin,
               CAST(SUM(D.platform_ecpm) AS DOUBLE PRECISION) AS platformEcpm,
               CAST(SUM(D.media_ecpm) AS DOUBLE PRECISION) AS mediaEcpm,
               CAST(SUM(D.platform_spend) AS DOUBLE PRECISION) AS platformSpend,
               CAST(SUM(D.ecpm) AS DOUBLE PRECISION) AS ecpm,
               CAST(MAX(B.rate) AS DOUBLE PRECISION) AS groupPercentage,
               CAST(SUM(V.percent25) AS DOUBLE PRECISION) AS percent25,
               CAST(SUM(V.complete_count) AS DOUBLE PRECISION) AS percent100,
               CAST(SUM(V.percent50) AS DOUBLE PRECISION) AS percent50,
               CAST(SUM(V.percent75) AS DOUBLE PRECISION) AS percent75,
               CAST(SUM(V.start_count) AS DOUBLE PRECISION) AS AudioVideostarts,
               TO_CHAR(CURRENT_DATE, 'YYYY-MM-DD') AS reportDate,
               MAX(B.mmp_token) AS mmpToken
        FROM brands A
        LEFT JOIN groups B ON B.brand_id = A.brand_id
        LEFT JOIN campaigns C ON C.group_id = B.group_id
        LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
        LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
        WHERE B.group_id IN (:groupId)
          AND DATE(D.date) BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
        GROUP BY A.brand_id, B.group_id, C.id
        """,
		countQuery = """
        SELECT COUNT(*)
        FROM (
            SELECT A.brand_id, B.group_id, C.id
            FROM brands A
            LEFT JOIN groups B ON B.brand_id = A.brand_id
            LEFT JOIN campaigns C ON C.group_id = B.group_id
            LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
            LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
            WHERE B.group_id IN (:groupId)
              AND DATE(D.date) BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
            GROUP BY A.brand_id, B.group_id, C.id
        ) count_table
        """,
		nativeQuery = true)
Page<SummaryDailyDTO> findBrandSummaryByGroupByDate(
		@Param("groupId") List<Long> groupId,
		@Param("startDate") String startDate,
		@Param("endDate") String endDate,
		Pageable pageable
);

	@Query(
			value = """
        SELECT A.brand_id                                          AS brandId,
               A.brand_name                                        AS brandName,
               A.status                                            AS brandStatus,
               B.group_id                                          AS groupId,
               B.name                                              AS groupName,
               CAST(B.budget AS DOUBLE PRECISION)                  AS groupBudget,
               TO_CHAR(B.start_date, 'YYYY-MM-DD')                 AS startDate,
               TO_CHAR(B.end_date, 'YYYY-MM-DD')                   AS endDate,
               B.status                                            AS groupStatus,
               C.id                                                AS campaignId,
               C.name                                              AS campaignName,
               CAST(C.budget_limit_daily AS DOUBLE PRECISION)      AS campaignBudget,
               TO_CHAR(C.activate_time, 'YYYY-MM-DD')              AS campaignStartDate,
               TO_CHAR(C.expire_time, 'YYYY-MM-DD')                AS campaignEndDate,
               MAX(C.status)                                       AS campaignStatus,
               CAST(C.cpm_bid AS DOUBLE PRECISION)                 AS campaignCpmBid,
               CAST(SUM(D.total_request) AS DOUBLE PRECISION)      AS totalRequest,
               CAST(SUM(D.total_response) AS DOUBLE PRECISION)     AS totalResponse,
               CAST(AVG(D.ctr) AS DOUBLE PRECISION)                AS totalCtr,
               CAST(SUM(D.epc) AS DOUBLE PRECISION)                AS totalEpc,
               CAST(SUM(D.impressions_won) AS DOUBLE PRECISION)    AS totalImpressionsWon,
               CAST(SUM(D.platform_margin) AS DOUBLE PRECISION)    AS totalPlatformMargin,
               CAST(SUM(D.total_clicks) AS DOUBLE PRECISION)       AS totalClicks,
               CAST(SUM(D.total_cost) AS DOUBLE PRECISION)         AS totalCost,
               CAST(SUM(D.total_revenue) AS DOUBLE PRECISION)      AS totalRevenue,
               CAST(SUM(D.total_spend) AS DOUBLE PRECISION)        AS totalSpend,
               CAST(AVG(D.win_percentage) AS DOUBLE PRECISION)     AS totalWinPercentage,
               CAST(SUM(D.media_spend) AS DOUBLE PRECISION)        AS mediaSpend,
               CAST(SUM(D.total_win) AS DOUBLE PRECISION)          AS totalWin,
               CAST(SUM(D.platform_ecpm) AS DOUBLE PRECISION)      AS platformEcpm,
               CAST(SUM(D.media_ecpm) AS DOUBLE PRECISION)         AS mediaEcpm,
               CAST(SUM(D.platform_spend) AS DOUBLE PRECISION)     AS platformSpend,
               CAST(SUM(D.ecpm) AS DOUBLE PRECISION)               AS ecpm,
               CAST(MAX(B.rate) AS DOUBLE PRECISION)               AS groupPercentage,
               CAST(SUM(V.percent25) AS DOUBLE PRECISION)          AS percent25,
               CAST(SUM(V.complete_count) AS DOUBLE PRECISION)     AS percent100,
               CAST(SUM(V.percent50) AS DOUBLE PRECISION)          AS percent50,
               CAST(SUM(V.percent75) AS DOUBLE PRECISION)          AS percent75,
               CAST(SUM(V.start_count) AS DOUBLE PRECISION)        AS AudioVideostarts,
               MAX(C.flight_startdate)                             AS reportDate,
               MAX(B.mmp_token)                                    AS mmpToken
        FROM brands A
        LEFT JOIN groups B ON B.brand_id = A.brand_id
        LEFT JOIN campaigns C ON C.group_id = B.group_id
        LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
        LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
        WHERE C.id IN (:campaignId)
          AND DATE(D.date) BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
        GROUP BY A.brand_id, B.group_id, C.id
        """,
			countQuery = """
        SELECT COUNT(*)
        FROM (
            SELECT C.id
            FROM brands A
            LEFT JOIN groups B ON B.brand_id = A.brand_id
            LEFT JOIN campaigns C ON C.group_id = B.group_id
            LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
            LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
            WHERE C.id IN (:campaignId)
              AND DATE(D.date) BETWEEN CAST(:startDate AS DATE) AND CAST(:endDate AS DATE)
            GROUP BY A.brand_id, B.group_id, C.id
        ) t
        """,
			nativeQuery = true
	)
	Page<SummaryDailyDTO> findBrandSummaryByCampaignByDate(
			@Param("campaignId") List<Long> campaignId,
			@Param("startDate") String startDate,
			@Param("endDate") String endDate,
			Pageable pageable
	);

@Query(value = """
        SELECT
               CAST(0 AS BIGINT) AS brandId,
               'default' AS brandName,
               1 AS brandStatus,
               CAST(0 AS BIGINT) AS groupId,
               'default' AS groupName,
               CAST(0 AS DOUBLE PRECISION) AS groupBudget,
               TO_CHAR(now(), 'YYYY-MM-DD') AS startDate,
               TO_CHAR(now(), 'YYYY-MM-DD') AS endDate,
               1 AS groupStatus,
               C.id AS campaignId,
               C.name AS campaignName,
               CAST(C.budget_limit_daily AS DOUBLE PRECISION) AS campaignBudget,
               TO_CHAR(C.activate_time, 'YYYY-MM-DD') AS campaignStartDate,
               TO_CHAR(C.expire_time, 'YYYY-MM-DD') AS campaignEndDate,
               CAST(C.status AS VARCHAR) AS campaignStatus,
               CAST(C.cpm_bid AS DOUBLE PRECISION) AS campaignCpmBid,
               CAST(COALESCE(SUM(D.total_request),0) AS DOUBLE PRECISION) AS totalRequest,
               CAST(COALESCE(SUM(D.total_response),0) AS DOUBLE PRECISION) AS totalResponse,
               CAST(COALESCE(AVG(D.ctr),0) AS DOUBLE PRECISION) AS totalCtr,
               CAST(COALESCE(SUM(D.epc),0) AS DOUBLE PRECISION) AS totalEpc,
               CAST(COALESCE(SUM(D.impressions_won),0) AS DOUBLE PRECISION) AS totalImpressionsWon,
               CAST(COALESCE(SUM(D.platform_margin),0) AS DOUBLE PRECISION) AS totalPlatformMargin,
               CAST(COALESCE(SUM(D.total_clicks),0) AS DOUBLE PRECISION) AS totalClicks,
               CAST(COALESCE(SUM(D.total_cost),0) AS DOUBLE PRECISION) AS totalCost,
               CAST(COALESCE(SUM(D.total_revenue),0) AS DOUBLE PRECISION) AS totalRevenue,
               CAST(COALESCE(SUM(D.total_spend),0) AS DOUBLE PRECISION) AS totalSpend,
               CAST(COALESCE(AVG(D.win_percentage),0) AS DOUBLE PRECISION) AS totalWinPercentage,
               CAST(COALESCE(SUM(D.media_spend),0) AS DOUBLE PRECISION) AS mediaSpend,
               CAST(COALESCE(SUM(D.total_win),0) AS DOUBLE PRECISION) AS totalWin,
               CAST(COALESCE(SUM(D.platform_ecpm),0) AS DOUBLE PRECISION) AS platformEcpm,
               CAST(COALESCE(SUM(D.media_ecpm),0) AS DOUBLE PRECISION) AS mediaEcpm,
               CAST(COALESCE(SUM(D.platform_spend),0) AS DOUBLE PRECISION) AS platformSpend,
               CAST(COALESCE(SUM(D.ecpm),0) AS DOUBLE PRECISION) AS ecpm,
               CAST(MAX(0) AS DOUBLE PRECISION) AS groupPercentage,
               CAST(COALESCE(SUM(V.percent25),0) AS DOUBLE PRECISION) AS percent25,
               CAST(COALESCE(SUM(V.complete_count),0) AS DOUBLE PRECISION) AS percent100,
               CAST(COALESCE(SUM(V.percent50),0) AS DOUBLE PRECISION) AS percent50,
               CAST(COALESCE(SUM(V.percent75),0) AS DOUBLE PRECISION) AS percent75,
               CAST(COALESCE(SUM(V.start_count),0) AS DOUBLE PRECISION) AS AudioVideostarts,
               TO_CHAR(generated_dates.date, 'YYYY-MM-DD') AS reportDate,
               '' AS mmpToken
        FROM campaigns C
        CROSS JOIN (
            SELECT generate_series(
                CAST(:startDate AS DATE),
                CAST(:endDate AS DATE),
                INTERVAL '1 day'
            )::DATE AS date
        ) generated_dates
        LEFT JOIN kibana_formula_archive D
            ON D.campaign_id = C.id
           AND DATE(D.date) = generated_dates.date
        LEFT JOIN kibana_video_event_report V
            ON V.campaign_id = C.id
           AND DATE(V.date) = generated_dates.date
        WHERE C.id IN (:campaignId)
        GROUP BY C.id, generated_dates.date
        ORDER BY generated_dates.date DESC
        """,
		countQuery = """
        SELECT COUNT(*)
        FROM (
            SELECT C.id, generated_dates.date
            FROM campaigns C
            CROSS JOIN (
                SELECT generate_series(
                    CAST(:startDate AS DATE),
                    CAST(:endDate AS DATE),
                    INTERVAL '1 day'
                )::DATE AS date
            ) generated_dates
            WHERE C.id IN (:campaignId)
            GROUP BY C.id, generated_dates.date
        ) count_table
        """,
		nativeQuery = true)
Page<SummaryDailyDTO> findBrandSummaryByCampaignByDateByDetails(
		@Param("campaignId") List<Long> campaignId,
		@Param("startDate") String startDate,
		@Param("endDate") String endDate,
		Pageable pageable
);

@Query(value = """
        SELECT A.brand_id AS brandId,
               A.brand_name AS brandName,
               A.status AS brandStatus,
               B.group_id AS groupId,
               B.name AS groupName,
               CAST(B.budget AS DOUBLE PRECISION) AS groupBudget,
               TO_CHAR(B.start_date, 'YYYY-MM-DD') AS startDate,
               TO_CHAR(B.end_date, 'YYYY-MM-DD') AS endDate,
               B.status AS groupStatus,
               C.id AS campaignId,
               C.name AS campaignName,
               CAST(C.budget_limit_daily AS DOUBLE PRECISION) AS campaignBudget,
               TO_CHAR(C.activate_time, 'YYYY-MM-DD') AS campaignStartDate,
               TO_CHAR(C.expire_time, 'YYYY-MM-DD') AS campaignEndDate,
               MAX(C.status) AS campaignStatus,
               CAST(C.cpm_bid AS DOUBLE PRECISION) AS campaignCpmBid,
               CAST(SUM(D.total_request) AS DOUBLE PRECISION) AS totalRequest,
               CAST(SUM(D.total_response) AS DOUBLE PRECISION) AS totalResponse,
               CAST(AVG(D.ctr) AS DOUBLE PRECISION) AS totalCtr,
               CAST(SUM(D.epc) AS DOUBLE PRECISION) AS totalEpc,
               CAST(SUM(D.impressions_won) AS DOUBLE PRECISION) AS totalImpressionsWon,
               CAST(SUM(D.platform_margin) AS DOUBLE PRECISION) AS totalPlatformMargin,
               CAST(SUM(D.total_clicks) AS DOUBLE PRECISION) AS totalClicks,
               CAST(SUM(D.total_cost) AS DOUBLE PRECISION) AS totalCost,
               CAST(SUM(D.total_revenue) AS DOUBLE PRECISION) AS totalRevenue,
               CAST(SUM(D.total_spend) AS DOUBLE PRECISION) AS totalSpend,
               CAST(AVG(D.win_percentage) AS DOUBLE PRECISION) AS totalWinPercentage,
               CAST(SUM(D.media_spend) AS DOUBLE PRECISION) AS mediaSpend,
               CAST(SUM(D.total_win) AS DOUBLE PRECISION) AS totalWin,
               CAST(SUM(D.platform_ecpm) AS DOUBLE PRECISION) AS platformEcpm,
               CAST(SUM(D.media_ecpm) AS DOUBLE PRECISION) AS mediaEcpm,
               CAST(SUM(D.platform_spend) AS DOUBLE PRECISION) AS platformSpend,
               CAST(SUM(D.ecpm) AS DOUBLE PRECISION) AS ecpm,
               CAST(MAX(B.rate) AS DOUBLE PRECISION) AS groupPercentage,
               CAST(SUM(V.percent25) AS DOUBLE PRECISION) AS percent25,
               CAST(SUM(V.complete_count) AS DOUBLE PRECISION) AS percent100,
               CAST(SUM(V.percent50) AS DOUBLE PRECISION) AS percent50,
               CAST(SUM(V.percent75) AS DOUBLE PRECISION) AS percent75,
               CAST(SUM(V.start_count) AS DOUBLE PRECISION) AS AudioVideostarts,
               TO_CHAR(D.date, 'YYYY-MM-DD') AS reportDate,
               MAX(B.mmp_token) AS mmpToken
        FROM brands A
        LEFT JOIN groups B ON B.brand_id = A.brand_id
        LEFT JOIN campaigns C ON C.group_id = B.group_id
        LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
        LEFT JOIN kibana_video_event_report V ON V.campaign_id = D.id
        WHERE C.id IN (:campaignId)
        GROUP BY A.brand_id, B.group_id, C.id, DATE(D.date), D.date
        ORDER BY DATE(D.date) DESC
        """,
		countQuery = """
        SELECT COUNT(*)
        FROM (
            SELECT A.brand_id, B.group_id, C.id, DATE(D.date)
            FROM brands A
            LEFT JOIN groups B ON B.brand_id = A.brand_id
            LEFT JOIN campaigns C ON C.group_id = B.group_id
            LEFT JOIN kibana_formula_archive D ON D.campaign_id = C.id
            WHERE C.id IN (:campaignId)
            GROUP BY A.brand_id, B.group_id, C.id, DATE(D.date)
        ) count_table
        """,
		nativeQuery = true)
Page<SummaryDailyDTO> findBrandSummaryByCampaignByDetails(
		@Param("campaignId") List<Long> campaignId,
		Pageable pageable
);

}
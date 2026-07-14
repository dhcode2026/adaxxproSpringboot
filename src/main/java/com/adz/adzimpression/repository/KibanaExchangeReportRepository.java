package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaExchangeReport;
import com.adz.adzimpression.payload.kibanaexchangereport.InformationKibanaExchangeReport;
import com.adz.adzimpression.payload.kibanaexchangereport.InformationKibanaExchangeReportHourly;
import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;




@Repository
public interface KibanaExchangeReportRepository extends JpaRepository<KibanaExchangeReport,Integer> {

    @Query(value = """

          SELECT temp.*,temp1.*,temp2.*
              FROM (
                  SELECT
                      MAX(A.kibana_exchange_report_id) AS kibanaExchangeReportId,
                      SUM(A.media_ecpm) AS mediaEcpm,
                      SUM(A.media_spend) AS mediaSpend,
                      SUM(A.total_request) AS totalRequest,
                      SUM(A.total_response) AS totalResponse,
          			  SUM(A.impression) AS impression,
          			  SUM(A.clicks) AS clicks,
                      MAX(A.name) AS name,
                      AVG(A.total_fill_rate) AS totalFillRate,
                      MAX(date(A.hour)) AS createdAt,
                      MAX(A.name) AS Aaexchange
                  FROM kibana_exchange_report A
                  WHERE A.name = :name
                    AND date(A.hour)  BETWEEN :startDate AND :endDate
                  GROUP BY date(A.hour) order by date(A.hour) desc
              ) temp
          
              left JOIN (
                  SELECT
                      SUM(B.total_win) AS totalWin,
                      SUM(B.total_clicks) AS totalClicks,
                      SUM((B.total_win/1000)*cm.price) AS revenue,
                      SUM(B.total_request) AS etotalrequest,
                      SUM(B.total_response) AS etotal_response,
                      MAX(B.exchange) AS bexchange,
                      TO_CHAR(B.date, 'YYYY-MM-DD') AS reportDate
                  FROM kibana_formula_archive B
                  join campaigns cm on cm.id=b.campaign_id
                  WHERE B.exchange = :name
                    AND B.date  BETWEEN :startDate AND :endDate
                  GROUP BY B.date
              ) temp1
              ON temp1.bexchange = temp.Aaexchange
              AND temp1.reportDate = TO_CHAR(temp.createdAt, 'YYYY-MM-DD')
          
              LEFT JOIN (
                  SELECT
                      AVG(A.cpm_bid::numeric)::double precision AS cmpBid,
                      AVG(A.platform_margin::numeric)::double precision AS platformMargin
          
                  FROM campaigns A
                  LEFT JOIN kibana_formula_archive B
                      ON B.campaign_id = A.id
                  WHERE B.date BETWEEN :startDate AND :endDate
              ) temp2
              ON 1=1
              ORDER BY temp.createdAt desc;
""",nativeQuery = true)
    List<InformationKibanaExchangeReport> findAllDataByDate(String name, Date startDate, Date endDate);

    @Query(value = """
   SELECT temp.*,temp1.*, temp2.*
   FROM (
       SELECT MAX(A.kibana_exchange_report_id) AS kibanaExchangeReportId, SUM(A.media_ecpm) AS mediaEcpm, SUM(A.media_spend) AS mediaSpend,
           SUM(A.total_request) AS totalRequest,SUM(A.total_response) AS totalResponse,SUM(A.impression) AS impression,SUM(A.clicks) AS clicks,MAX(A.name) AS name,
           AVG(A.total_fill_rate) AS totalFillRate,MAX(A.created_at::date) AS createdAt, MAX(A.name) AS Aaexchange
       FROM kibana_exchange_report A WHERE A.name = :name
   ) temp
   INNER JOIN ( SELECT  SUM(B.total_win) AS totalWin,SUM(B.total_clicks) AS totalClicks,SUM(B.media_spend) AS revenue,
          SUM(B.total_request) AS etotalrequest,SUM(B.total_response) AS etotalresponse, MAX(B.exchange) AS bexchange,TO_CHAR(MAX(B.date), 'YYYY-MM-DD') AS reportDate FROM kibana_formula_archive B
       WHERE B.exchange = :name
   ) temp1
       ON temp1.bexchange = temp.Aaexchange
   LEFT JOIN (
       SELECT
         AVG(A.cpm_bid::numeric)::double precision AS cmpBid,
         AVG(A.platform_margin::numeric)::double precision AS platformMargin
       FROM campaigns A
       LEFT JOIN kibana_formula_archive B
           ON B.campaign_id = A.id
   ) temp2
       ON 1 = 1
""",nativeQuery = true)
    List<InformationKibanaExchangeReport> findAllData(String name);

    @Query(value = """

SELECT
    MAX(A.kibana_exchange_report_id) AS kibanaExchangeReportId,
    SUM(A.media_ecpm) AS mediaEcpm,
    SUM(A.media_spend) AS mediaSpend,

    SUM(A.total_request) AS totalRequest,
    SUM(A.total_response) AS totalResponse,

    SUM(A.impression) AS impression,
    
    SUM(A.clicks) AS clicks,

    MAX(A.name) AS name,

    AVG(A.total_fill_rate) AS totalFillRate,

    DATE_TRUNC('hour', A.hour::timestamp) AS createdAt,

    MAX(A.name) AS aaexchange,

    CAST(DATE_TRUNC('hour', A.hour::timestamp) AS TEXT) AS reportDate

FROM kibana_exchange_report A
WHERE A.name = :name
AND A.hour::timestamp::date BETWEEN :startDate AND :endDate

GROUP BY DATE_TRUNC('hour', A.hour::timestamp)

ORDER BY createdAt;

""", nativeQuery = true)
    List<InformationKibanaExchangeReportHourly> findAllDataByHourly(
            @Param("name") String name,
            @Param("startDate") Date startDate,
            @Param("endDate") Date endDate
    );

    @Modifying
    @Transactional
    @Query(value = """
delete from kibana_exchange_report k
where to_timestamp(k.hour, 'YYYY-MM-DD HH24:MI') >= :start
and to_timestamp(k.hour, 'YYYY-MM-DD HH24:MI') < :end
""", nativeQuery = true)
    void deleteTodayData(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );


}

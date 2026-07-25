package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaCampaignDomain;
import com.adz.adzimpression.payload.kibanacampaigndomain.InformationKibanaCampaignDomain;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Date;
import java.util.List;

@Repository
public interface KibanaCampaignDomainRepository extends JpaRepository<KibanaCampaignDomain,Long> {
    @Query(value = """
    SELECT 
        MAX(kibana_campaign_domain_id) AS kibanaCampaignDomainId,
        SUM(clicks) AS clicks,
        SUM(impression) AS impression,
        AVG(cpm_bid) AS cpmBid,
        domain,
        MAX(exchange) AS exchange,
        
        TO_CHAR(MAX(DATE(created_at)), 'YYYY-MM-DD') as campaignDomainDate,
        round((SUM(clicks) /SUM(impression)*100),2) as ctr
    FROM kibana_campaign_domain
    WHERE campaign_id = :campaignId and  date(created_at) =date(now())
    GROUP BY domain
""", nativeQuery = true)
    Page<InformationKibanaCampaignDomain> findAllData(@Param("campaignId") Long campaignId,Pageable pageable);


    @Query(value = """
    SELECT 
         MAX(kibana_campaign_domain_id) AS kibanaCampaignDomainId,
        SUM(clicks) AS clicks,
        SUM(impression) AS impression,
        AVG(cpm_bid) AS cpmBid,
        domain,
        MAX(exchange) AS exchange,
        TO_CHAR(MAX(DATE(created_at)), 'YYYY-MM-DD') as campaignDomainDate,
        round((SUM(clicks) /SUM(impression)*100),2) as ctr
    FROM kibana_campaign_domain
    WHERE campaign_id = :campaignId
    AND created_at::Date >= :startDate
    AND created_at::Date < :endDate
    GROUP BY domain
   """, nativeQuery = true)
    Page<InformationKibanaCampaignDomain> findAllDataWithDateRange(Long campaignId, Date startDate, Date endDate, Pageable pageable);


    @Query(value = """
     
     SELECT 
       *
    FROM kibana_campaign_domain
    WHERE campaign_id = :campaignIdCheck
    AND request_id = :requestIdCheck
    LIMIT 1
     """,nativeQuery = true)
    KibanaCampaignDomain findByCampaignIdAndRequestId(Long campaignIdCheck, String requestIdCheck);
}

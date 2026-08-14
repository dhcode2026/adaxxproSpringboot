package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.Conversion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConversionReportRepository extends JpaRepository<Conversion,Long> {

    @Query(value = """
     
       SELECT
           ce.map_name AS event_name,
           pc.event_type,
           pc.camp_id,
           pc.exchange_name,
           pc.event_revenu,
           COUNT(*) AS total_count
       FROM postback_conversion pc
       JOIN conversion_event ce
           ON pc.event_type = ce.map_name
       WHERE ce.conversion_id IN (
           SELECT mmp_id
           FROM campaigns
           WHERE id = :campaignId
       )
       GROUP BY
           ce.map_name,
           pc.event_type,
           pc.camp_id,
           pc.exchange_name,
           pc.event_revenu
       
       UNION
       
       SELECT
           'click' AS event_name,
           pc.event_type,
           pc.camp_id,
           pc.exchange_name,
           pc.event_revenu,
           COUNT(*) AS total_count
       FROM postback_conversion pc
       WHERE pc.event_type = 'click'
         AND pc.camp_id = :campaignId
       GROUP BY
           pc.event_type,
           pc.camp_id,
           pc.exchange_name,
           pc.event_revenu;
""",nativeQuery = true)
    List<Object[]> findAll(Long campaignId);
}

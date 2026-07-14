package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.Conversion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConversionReportRepository extends JpaRepository<Conversion,Long> {

    @Query(value = """
     SELECT\s
         ce.map_name AS event_name,
         COUNT(*) AS total_count
     FROM postback_conversion at
     JOIN conversion_event ce\s
         ON at.event_type = ce.map_name
     WHERE ce.conversion_id IN (
         SELECT mmp_id
         FROM campaigns
         WHERE id = :campaignId
     )
     GROUP BY ce.map_name
     
     UNION\s
     
     SELECT\s
         'click' AS event_name,
         COUNT(*) AS total_count
     FROM postback_conversion
     WHERE event_type = 'click'
      AND camp_id = :campaignId
""",nativeQuery = true)
    List<Object[]> findAll(Long campaignId);
}

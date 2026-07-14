package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.ConversionEvent;
import com.adz.adzimpression.payload.conversionevent.InformationConversionEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConversionEventRepository extends JpaRepository<ConversionEvent, Long> {

    @Query(value = """

       SELECT 
           A.conversion_event_id AS conversionEventId,
           A.event_name AS eventName,
           A.map_name AS mapName,
           A.event_value AS eventValue
        FROM Conversion_event AS A
       WHERE A.conversion_id= :conversionId
""",nativeQuery = true)
    List<InformationConversionEvent> findAllData(Long conversionId);



}

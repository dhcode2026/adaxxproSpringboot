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

    @Query(value = """
    SELECT conversion_id
    FROM conversion_mmp
    WHERE user_id = :userId OR agency_id = :userId
    """, nativeQuery = true)
    List<Long> findConversionIdsByAgency( Long userId);


    @Query(value = """
      SELECT 
           A.conversion_event_id AS conversionEventId,
           A.event_name AS eventName,
           A.map_name AS mapName,
           A.event_value AS eventValue
        FROM Conversion_event AS A
       WHERE A.conversion_id IN :conversionIds OR A.agency_id = :userId
    """, nativeQuery = true)
    List<InformationConversionEvent> conversioneventAgency( Long userId,List<Long> conversionIds);


    @Query(value = """
    SELECT conversion_id
    FROM conversion_mmp
    WHERE user_id = :userId OR advertiser_id = :userId
    """, nativeQuery = true)
    List<Long> findConversionIdsByAdvertise( Long userId);


    @Query(value = """
      SELECT 
           A.conversion_event_id AS conversionEventId,
           A.event_name AS eventName,
           A.map_name AS mapName,
           A.event_value AS eventValue
        FROM Conversion_event AS A
       WHERE A.conversion_id IN :conversionIds OR A.advertiser_id = :userId
    """, nativeQuery = true)
    List<InformationConversionEvent> conversioneventAdvertiser( Long userId,List<Long> conversionIds);

    @Query(value = """
    SELECT conversion_id
    FROM conversion_mmp
    WHERE user_id = :userId OR advertiser_id = :userId
    """, nativeQuery = true)
    List<Long> findConversionIdsByAdvertiser( Long userId,List<Long> advertiserIds);


    @Query(value = """
      SELECT 
           A.conversion_event_id AS conversionEventId,
           A.event_name AS eventName,
           A.map_name AS mapName,
           A.event_value AS eventValue
        FROM Conversion_event AS A
       WHERE A.conversion_id IN :conversionIds OR A.user_id = :userId
    """, nativeQuery = true)
    List<InformationConversionEvent> findConversionIdsByAccountManager( Long userId,List<Long> conversionIds);


}

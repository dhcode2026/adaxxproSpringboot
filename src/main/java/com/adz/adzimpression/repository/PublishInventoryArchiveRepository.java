package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.PublishInventoryArchive;
import com.adz.adzimpression.payload.publishinventoryarchive.InformationPublishInventoryArchive;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PublishInventoryArchiveRepository extends JpaRepository<PublishInventoryArchive,Long>

{

    @Query(value = """
     SELECT DISTINCT
        MAX(A.publisher_id) AS publisherId,
        MAX(A.domain) AS domain,
		COUNT(A.domain) AS yesterdayAuction,
        MAX(A.observedcpm) AS observedcpm,
        MAX(A.exchange) AS exchange,
        MAX(A.adz_type) AS adzType,
		MAX(A.publisher_name) AS publisherName
       FROM publish_inventory A
        group by domain,adz_type
        LIMIT :limit OFFSET :offset
     """,nativeQuery = true)
    List<InformationPublishInventoryArchive> findAllData(
            @Param("limit") int limit,
            @Param("offset") int offset);

    @Query(value = """
    SELECT COUNT(*) FROM (
        SELECT domain, adz_type
        FROM publish_inventory
        GROUP BY domain, adz_type
    ) t
    """, nativeQuery = true)
    Long getTotalCount();


}
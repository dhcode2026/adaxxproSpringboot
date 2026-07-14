package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.AuditingLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Repository
public interface AuditingLogRepository extends JpaRepository<AuditingLog, Long> {

    @Query(
            value = """

                    SELECT *
       FROM public.auditing_log
       WHERE created_at >= CAST(:start AS DATE)
         AND created_at < CAST(:end AS DATE) + INTERVAL '1 day';
        """,
            nativeQuery =  true
    )
    List<AuditingLog> findByCreatedAtBetween(
            @Param("start") LocalDate start,
            @Param("end") LocalDate end
    );
}


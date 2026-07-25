package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.BillingHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

import java.util.Optional;

@Repository
public interface BillingHistoryRepository extends JpaRepository<BillingHistory, Long> {


    @Query(value = """
SELECT a.email
FROM admin a
WHERE a.user_id = :userId
""",nativeQuery = true)
    String findEmailByUserId(@Param("userId") Long userId);

    @Query(value = """
    select *
    from billing_history b
    where b.billing_history_id = :billingHistoryId
      and b.user_id = :userId
    """, nativeQuery = true)
    Optional<BillingHistory> findByBillingHistoryIdAndUserId(
            @Param("billingHistoryId") Long billingHistoryId,
            @Param("userId") Long userId);

    @Query(value = """
SELECT *
FROM billing_history
LIMIT :limit OFFSET :offset
""", nativeQuery = true)
    List<BillingHistory> findAllRecord(
            @Param("limit") int limit,
            @Param("offset") int offset
    );

    @Query(value = "SELECT COUNT(*) FROM billing_history", nativeQuery = true)
    Long getTotalCount();
}

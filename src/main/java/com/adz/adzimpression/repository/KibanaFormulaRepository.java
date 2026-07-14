package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaFormula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Repository
public interface KibanaFormulaRepository extends JpaRepository<KibanaFormula, Long> {

    @Query(value = "SELECT campaign_id FROM kibana_formula", nativeQuery = true)
    Set<Long> getCampaignId();

    @Query("SELECT k FROM KibanaFormula k WHERE k.campaignId = :campaignId AND k.date = :date AND k.exchange = :exchange")
    List<KibanaFormula> findAllByCampaignIdAndDate(@Param("campaignId") Long campaignId, @Param("date") LocalDate now, @Param("exchange") String exchange);

    @Query(value = "SELECT DISTINCT exchange FROM kibana_formula WHERE campaign_id = :campaignId", nativeQuery = true)
    Set<String> findDistinctExchangesByCampaignId(@Param("campaignId") Long campaignId);
}

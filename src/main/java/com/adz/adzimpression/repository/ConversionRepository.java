package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.Conversion;
import com.adz.adzimpression.payload.conversion.InformationConversion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;

@Repository
public interface ConversionRepository extends JpaRepository<Conversion, Long> {
    List<Conversion> findByStatus(Integer status);


    @Query(value = """
    SELECT
      A.conversion_id AS conversionId,
      A.name AS name,
      A.notes AS notes,
      A.status AS status,
      A.label_value AS labelValue,
      A.default_value AS defaultValue,
      A.secondary_price AS secondaryPrice,
      A.global_setting AS globalSetting,
      A.security_token AS securityToken,
      A.pid AS pid,
      A.impression_url AS impressionUrl,
      A.secondary_conversion AS secondaryConversion,
      A.secondary_other_value AS secondaryOtherValue,
      A.mm_type AS mmType,
      A.selected_macros AS selectedMacros,
      A.base_url AS baseUrl,
      A.other_value AS otherValue,
      A.select_mmp AS selectMmp,
      A.created_at AS createdAt,
      A.updated_at AS updatedAt,
      A.agency_id AS agencyId,
      A.advertiser_id AS advertiserId,
      A.user_id AS userId,
     A.user_list AS userList
    FROM conversion_mmp AS A
    where agency_id=:userId
 """,nativeQuery = true)
    List<InformationConversion> findAllAgencyRecord(Long userId);


    @Query(value = """
     SELECT
      A.conversion_id AS conversionId,
      A.name AS name,
      A.notes AS notes,
      A.status AS status,
      A.label_value AS labelValue,
      A.default_value AS defaultValue,
      A.secondary_price AS secondaryPrice,
      A.global_setting AS globalSetting,
      A.security_token AS securityToken,
      A.pid AS pid,
      A.impression_url AS impressionUrl,
      A.secondary_conversion AS secondaryConversion,
      A.secondary_other_value AS secondaryOtherValue,
      A.mm_type AS mmType,
      A.selected_macros AS selectedMacros,
      A.base_url AS baseUrl,
      A.other_value AS otherValue,
      A.select_mmp AS selectMmp,
      A.created_at AS createdAt,
      A.updated_at AS updatedAt,
      A.agency_id AS agencyId,
      A.advertiser_id AS advertiserId,
      A.user_id AS userId,
      A.user_list AS userList
    FROM conversion_mmp AS A
    where advertiser_id=:userId
""",nativeQuery = true)
    List<InformationConversion> findAllAdvertiserRecord(Long userId);


    @Query(value = """
     SELECT
      A.conversion_id AS conversionId,
      A.name AS name,
      A.notes AS notes,
      A.status AS status,
      A.label_value AS labelValue,
      A.default_value AS defaultValue,
      A.secondary_price AS secondaryPrice,
      A.global_setting AS globalSetting,
      A.security_token AS securityToken,
      A.pid AS pid,
      A.impression_url AS impressionUrl,
      A.secondary_conversion AS secondaryConversion,
      A.secondary_other_value AS secondaryOtherValue,
      A.mm_type AS mmType,
      A.selected_macros AS selectedMacros,
      A.base_url AS baseUrl,
      A.other_value AS otherValue,
      A.select_mmp AS selectMmp,
      A.created_at AS createdAt,
      A.updated_at AS updatedAt,
      A.agency_id AS agencyId,
      A.advertiser_id AS advertiserId,
      A.user_id AS userId,
      A.user_list AS userList
    FROM conversion_mmp AS A
    where user_id=:userId
    OR advertiser_id=:advertiserId
""",nativeQuery = true)
    List<InformationConversion> findAllUserRecordWithAdvertiser(String userId, String advertiserId);

    @Query(value = """
     SELECT
      A.conversion_id AS conversionId,
      A.name AS name,
      A.notes AS notes,
      A.status AS status,
      A.label_value AS labelValue,
      A.default_value AS defaultValue,
      A.secondary_price AS secondaryPrice,
      A.global_setting AS globalSetting,
      A.security_token AS securityToken,
      A.pid AS pid,
      A.impression_url AS impressionUrl,
      A.secondary_conversion AS secondaryConversion,
      A.secondary_other_value AS secondaryOtherValue,
      A.mm_type AS mmType,
      A.selected_macros AS selectedMacros,
      A.base_url AS baseUrl,
      A.other_value AS otherValue,
      A.select_mmp AS selectMmp,
      A.created_at AS createdAt,
      A.updated_at AS updatedAt,
      A.agency_id AS agencyId,
      A.advertiser_id AS advertiserId,
      A.user_id AS userId,
      A.user_list AS userList
    FROM conversion_mmp AS A
    where user_id=:userId
    OR agency_id=:agencyId
""",nativeQuery = true)
    List<InformationConversion> findAllUserRecordWithAgency(String userId, String agencyId);

    @Query(value = """
    SELECT
        A.conversion_id AS conversionId,
        A.name AS name,
        A.notes AS notes,
        A.status AS status,
        A.label_value AS labelValue,
        A.default_value AS defaultValue,
        A.secondary_price AS secondaryPrice,
        A.global_setting AS globalSetting,
        A.security_token AS securityToken,
        A.pid AS pid,
        A.impression_url AS impressionUrl,
        A.secondary_conversion AS secondaryConversion,
        A.secondary_other_value AS secondaryOtherValue,
        A.mm_type AS mmType,
        A.selected_macros AS selectedMacros,
        A.base_url AS baseUrl,
        A.other_value AS otherValue,
        A.select_mmp AS selectMmp,
        A.created_at AS createdAt,
        A.updated_at AS updatedAt,
        A.agency_id AS agencyId,
        A.advertiser_id AS advertiserId,
        A.user_id AS userId,
        A.user_list AS userList
    FROM conversion_mmp A
    WHERE A.user_id = :userId OR A.advertiser_id IN :advertiserIds
    """, nativeQuery = true)
    List<InformationConversion> findAllAccountManagerRecord(Long userId,List<Long> advertiserIds);

}

package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.User;
import com.adz.adzimpression.payload.user.AccountManagerResponse;
import com.adz.adzimpression.payload.user.AdvertiserListResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminRepository extends JpaRepository<User, Long> {


    @Query("SELECT a.roleId FROM User a WHERE a.userId = :userId")
    Long findRoleIdByUserId(@Param("userId") Long userId);




    // Super Admin - All Advertisers
    @Query(value = """
            SELECT adv.user_id,
                   adv.first_name,
                   adv.last_name,
                   adv.email,
                   adv.status,
                   adv.role_id,
                   adv.advertiser_id,
                   adv.agency_id,
                   r.role_name
            FROM admin adv
            LEFT JOIN role r ON adv.role_id = r.role_id
            WHERE adv.role_id = 3
            """, nativeQuery = true)
    List<Object[]> findAllAdvertisers();


    // Agency - Agency wise Advertisers
    @Query(value = """
            SELECT adv.user_id,
                   adv.first_name,
                   adv.last_name,
                   adv.email,
                   adv.status,
                   adv.role_id,
                   adv.advertiser_id,
                   adv.agency_id,
                   r.role_name
            FROM admin adv
            LEFT JOIN role r ON adv.role_id = r.role_id
            WHERE adv.role_id = 3
              AND adv.agency_id = :agencyId
            """, nativeQuery = true)
    List<Object[]> findAdvertisersByAgency(
            @Param("agencyId") Long agencyId
    );


    // Advertiser - Own Data
    @Query(value = """
            SELECT adv.user_id,
                   adv.first_name,
                   adv.last_name,
                   adv.email,
                   adv.status,
                   adv.role_id,
                   adv.advertiser_id,
                   adv.agency_id,
                   r.role_name
            FROM admin adv
            LEFT JOIN role r ON adv.role_id = r.role_id
            WHERE adv.role_id = 3
              AND adv.user_id = :userId
            """, nativeQuery = true)
    List<Object[]> findAdvertiserByUserId(
            @Param("userId") Long userId
    );


    // Other Roles - Advertiser Mapping
    @Query(value = """
            SELECT adv.user_id,
                   adv.first_name,
                   adv.last_name,
                   adv.email,
                   adv.status,
                   adv.role_id,
                   adv.advertiser_id,
                   adv.agency_id,
                   r.role_name
            FROM admin adv
            LEFT JOIN role r ON adv.role_id = r.role_id
            WHERE adv.role_id = 3
              AND adv.advertiser_id = :advertiserId
            """, nativeQuery = true)
    List<Object[]> findAdvertisersByAdvertiserId(
            @Param("advertiserId") Long advertiserId
    );


    // Get advertiser_id mapping
    @Query(value = """
            SELECT advertiser_id
            FROM admin
            WHERE user_id = :userId
            """, nativeQuery = true)
    Long findAdvertiserIdByUserId(
            @Param("userId") Long userId
    );


    // Get agency_id mapping
    @Query(value = """
            SELECT agency_id
            FROM admin
            WHERE user_id = :userId
            """, nativeQuery = true)
    Long findAgencyIdByUserId(
            @Param("userId") Long userId
    );

    @Query("SELECT a.userId FROM User a WHERE a.roleId = :role")
    Long finduserIdByRoleId(@Param("role") Long role);

    @Query("""
SELECT a.userId, a.email
FROM User a
WHERE a.roleId IN :roleIds
""")
    List<AccountManagerResponse> findAccountManagerList(@Param("roleIds") List<Long> roleIds);

    @Query(value = """
SELECT
    a.first_name,
    a.last_name,
    a.email,
    ap.company_name,
    a.user_id,
    ap.phone_number
FROM admin a
LEFT JOIN admin_profile ap
    ON a.user_id = ap.user_id
WHERE a.account_manager_id = :userId
""", nativeQuery = true)
    List<AdvertiserListResponse> findAdvertiserByAccountManagerId(@Param("userId") Long userId);

    @Query(value = """
SELECT a.user_id
FROM admin a
WHERE a.account_manager_id = :userId
""", nativeQuery = true)
    List<Long> findAdvertiserIdsByAccountManagerId(@Param("userId") Long userId);


    @Query(value = """
SELECT am.first_name,
       am.last_name,
       am.email,
       ap.company_name,
       am.user_id,
       ap.phone_number
FROM admin adv
JOIN admin am
    ON adv.account_manager_id = am.user_id
LEFT JOIN admin_profile ap ON am.user_id = ap.user_id
WHERE adv.user_id = :userId
""", nativeQuery = true)
    AdvertiserListResponse findAccountManagerByAdvertiserId(@Param("userId") Long userId);


    // Agency - Agency wise Advertisers
    @Query(value = """
            SELECT adv.user_id,
                   adv.first_name,
                   adv.last_name,
                   adv.email,
                   adv.status,
                   adv.role_id,
                   adv.advertiser_id,
                   adv.agency_id,
                   r.role_name
            FROM admin adv
            LEFT JOIN role r ON adv.role_id = r.role_id
            WHERE adv.role_id = 3
              AND adv.account_manager_id = :account_manager_id
            """, nativeQuery = true)
    List<Object[]> findAdvertisersByAccountmanager(
            @Param("account_manager_id") Long account_manager_id
    );

}
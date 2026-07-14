package com.adz.adzimpression.repository;

import io.lettuce.core.dynamic.annotation.Param;
import org.springframework.data.jpa.repository.JpaRepository;

import com.adz.adzimpression.model.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByCreatedAtBetween(Date startDate, Date endDate);

    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);

    @Query(value = """
    SELECT a.role 
    FROM admin a 
    WHERE a.user_id = :id
    """, nativeQuery = true)
    Long findRoleByUserId(@Param("id") Long id);

    @Query(value = """
 SELECT a.email
    FROM admin a
 where a.role_id=3
""",nativeQuery = true)
    List<String> findAllAdvertiser();

    @Query(value = """
     SELECT a.email
    FROM admin a
 where a.user_id=:userId
""",nativeQuery = true)
    String findUsersEmail(Long userId);


}

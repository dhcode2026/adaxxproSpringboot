package com.adz.adzimpression.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.adz.adzimpression.model.ManageUsers;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface ManageUsersRepository extends JpaRepository<ManageUsers, Long> {
    List<ManageUsers> findByCreatedAtBetween(Date startDate, Date endDate);

    boolean existsByEmail(String email);
}

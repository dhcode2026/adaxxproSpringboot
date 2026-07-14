package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.AssignRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssignRoleRepository extends JpaRepository<AssignRole, Long> {
    List<AssignRole> findAllByRoleId(Integer roleId);
}

package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.DomainList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DomainListRepository extends JpaRepository<DomainList, Long> {
}

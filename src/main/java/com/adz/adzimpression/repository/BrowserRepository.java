package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.Browser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BrowserRepository extends JpaRepository<Browser, Long> {
}

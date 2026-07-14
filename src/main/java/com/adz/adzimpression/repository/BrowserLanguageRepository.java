package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.BrowserLanguage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BrowserLanguageRepository extends JpaRepository<BrowserLanguage, Long> {
}

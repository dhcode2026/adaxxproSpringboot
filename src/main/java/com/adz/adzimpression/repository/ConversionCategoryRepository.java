package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.ConversionCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConversionCategoryRepository extends JpaRepository<ConversionCategory, Long> {
}

package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.ConversionMmpType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ConversionMmpTypeRepository extends JpaRepository<ConversionMmpType, Long> {
}

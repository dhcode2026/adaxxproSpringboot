package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.KibanaFormulaTest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KibanaFormulaTestRepository extends JpaRepository<KibanaFormulaTest,Long> {
}

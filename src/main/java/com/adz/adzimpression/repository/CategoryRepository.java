package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.Category;
import com.adz.adzimpression.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category,Long> {

    @Query(" SELECT c FROM Category c LEFT JOIN FETCH c.categoryValues WHERE c.categoryId = :categoryId")
    Optional<Category> findByIdWithCategoryValues(@Param("categoryId") Long categoryId);

    @Query("SELECT c FROM Category c LEFT JOIN FETCH c.categoryValues")
    List<Category> findAllWithCategoryValue();
}

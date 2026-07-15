package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.BannerSize;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BannerSizeRepository extends JpaRepository<BannerSize, Long> {
    boolean existsByWidthAndHeight(Integer width, Integer height);
}

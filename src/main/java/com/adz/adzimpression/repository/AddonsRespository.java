package com.adz.adzimpression.repository;


import com.adz.adzimpression.model.Addons;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface AddonsRespository extends JpaRepository<Addons,Long> {
    List<Addons> findByCreatedAtBetween(Date startDate, Date endDate);
}

package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface DeviceRepository extends JpaRepository<Device, Long> {

    @Query("SELECT d FROM Device d LEFT JOIN FETCH d.versions WHERE d.deviceId = :deviceId")
    Optional<Device> findByIdWithVersions(@Param("deviceId") Long deviceId);

    @Query("SELECT d FROM Device d LEFT JOIN FETCH d.versions")
    List<Device> findAllWithVersions();

}

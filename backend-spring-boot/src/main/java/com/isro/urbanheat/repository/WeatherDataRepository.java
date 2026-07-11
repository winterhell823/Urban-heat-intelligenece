package com.isro.urbanheat.repository;

import com.isro.urbanheat.entity.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface WeatherDataRepository extends JpaRepository<WeatherData, Long> {

    List<WeatherData> findByCityIdOrderByRecordedAtDesc(Long cityId);

    @Query("SELECT w FROM WeatherData w WHERE w.city.id = :cityId" +
            "ORDER BY w.recordedAt DESC LIMIT 1")
    Optional<WeatherData> findLatestByCityId(@Param("cityId") Long cityId);
}

package com.isro.urbanheat.repository;

import com.isro.urbanheat.entity.Heatmap;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface HeatmapRepository extends JpaRepository<Heatmap, Long> {

    List<Heatmap> findByCityIdOrderByGeneratedAtDesc(Long cityId);

    Optional<Heatmap> findFirstByCityIdOrderByGeneratedAtDesc(Long cityId);
}
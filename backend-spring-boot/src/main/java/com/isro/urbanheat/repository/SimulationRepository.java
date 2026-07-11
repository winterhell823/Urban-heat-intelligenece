package com.isro.urbanheat.repository;

import com.isro.urbanheat.entity.Simulation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SimulationRepository extends JpaRepository<Simulation, Long> {

    List<Simulation> findByCityIdOrderByCreatedAtDesc(Long cityId);

    List<Simulation> findByRequestedByIdOrderByCreatedAtDesc(Long userId);

}
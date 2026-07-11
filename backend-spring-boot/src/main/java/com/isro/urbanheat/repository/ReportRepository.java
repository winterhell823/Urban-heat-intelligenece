package com.isro.urbanheat.repositroy;

import com.isro.urbanheat.entity.Report;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Repository extends JpaRepository<Report, Long> {

    List<Report> findByCityIdOrderByCreatedAtDesc(Long cityId);
}
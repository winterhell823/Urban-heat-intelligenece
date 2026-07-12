package com.isro.urbanheat.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SimulationResponse {

    private Long id;
    private Long cityId;
    private String interventionType;
    private Double baselineLst;
    private Double projectedLst;
    private Double estimatedReduction;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime completedAt;
}
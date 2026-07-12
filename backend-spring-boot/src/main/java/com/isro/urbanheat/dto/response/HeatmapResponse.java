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
public class HeatMapResponse {

    private Long id;
    private Long cityId;
    private String cityName;
    private String heatmapUrl;
    private String modelVersion;
    private String status;
    private LocalDateTime generatedAt;
}
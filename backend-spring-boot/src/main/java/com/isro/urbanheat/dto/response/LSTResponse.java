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
public class LSTResponse {

    private Long id;
    private Long cityId;
    private Double predictedLst;
    private Double ndvi;
    private Double ndbi;
    private String modelVersion;
    private LocalDateTime predictedAt;
}
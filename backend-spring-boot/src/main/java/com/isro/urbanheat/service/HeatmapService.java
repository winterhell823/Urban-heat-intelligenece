package com.isro.urbanheat.service;

import com.isro.urbanheat.dto.response.HeatmapResponse;

import java.util.List;

public interface HeatmapService {

    HeatmapResponse getLatestHeatmap(Long cityId);

    HeatmapResponse generateHeatmap(Long cityId, boolean forceRefresh);

    List<HeatmapResponse> getHeatmapHistory(Long cityId);
}
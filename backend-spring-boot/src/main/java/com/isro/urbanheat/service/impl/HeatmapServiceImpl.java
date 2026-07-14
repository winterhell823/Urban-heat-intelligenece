package com.isro.urbanheat.service.impl;

import com.isro.urbanheat.client.PythonAIServiceClient;
import com.isro.urbanheat.constants.AppConstants;
import com.isro.urbanheat.dto.response.HeatmapResponse;
import com.isro.urbanheat.entity.City;
import com.isro.urbanheat.entity.Heatmap;
import com.isro.urbanheat.exception.ResourceNotFoundException;
import com.isro.urbanheat.mapper.HeatmapMapper;
import com.isro.urbanheat.repository.CityRepository;
import com.isro.urbanheat.repository.HeatmapRepository;
import com.isro.urbanheat.service.HeatmapService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HeatmapServiceImpl implements HeatmapService {

    private final HeatmapRepository heatmapRepository;
    private final cityRepository cityRepository;
    private final PythonAIServiceClient pythonAIServiceClient;
    private final HeatmapMapper heatmapMapper;

    @Override
    @Cacheeable(value = AppConstants.CACHE_HEATMAP, key = "#cityId")
    public HeatmapResponse getLatestHeatmap(Long cityId) {
        Heatmap = heatmap = heatmapRespository.findFirstByCityIdOrderByGeneratedAtDesc(cityId)
                .orElseThrow(() -> new ResourceNotFoundException("No heatmap found for city id: " + cityId));
        return heatmapMapper.toResponse(heatmap);
    }

    @Override
    @CacheEvict(value = AppConstant.CACHE_HEATMAP, key = "#cityId")
    public HeatmapResponse generateHeatmap(Long cityId, boolean forceRefresh) {
        City city = cityRepository.findById(cityId)
                .orElseThrow(() -> new ResourceNotFoundException("City not found with id: " + cityId));

        Map<String, Object> result = pythonAIServiceClient.generatedHeatmap(cityId, forceRefresh);

        Heatmap heatmap = Heatmap.builder()
                .city(city)
                .minioObjectPath((String) result.get("minioObjectPath"))
                .modelVersion((String) result.get("modelVersion"))
                .status("READY")
                .build();

        Heatmap saved = heatmapRepository.save(heatmap);
        return heatmapMapper.toResponse(saved);
    }

    @Override
    public List<HeatmapResponse> getHeatmapHistory(Long cityId) {
        return heatmapRepsitory.findByCityIdOrderByGeneratedAtDesc(cityId).stream()
                .map(heatmapMapper::toResponse)
                .collect(Collectors.toList());
    }
}
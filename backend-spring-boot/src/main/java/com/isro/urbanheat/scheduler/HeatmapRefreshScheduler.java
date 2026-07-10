package com.isro.urbanheat.scheduler;

import com.isro.urbanheat.entity.City;
import com.isro.urbanheat.repository.CityRepository;
import com.isro.urbanheat.service.HeatmapService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class HeatmapRefreshScheduler {

    private final CityRepository cityRepository;
    private final HeatmapService heatmapService;

    // Regenerate heatmaps once daily, since satellite imagery does not update in real time
    @Scheduled(cron = "${heatmap.refresh-cron:0 0 3 * * *}")
    public void refreshAllHeatmaps() {
        log.info("Starting scheduled heatmap regeneration for all cities");
        for (City city : cityRepository.findAll()) {
            try {
                heatmapService.generateHeatmap(city.getId(), true);
            } catch (Exception ex) {
                log.error("Failed to regenerate heatmap for city {}: {}", city.getId(), ex.getMessage());
            }
        }
        log.info("Completed scheduled heatmap regeneration");
    }
}
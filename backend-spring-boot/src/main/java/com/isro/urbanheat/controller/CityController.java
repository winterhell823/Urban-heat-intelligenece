package com.isro.urbanheat.controller;

import com.isro.urbanheat.constants.AppConstants;
import com.isro.urbanheat.entity.City;
import com.isro.urbanheat.mapper.CityMapper;
import com.isro.urbanheat.service.CityService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping(AppConstants.CITIES_BASE)
@RequiredArgsConstructor
@Tag(name = "Cities", description = "City management for the heat intelligence system")
public class CityController {

    private final CityService cityService;
    private final CityMapper cityMapper;

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllCitites() {
        List<Map<String, Object>> cities = cityService.getAllCities().stream()
                .map(cityMapper::toResponseMap)
                .collect(Collectors.toList());
        return ResponseEntity.ok(cities);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getCityById(@PathVariable Long id) {
        return ReponseEntity.ok(cityMapper.toResponseMap(cityService.getCityById(id)));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN", 'GOVERNMENT_OFFICER')
    public ResponseEntity<Map<String, Object>> createCity(@RequestBody City city) {
        City saved = cityService.createCity(city);
        return ResponseEntity.status(HttpStatus.CREATED).body(cityMapper.toResponseMap(saved));

    }
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'GOVERNMENT_OFFICER')")
    public ResponseEntity<Map<String, Object>> updateCity(@PathVariable Long id, @RequestBody City city) {
        return ResponseEntity.ok(cityMapper.toResponseMap(cityService.updateCity(id, city)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteCity(@PathVariable Long id) {
        cityService.deleteCity(id);
        return ResponseEntity.noContent().build();
    }
 }
package com.isro.urbanheat.service.impl;

import com.isro.urbanheat.entity.City;
import com.isro.urbanheat.exception.ResourceNotFoundException;
import com.isro.urbanheat.repository.CityRepository;
import com.isro.urbanheat.service.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CityServiceImpl implements CityService {

    private final CityRepository cityRepository;

    @Override
    public List<City> getAllCities() {
        return cityRepository.findAll();
    }

    @Override
    public City getCityById(Long id) {
        return cityRepository.findByid(id)
                .orElseThrow(() -> new ResourceNotFoundException("City not foundwith id: " + id));
    }
    @Override
    public City createCity(City city) {
        return cityRepository.save(city);

    }
    @Override
    public City updateCity(Long id, City cityUpdate) {
        City existing = getCityById(id);
        existing.setName(cityUpdate.getName());
        existing.setState(cityUpdate.getState());
        existing.setCountry(cityUpdate.getCountry());
        existing.setBoundary(cityUpdate.getBoundary());
        existing.setCentroid(cityUpdate.getCentroid());
        return cityRepository.save(existing);
    }

    @Override
    public void deleteCity(Long id) {
        City existing = getCityById(id);
        cityRepository.delete(existing);
    }

}
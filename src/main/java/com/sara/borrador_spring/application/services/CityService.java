package com.sara.borrador_spring.application.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sara.borrador_spring.infrastructure.dtos.CityDTO;
import com.sara.borrador_spring.infrastructure.entities.CityEntity;
import com.sara.borrador_spring.infrastructure.entities.CountryEntity;
import com.sara.borrador_spring.infrastructure.mappers.CityMapper;
import com.sara.borrador_spring.infrastructure.repositories.CityRepository;
import com.sara.borrador_spring.infrastructure.repositories.CountryRepository;

@Service
public class CityService {

    private final CityRepository cityRepository;
    private final CityMapper cityMapper;
    private final CountryRepository countryRepository;

    public CityService(
            CityRepository cityRepository,
            CityMapper cityMapper,
            CountryRepository countryRepository) {
        this.cityRepository = cityRepository;
        this.cityMapper = cityMapper;
        this.countryRepository = countryRepository;
    }

    public List<CityDTO> findAll() {
        return cityRepository.findAll()
                .stream()
                .map(cityMapper::toDTO)
                .toList();
    }

    public CityDTO findById(Long id) {
        return cityRepository.findById(id)
                .map(cityMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("City not found with id " + id));
    }

    public CityDTO create(CityDTO cityDTO) {
        Long countryId = cityDTO.getCountry().getId();
        CountryEntity country = countryRepository.findById(countryId)
                .orElseThrow(() -> new RuntimeException("Country not found with id " + countryId));

        CityEntity entity = cityMapper.toEntity(cityDTO);
        entity.setCountry(country);

        return cityMapper.toDTO(cityRepository.save(entity));
    }
    
    public void delete(Long id) {
        if (!cityRepository.existsById(id)) {
            throw new RuntimeException("City not found with id " + id);
        }
        cityRepository.deleteById(id);
    }
}
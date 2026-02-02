package com.sara.borrador_spring.application.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sara.borrador_spring.infrastructure.dtos.CountryDTO;
import com.sara.borrador_spring.infrastructure.entities.CountryEntity;
import com.sara.borrador_spring.infrastructure.mappers.CountryMapper;
import com.sara.borrador_spring.infrastructure.repositories.CountryRepository;

@Service
public class CountryService {

    private final CountryRepository countryRepository;
    private final CountryMapper countryMapper;

    public CountryService(CountryRepository countryRepository, CountryMapper countryMapper) {
        this.countryRepository = countryRepository;
        this.countryMapper = countryMapper;
    }

    public CountryDTO findById(Long id) {
        return countryRepository.findById(id)
                .map(countryMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Country not found with id " + id));
    }

    public CountryDTO create(CountryDTO dto) {
        CountryEntity entity = countryMapper.toEntity(dto);
        return countryMapper.toDTO(countryRepository.save(entity));
    }

    public List<CountryDTO> findAll() {
        return countryRepository.findAll()
                .stream()
                .map(countryMapper::toDTO)
                .toList();
    }
}

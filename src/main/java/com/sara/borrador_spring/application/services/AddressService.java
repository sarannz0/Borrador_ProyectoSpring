package com.sara.borrador_spring.application.services;

import org.springframework.stereotype.Service;

import com.sara.borrador_spring.infrastructure.dtos.AddressDTO;
import com.sara.borrador_spring.infrastructure.entities.AddressEntity;
import com.sara.borrador_spring.infrastructure.entities.CityEntity;
import com.sara.borrador_spring.infrastructure.mappers.AddressMapper;
import com.sara.borrador_spring.infrastructure.repositories.AddressRepository;
import com.sara.borrador_spring.infrastructure.repositories.CityRepository;

@Service
public class AddressService {

    private final AddressRepository addressRepository;
    private final AddressMapper addressMapper;
    private final CityRepository cityRepository;

    public AddressService(
            AddressRepository addressRepository,
            AddressMapper addressMapper,
            CityRepository cityRepository) {
        this.addressRepository = addressRepository;
        this.addressMapper = addressMapper;
        this.cityRepository = cityRepository;
    }

    public AddressDTO findById(Long id) {
        return addressRepository.findById(id)
                .map(addressMapper::toDTO) 
                .orElseThrow(() -> new RuntimeException("Address not found with id " + id));
    }

    public AddressDTO create(AddressDTO addressDTO) {
        Long cityId = addressDTO.getCity().getId();

        CityEntity city = cityRepository.findById(cityId)
                .orElseThrow(() -> new RuntimeException("City not found with id " + cityId));

        AddressEntity entity = addressMapper.toEntity(addressDTO);
        entity.setCity(city);

        return addressMapper.toDTO(addressRepository.save(entity));
    }
}
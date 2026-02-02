package com.sara.borrador_spring.infrastructure.mappers;

import org.mapstruct.Mapper;

import com.sara.borrador_spring.infrastructure.dtos.CountryDTO;
import com.sara.borrador_spring.infrastructure.entities.CountryEntity;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CountryMapper {
    CountryDTO toDTO(CountryEntity countryEntity);

    CountryEntity toEntity(CountryDTO countryDTO);
    
} 
 
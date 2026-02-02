package com.sara.borrador_spring.infrastructure.mappers;

import com.sara.borrador_spring.infrastructure.dtos.CityDTO;
import com.sara.borrador_spring.infrastructure.entities.CityEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {CountryMapper.class})
public interface CityMapper {

    CityDTO toDTO(CityEntity cityEntity);

    CityEntity toEntity(CityDTO cityDTO);
}
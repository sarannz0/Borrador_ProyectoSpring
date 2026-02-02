package com.sara.borrador_spring.infrastructure.mappers;

import com.sara.borrador_spring.infrastructure.dtos.AddressDTO;
import com.sara.borrador_spring.infrastructure.entities.AddressEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = {CityMapper.class})
public interface AddressMapper {

    AddressDTO toDTO(AddressEntity addressEntity);

    AddressEntity toEntity(AddressDTO addressDTO);
}
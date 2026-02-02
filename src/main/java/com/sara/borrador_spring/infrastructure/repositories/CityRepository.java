package com.sara.borrador_spring.infrastructure.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sara.borrador_spring.infrastructure.entities.CityEntity;

public interface CityRepository extends JpaRepository<CityEntity, Long> {
    
}

package com.sara.borrador_spring.infrastructure.repositories;

import com.sara.borrador_spring.infrastructure.entities.CountryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CountryRepository extends JpaRepository<CountryEntity, Long>{

    
} 
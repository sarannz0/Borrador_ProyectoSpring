package com.sara.borrador_spring.application.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sara.borrador_spring.application.services.CountryService;
import com.sara.borrador_spring.infrastructure.dtos.CountryDTO;

@RestController
@RequestMapping("countries") 
public class CountryController {

    private final CountryService countryService;

    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping
    public List<CountryDTO> getAll() {
        return countryService.findAll();
    }

    @GetMapping("/{id}")
    public CountryDTO getById(@PathVariable Long id) {
        return countryService.findById(id);
    }

    @PostMapping
    public CountryDTO create(@RequestBody CountryDTO countryDTO) {
        return countryService.create(countryDTO);
    }
}

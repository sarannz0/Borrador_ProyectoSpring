package com.sara.borrador_spring.application.controllers;

import com.sara.borrador_spring.application.services.CityService;
import com.sara.borrador_spring.infrastructure.dtos.CityDTO;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cities")
public class CityController {

    private final CityService cityService;

    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    @GetMapping
    public List<CityDTO> getAll() {
        return cityService.findAll();
    }

    @GetMapping("/{id}")
    public CityDTO getById(@PathVariable Long id) {
        return cityService.findById(id);
    }

    @PostMapping
    public CityDTO create(@RequestBody CityDTO cityDTO) {
        return cityService.create(cityDTO);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        cityService.delete(id);
    }
}
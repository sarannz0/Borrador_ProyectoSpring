package com.sara.borrador_spring.application.controllers;

import com.sara.borrador_spring.application.services.AddressService;
import com.sara.borrador_spring.infrastructure.dtos.AddressDTO;
import org.springframework.web.bind.annotation.*;

@RestController 
@RequestMapping("addresses") 
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    @GetMapping("/{id}")
    public AddressDTO getById(@PathVariable Long id) {
        return addressService.findById(id);
    }

    @PostMapping
    public AddressDTO create(@RequestBody AddressDTO addressDTO) {
        return addressService.create(addressDTO);
    }
}
package com.jechavarria.jpa.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jechavarria.jpa.model.dto.CityUpdateRequest;
import com.jechavarria.jpa.model.entities.City;
import com.jechavarria.jpa.service.Cities.CityService;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/cities")
public class CityController {

    private final CityService cityService;

    
    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    @GetMapping
    public List<City> getAllCities() {
        return cityService.getAll();
    }

    @GetMapping("/by_department/{name}")
    public List<City> getByDepartment(@PathVariable String name) {
        return cityService.getByDepartment(name);
    }
    

    @PostMapping
    public City addCity(@RequestBody City city) {
        return cityService.createCity(city);
    }

    @PutMapping("/{name}")
    public City updateCity(@PathVariable String name, @RequestBody CityUpdateRequest data) {
        return cityService.updateCity(name, data);
    }

    @DeleteMapping("/{name}")
    public City deleteCity(@PathVariable String name) {
        return cityService.deleteCity(name);
    }
    
    

}

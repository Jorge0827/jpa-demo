package com.jechavarria.jpa.service.Cities;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jechavarria.jpa.model.dto.CityUpdateRequest;
import com.jechavarria.jpa.model.entities.City;

import com.jechavarria.jpa.repository.CityRepository;

@Service
public class CityServiceImpl implements CityService {

    private final CityRepository cityRepository;

    public CityServiceImpl(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    // Obtener todas las ciudades
    @Override
    public List<City> getAll() {
        var cities = cityRepository.findAll();
        return cities;
    }

    @Override
    public City createCity(City city) {
        return cityRepository.save(city);
    }

    @Override
    public City updateCity(String nameCity, CityUpdateRequest data) {
        // Buscar la ciudad existente
        City existingCity = cityRepository.findById(nameCity)
                .orElseThrow(() -> new RuntimeException("Ciudad no encontrada con nombre: " + nameCity));
        
        // Actualizar solo el departamento
        existingCity.setDepartment(data.getDepartment());
        
        // Guardar la ciudad actualizada
        return cityRepository.save(existingCity);
    }

    @Override
    public City deleteCity(String nameCity) {
        var city = cityRepository.findById(nameCity)
                .orElseThrow(() -> new RuntimeException("Ciudad no fue encontrada con id: " + nameCity));
        cityRepository.delete(city);
        return city;
    }


    @Override
    public List<City> getByDepartment(String name) {
        return cityRepository.findByDepartmentContainingIgnoreCase(name);
    }

}

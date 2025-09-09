package com.jechavarria.jpa.service.Cities;

import java.util.List;

import org.springframework.stereotype.Service;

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
    public City updateCity(String nameCity, City city) {
        // Buscar la ciudad existente
        var existingCity = cityRepository.findById(nameCity)
                .orElseThrow(() -> new RuntimeException("Ciudad no fue encontrada con id: " + nameCity));

        // Solo actualizar el departamento, el nombre de la ciudad no se puede cambiar
        existingCity.setDepartment(city.getDepartment());
        return cityRepository.save(existingCity);
    }

    @Override
    public City deleteCity(String nameCity) {
        var city = cityRepository.findById(nameCity)
                .orElseThrow(() -> new RuntimeException("Ciudad no fue encontrada con id: " + nameCity));
        cityRepository.delete(city);
        return city;
    }

}

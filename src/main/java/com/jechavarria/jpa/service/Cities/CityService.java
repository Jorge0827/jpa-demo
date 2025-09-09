package com.jechavarria.jpa.service.Cities;

import java.util.List;

import com.jechavarria.jpa.model.entities.City;

public interface CityService {

    List<City> getAll();

    City createCity(City city);

    City updateCity(String nameCity, City city);

    City deleteCity(String nameCity);

}

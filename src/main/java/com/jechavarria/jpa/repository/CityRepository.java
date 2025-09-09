package com.jechavarria.jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jechavarria.jpa.model.entities.City;

//Manejar el repositorio
public interface CityRepository  extends JpaRepository<City,String>{
    


}

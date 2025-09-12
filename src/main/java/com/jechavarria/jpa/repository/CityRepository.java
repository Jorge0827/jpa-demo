package com.jechavarria.jpa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jechavarria.jpa.model.entities.City;

//Manejar el repositorio
public interface CityRepository  extends JpaRepository<City,String>{
    
    List<City> findByDepartmentContainingIgnoreCase(String department); //Buscar y devolver lista de deprtments

}

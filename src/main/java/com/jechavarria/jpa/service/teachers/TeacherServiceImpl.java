package com.jechavarria.jpa.service.teachers;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jechavarria.jpa.model.dto.TeacherCreateRequest;
import com.jechavarria.jpa.model.dto.TeacherResponse;
import com.jechavarria.jpa.model.entities.City;
import com.jechavarria.jpa.model.entities.Teacher;
import com.jechavarria.jpa.repository.CityRepository;
import com.jechavarria.jpa.repository.TeacherRepository;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;
    private final CityRepository cityRepository;

    public TeacherServiceImpl(TeacherRepository teacherRepository, CityRepository cityRepository) {
        this.teacherRepository = teacherRepository;
        this.cityRepository = cityRepository;
    }

    @Override
    public List<TeacherResponse> getAll() {
        var teachers = teacherRepository.findAll();

        var teachersResponse = teachers.stream()
                .map(this::toResponse) //Uso de referenicarlo, llamar a metodo de esta clase y entrega la repsuesta al flujo. 
                .toList();
        return teachersResponse;
    }

    @Override
    public TeacherResponse create(TeacherCreateRequest teacherCreateRequest) {
        
        var newEntity = teacherRepository.save(toEntity(teacherCreateRequest));

        return toResponse(newEntity);

    }

    private TeacherResponse toResponse(Teacher newEntity) {
        var response = new TeacherResponse();
        response.setDocument(newEntity.getDocument());
        response.setFirstName(newEntity.getFirstName()
                + (newEntity.getSecondName() == null ? "" : ", " + newEntity.getSecondName()));
        response.setLastName(newEntity.getFirstLastName() 
                + (newEntity.getSecondLastName() == null ? "" : " " + newEntity.getSecondLastName()));
        response.setEmail(newEntity.getEmail());
        response.setPhone((newEntity.getIndicative() == null ? "" : newEntity.getIndicative() + " ") + newEntity.getPhoneNumber());
        response.setAddress(newEntity.getAddress()
                + (newEntity.getAddtionalAddress() == null ? "" : "," + newEntity.getAddtionalAddress()));
        response.setCity(newEntity.getCity().getName());
        response.setDepartment(newEntity.getCity().getDepartment());

        return response;
    }

    private Teacher toEntity(TeacherCreateRequest teacherCreateRequest) {
        var city = cityRepository.findById(teacherCreateRequest.getCity());
        return new Teacher(
                teacherCreateRequest.getDocument(),
                teacherCreateRequest.getFirstName(),
                teacherCreateRequest.getSecondName(),
                teacherCreateRequest.getFirstLastName(),
                teacherCreateRequest.getSecondLastName(),
                teacherCreateRequest.getEmail(),
                teacherCreateRequest.getIndicative(),
                teacherCreateRequest.getPhoneNumber(),
                teacherCreateRequest.getAddress(),
                teacherCreateRequest.getAddtionalAddress(),
                city.orElseGet(() -> {
                    var entity = new City(teacherCreateRequest.getCity());
                    entity = cityRepository.save(entity);
                    return entity; // Devuelve el objeto por ser optional, si no existe una ciudad creela
                })); 
    }

}

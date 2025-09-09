package com.jechavarria.jpa.service.teachers;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jechavarria.jpa.model.entities.Teacher;
import com.jechavarria.jpa.repository.TeacherRepository;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherServiceImpl(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    @Override
    public List<Teacher> getAll() {
        return teacherRepository.findAll();
    }

    @Override
    public Teacher createTeacher(Teacher newTeacher) {
        return teacherRepository.save(newTeacher);
    }

    @Override
    public Teacher updateTeacher(Integer document, Teacher teacher) {
        // Buscar el profesor existente
        var existingTeacher = teacherRepository.findById(document)
                .orElseThrow(() -> new RuntimeException("Profesor no fue encontrado con documento: " + document));

        // Actualizar los campos
        existingTeacher.setFirstName(teacher.getFirstName());
        existingTeacher.setSecondName(teacher.getSecondName());
        existingTeacher.setFirstLastName(teacher.getFirstLastName());
        existingTeacher.setSecondLastName(teacher.getSecondLastName());
        existingTeacher.setEmail(teacher.getEmail());
        existingTeacher.setIndicative(teacher.getIndicative());
        existingTeacher.setPhoneNumber(teacher.getPhoneNumber());
        existingTeacher.setAddress(teacher.getAddress());
        existingTeacher.setAddtionalAddress(teacher.getAddtionalAddress());
        existingTeacher.setCity(teacher.getCity());

        return teacherRepository.save(existingTeacher);
    }

    @Override
    public Teacher deleteTeacher(Integer document) {
        var teacher = teacherRepository.findById(document)
                .orElseThrow(() -> new RuntimeException("Profesor no fue encontrado con documento: " + document));

        teacherRepository.delete(teacher);
        return teacher;
    }

}

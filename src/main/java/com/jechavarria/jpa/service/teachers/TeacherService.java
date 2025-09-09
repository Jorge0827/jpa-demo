package com.jechavarria.jpa.service.teachers;

import java.util.List;

import com.jechavarria.jpa.model.entities.Teacher;

public interface TeacherService {

    List<Teacher> getAll();

    Teacher createTeacher(Teacher newTeacher);

    Teacher updateTeacher(Integer document, Teacher teacher);

    Teacher deleteTeacher(Integer document);

}

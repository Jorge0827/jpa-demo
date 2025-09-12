package com.jechavarria.jpa.service.teachers;

import java.util.List;

import com.jechavarria.jpa.model.dto.TeacherCreateRequest;
import com.jechavarria.jpa.model.dto.TeacherResponse;
public interface TeacherService {

    List<TeacherResponse> getAll();

    TeacherResponse create(TeacherCreateRequest teacherCreateRequest);

    

}

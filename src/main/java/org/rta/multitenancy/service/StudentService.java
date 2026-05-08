package org.rta.multitenancy.service;

import org.rta.multitenancy.dao.entity.Student;
import org.rta.multitenancy.dtos.requests.StudentRequestDTO;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface StudentService {
    List<Student> findAll();
    void saveStudent(StudentRequestDTO student);
    void updateStudent(StudentRequestDTO student);
}

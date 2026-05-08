package org.rta.multitenancy.controller;

import lombok.RequiredArgsConstructor;
import org.rta.multitenancy.dao.entity.Student;
import org.rta.multitenancy.dtos.requests.StudentRequestDTO;
import org.rta.multitenancy.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;

    @GetMapping
    public List<Student> findAll() {
        return service.findAll();
    }

    @PostMapping
    public void saveStudent(@RequestBody StudentRequestDTO student) {
        service.saveStudent(student);
    }

    @PutMapping
    public void updateStudent(@RequestBody StudentRequestDTO student) {
        service.updateStudent(student);
    }
}

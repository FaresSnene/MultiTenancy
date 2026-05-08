package org.rta.multitenancy.service.impl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.rta.multitenancy.context.TenantContextHolder;
import org.rta.multitenancy.dao.entity.Student;
import org.rta.multitenancy.dao.repository.StudentRepository;
import org.rta.multitenancy.dtos.requests.StudentRequestDTO;
import org.rta.multitenancy.mappers.StudentMapper;
import org.rta.multitenancy.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public void saveStudent(StudentRequestDTO student) {
        studentRepository.save(studentMapper.toStudent(student));
    }

    @Override
    public void updateStudent(StudentRequestDTO student) {
        studentRepository.findById(student.getFirstName())
                .ifPresent(s-> s.setLastName("Testing Save without commiting"));
    }
}

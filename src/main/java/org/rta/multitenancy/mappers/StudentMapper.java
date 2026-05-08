package org.rta.multitenancy.mappers;

import org.mapstruct.Mapper;
import org.rta.multitenancy.dao.entity.Student;
import org.rta.multitenancy.dtos.requests.StudentRequestDTO;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    Student toStudent(StudentRequestDTO student);
    StudentRequestDTO toStudentRequestDTO(Student student);
}

package org.rta.multitenancy.dao.repository;

import org.rta.multitenancy.dao.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, String> {

    Optional<Student> findById(String id);
}

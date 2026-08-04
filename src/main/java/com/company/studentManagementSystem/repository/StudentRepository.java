package com.company.studentManagementSystem.repository;

import com.company.studentManagementSystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByName(String name);

    Optional<Student> findByStudentCode(String studentCode);

    boolean existsByStudentCode(String studentCode);
}

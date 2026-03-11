package org.example.universitymanagement.repository;

import org.example.universitymanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<Student, Long> {}
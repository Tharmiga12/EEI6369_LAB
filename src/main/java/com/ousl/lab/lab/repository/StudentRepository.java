package com.ousl.lab.lab.repository;

import com.ousl.lab.lab.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<Student, Long> {
}
package com.ousl.lab.lab.controller;

import com.ousl.lab.lab.dto.StudentDTO;
import com.ousl.lab.lab.model.Student;
import com.ousl.lab.lab.repository.StudentRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    // Get all students
    @GetMapping
    public List<Student> getStudents() {
        return repository.findAll();
    }

    // Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Register a new student
    @PostMapping
    public Student addStudent(@RequestBody StudentDTO studentDTO) {

        Student student = new Student();

        student.setRegistrationNumber(studentDTO.getRegistrationNumber());
        student.setFullName(studentDTO.getFullName());
        student.setEmail(studentDTO.getEmail());
        student.setProgramme(studentDTO.getProgramme());

        return repository.save(student);
    }

    // Update student details
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @RequestBody StudentDTO studentDTO) {

        return repository.findById(id).map(existing -> {

            existing.setRegistrationNumber(studentDTO.getRegistrationNumber());
            existing.setFullName(studentDTO.getFullName());
            existing.setEmail(studentDTO.getEmail());
            existing.setProgramme(studentDTO.getProgramme());

            return ResponseEntity.ok(repository.save(existing));

        }).orElse(ResponseEntity.notFound().build());
    }

    // Delete a student
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {

        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
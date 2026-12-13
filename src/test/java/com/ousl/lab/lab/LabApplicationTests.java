package com.ousl.lab.lab;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LabApplicationTests {

    private StudentRepository repository;
    private LabApplication application;
    private Student student;

    @BeforeEach
    void setUp() {
        repository = mock(StudentRepository.class);
        application = new LabApplication(repository);

        student = new Student();
        student.setRegistrationNumber("STU001");
        student.setFullName("Sample Student");
        student.setEmail("student@example.com");
        student.setProgramme("Software Engineering");
    }

    @Test
    void testCreateStudent() {
        when(repository.save(student)).thenReturn(student);

        Student result = application.addStudent(student);

        assertEquals("STU001", result.getRegistrationNumber());
        verify(repository).save(student);
    }

    @Test
    void testGetAllStudents() {
        when(repository.findAll()).thenReturn(List.of(student));

        List<Student> result = application.getStudents();

        assertEquals(1, result.size());
        assertEquals("Sample Student", result.get(0).getFullName());
    }

    @Test
    void testGetStudentById() {
        when(repository.findById(1L))
                .thenReturn(Optional.of(student));

        var result = application.getStudent(1L);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(student, result.getBody());
    }

    @Test
    void testUpdateStudent() {
        Student updatedStudent = new Student();
        updatedStudent.setRegistrationNumber("STU001");
        updatedStudent.setFullName("Updated Student");
        updatedStudent.setEmail("updated@example.com");
        updatedStudent.setProgramme("Computer Science");

        when(repository.findById(1L))
                .thenReturn(Optional.of(student));

        when(repository.save(student)).thenReturn(student);

        var result = application.updateStudent(1L, updatedStudent);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals("Updated Student", student.getFullName());
        assertEquals("Computer Science", student.getProgramme());

        verify(repository).save(student);
    }

    @Test
    void testDeleteStudent() {
        when(repository.existsById(1L)).thenReturn(true);

        var result = application.deleteStudent(1L);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        verify(repository).deleteById(1L);
    }

    @Test
    void testStudentNotFound() {
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        var result = application.getStudent(99L);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
    }
}
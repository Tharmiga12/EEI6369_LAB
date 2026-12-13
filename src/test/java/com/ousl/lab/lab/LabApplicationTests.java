
package com.ousl.lab.lab;

import com.ousl.lab.lab.controller.StudentController;
import com.ousl.lab.lab.dto.StudentDTO;
import com.ousl.lab.lab.model.Student;
import com.ousl.lab.lab.repository.StudentRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LabApplicationTests {

    private StudentRepository repository;
    private StudentController controller;
    private Student student;
    private StudentDTO studentDTO;

    @BeforeEach
    void setUp() {
        repository = mock(StudentRepository.class);
        controller = new StudentController(repository);

        student = new Student();
        student.setRegistrationNumber("STU001");
        student.setFullName("Sara");
        student.setEmail("sara@gmail.com");
        student.setProgramme("BSE");

        studentDTO = new StudentDTO(
                "STU001",
                "Sara",
                "sara@gmail.com",
                "BSE"
        );
    }

    @Test
    void testCreateStudent() {
        when(repository.save(any(Student.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Student result = controller.addStudent(studentDTO);

        assertEquals("STU001", result.getRegistrationNumber());
        assertEquals("Sara", result.getFullName());
        assertEquals("sara@gmail.com", result.getEmail());
        assertEquals("BSE", result.getProgramme());

        verify(repository).save(any(Student.class));
    }

    @Test
    void testGetAllStudents() {
        when(repository.findAll()).thenReturn(List.of(student));

        List<Student> result = controller.getStudents();

        assertEquals(1, result.size());
        assertEquals("Sara", result.get(0).getFullName());
    }

    @Test
    void testGetStudentById() {
        when(repository.findById(1L))
                .thenReturn(Optional.of(student));

        var result = controller.getStudent(1L);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(student, result.getBody());
    }

    @Test
    void testUpdateStudent() {
        StudentDTO updatedStudent = new StudentDTO(
                "STU001",
                "Updated Student",
                "updated@example.com",
                "Computer Science"
        );

        when(repository.findById(1L))
                .thenReturn(Optional.of(student));

        when(repository.save(student)).thenReturn(student);

        var result = controller.updateStudent(1L, updatedStudent);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals("Updated Student", student.getFullName());
        assertEquals("Computer Science", student.getProgramme());

        verify(repository).save(student);
    }

    @Test
    void testDeleteStudent() {
        when(repository.existsById(1L)).thenReturn(true);

        var result = controller.deleteStudent(1L);

        assertEquals(HttpStatus.NO_CONTENT, result.getStatusCode());
        verify(repository).deleteById(1L);
    }

    @Test
    void testStudentNotFound() {
        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        var result = controller.getStudent(99L);

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
    }
}

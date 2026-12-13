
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
        student.setFullName("Sample Student");
        student.setEmail("student@example.com");
        student.setProgramme("Software Engineering");

        studentDTO = new StudentDTO();
        studentDTO.setRegistrationNumber("STU001");
        studentDTO.setFullName("Sample Student");
        studentDTO.setEmail("student@example.com");
        studentDTO.setProgramme("Software Engineering");
    }

    @Test
    void testCreateStudent() {
        when(repository.save(any(Student.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Student result = controller.addStudent(studentDTO);

        assertEquals("STU001", result.getRegistrationNumber());
        assertEquals("Sample Student", result.getFullName());
        assertEquals("student@example.com", result.getEmail());
        assertEquals("Software Engineering", result.getProgramme());

        verify(repository).save(any(Student.class));
    }

    @Test
    void testGetAllStudents() {
        when(repository.findAll()).thenReturn(List.of(student));

        List<Student> result = controller.getStudents();

        assertEquals(1, result.size());
        assertEquals("Sample Student", result.get(0).getFullName());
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
        StudentDTO updatedStudent = new StudentDTO();
        updatedStudent.setRegistrationNumber("STU001");
        updatedStudent.setFullName("Updated Student");
        updatedStudent.setEmail("updated@example.com");
        updatedStudent.setProgramme("Computer Science");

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

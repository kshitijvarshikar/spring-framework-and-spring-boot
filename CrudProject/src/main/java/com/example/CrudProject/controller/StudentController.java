package com.example.CrudProject.controller;

import com.example.CrudProject.entity.Student;
import com.example.CrudProject.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        System.out.println("Inside Controller");
        Student getStudent = studentService.saveStudent(student);
        System.out.println("Exit Controller");

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(getStudent);
    }
}


package com.example.CrudProject.service;

import com.example.CrudProject.entity.Student;
import com.example.CrudProject.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private StudentRepository studentRepository;

//    public StudentRepository getStudentRepository() {
//        return studentRepository;
//    }
//
//    public void setStudentRepository(StudentRepository studentRepository) {
//        this.studentRepository = studentRepository;
//    }


    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student saveStudent(Student studentReq){
        System.out.println("Inside Service");
        Student studentResp = studentRepository.save(studentReq);
        System.out.println("Exit Service");
        return studentResp;
    }
}

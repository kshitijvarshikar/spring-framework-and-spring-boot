package com.example.CrudProject.repository;

import com.example.CrudProject.entity.Student;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    public Student save(Student studentReq){
        System.out.println("Inside Repository");
        System.out.println("Exit Repository");

        Student s1 = new Student();
        s1.setName("kshitij");
        s1.setAge(21);
        s1.setEmail("kshitij@123");
        s1.setRollNo(3);
        s1.setSubject("SpringCore");

        return s1;
    }
}


package com.example.CrudProject.service;

import com.example.CrudProject.dto.CreateStudentRequestDto;
import com.example.CrudProject.dto.CreateStudentResponseDto;
import com.example.CrudProject.dto.UpdateStudentRequestDto;
import com.example.CrudProject.dto.UpdateStudentResponseDto;
import com.example.CrudProject.entity.Student;
import com.example.CrudProject.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Create Student
    public CreateStudentResponseDto createStudent(CreateStudentRequestDto studentReqDto) {

        if (emailExists(studentReqDto.getEmail())) {
            throw new DuplicateResourceException(
                    "Student with email " + studentReqDto.getEmail() + " already exists"
            );
        }

        Student student = mapToEntity(studentReqDto);

        Student savedStudent = studentRepository.save(student);

        return mapToCreateDto(savedStudent);
    }

    // Get Student By ID
    public CreateStudentResponseDto getStudent(Long id) {

        Student student = studentRepository.findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student with id " + id + " not found"
                ));

        return mapToCreateDto(student);
    }

    // Get All Students
    public List<CreateStudentResponseDto> getAllStudent() {

        List<Student> studentList = studentRepository.findByDeletedIsFalse();

        return studentList.stream()
                .map(this::mapToCreateDto)
                .toList();
    }

    // Update Student
    public UpdateStudentResponseDto updateStudent(
            Long id,
            UpdateStudentRequestDto studentReq
    ) {

        Student existingStudent = studentRepository.findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student with id " + id + " not found"
                ));

        existingStudent.setName(studentReq.getName());
        existingStudent.setRollNo(studentReq.getRollNo());
        existingStudent.setSubject(studentReq.getSubject());
        existingStudent.setAge(studentReq.getAge());
        existingStudent.setUpdatedAt(LocalDateTime.now());

        Student savedStudent = studentRepository.save(existingStudent);

        return mapToUpdateDto(savedStudent);
    }

    // Soft Delete Student
    public Boolean deleteStudentSoftly(Long id) {

        Student student = studentRepository.findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student with id " + id + " not found"
                ));

        student.setDeleted(true);
        student.setUpdatedAt(LocalDateTime.now());

        studentRepository.save(student);
        return null;
    }

    // Map Request DTO to Entity
    private Student mapToEntity(CreateStudentRequestDto studentReqDto) {

        Student student = new Student();

        student.setName(studentReqDto.getName());
        student.setAge(studentReqDto.getAge());
        student.setEmail(studentReqDto.getEmail());
        student.setRollNo(studentReqDto.getRollNo());
        student.setSubject(studentReqDto.getSubject());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        student.setDeleted(false);

        return student;
    }

    // Map Entity to Create Response DTO
    private CreateStudentResponseDto mapToCreateDto(Student student) {

        CreateStudentResponseDto responseDto = new CreateStudentResponseDto();

        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setEmail(student.getEmail());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setSubject(student.getSubject());
        responseDto.setMessage("Student fetched successfully");
        responseDto.setCreatedAt(student.getCreatedAt());
        responseDto.setUpdatedAt(student.getUpdatedAt());

        return responseDto;
    }

    // Map Entity to Update Response DTO
    private UpdateStudentResponseDto mapToUpdateDto(Student student) {

        UpdateStudentResponseDto responseDto = new UpdateStudentResponseDto();

        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setEmail(student.getEmail());
        responseDto.setRollNo(student.getRollNo());
        responseDto.setSubject(student.getSubject());
        responseDto.setMessage("Student updated successfully");

        return responseDto;
    }

    // Check Email Exists
    private boolean emailExists(String email) {
        return studentRepository.existsByEmail(email);
    }
}

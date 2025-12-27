package com.examly.springapp.service;

import com.examly.springapp.model.Student;
import java.util.List;
import java.util.Optional;

public interface StudentService {

    Student saveStudent(Student student);

    List<Student> getAllStudents();

    Optional<Student> getStudentById(Long studentId);

    Student updateStudent(Long studentId, Student student);
    
    Optional<Student> getStudentByEmail(String email);
}

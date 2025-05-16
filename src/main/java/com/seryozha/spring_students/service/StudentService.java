package com.seryozha.spring_students.service;

import java.util.List;

import com.seryozha.spring_students.model.Student;

public interface StudentService {

    List<Student> findAllStudent();
    String saveStudent(Student student);
    Student findByEmail(String email);
    Student updateStudent(Student student);
    void deleteStudent(String email);
}

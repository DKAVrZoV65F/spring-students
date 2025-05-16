package com.seryozha.spring_students.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.seryozha.spring_students.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    
    void deleteByEmail(String email);
    Student findStudentByEmail(String email);
}

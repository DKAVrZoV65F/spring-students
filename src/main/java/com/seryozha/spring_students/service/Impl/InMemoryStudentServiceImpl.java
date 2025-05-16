package com.seryozha.spring_students.service.Impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.seryozha.spring_students.model.Student;
import com.seryozha.spring_students.repository.InMemoryStudentDAO;
import com.seryozha.spring_students.service.StudentService;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class InMemoryStudentServiceImpl implements StudentService {

    private final InMemoryStudentDAO repository;

    @Override
    public List<Student> findAllStudent() {
        return repository.findAllStudent();
    }

    @Override
    public String saveStudent(Student student) {
        repository.saveStudent(student);
        return "Student successfully saved";
    }

    @Override
    public Student findByEmail(String email) {
        return repository.findByEmail(email);
    }

    @Override
    public Student updateStudent(Student student) {
        return repository.updateStudent(student);
    }

    @Override
    public void deleteStudent(String email) {
        repository.deleteStudent(email);
    }
    
}

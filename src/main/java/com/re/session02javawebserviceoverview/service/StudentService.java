package com.re.session02javawebserviceoverview.service;

import com.re.session02javawebserviceoverview.entity.Student;
import com.re.session02javawebserviceoverview.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;


    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> getAll(){
        return studentRepository.findAll();
    }
}

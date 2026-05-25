package com.re.session02javawebserviceoverview.repository;

import com.re.session02javawebserviceoverview.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {
    private static final List<Student> students;

    static {
        students = new ArrayList<>();
        students.add(new Student(1L, "Alice", 7.5));
        students.add(new Student(2L, "Bob", 5.5));
        students.add(new Student(3L, "Charlie", 9.5));
    }

    public List<Student> findAll(){
        return students;
    }
}

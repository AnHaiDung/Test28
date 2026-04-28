package com.demo.test28.service;

import com.demo.test28.model.entity.Student;
import java.util.List;

public interface StudentService {
    List<Student> getAll(String search);
    Student getById(Long id);
    void save(Student student);
    void delete(Long id);
}
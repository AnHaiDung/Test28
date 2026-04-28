package com.demo.test28.service.impl;

import com.demo.test28.model.entity.Student;
import com.demo.test28.repository.StudentRepository;
import com.demo.test28.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentRepository repo;

    @Override
    public List<Student> getAll(String search) {
        if (search == null || search.isEmpty()) return repo.findAll();
        return repo.findByFullNameContainingIgnoreCaseOrStudentCodeContainingIgnoreCase(search, search);
    }

    @Override
    public Student getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void save(Student student) {
        repo.save(student);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
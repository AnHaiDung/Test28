package com.demo.test28.repository;

import com.demo.test28.model.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByFullNameContainingIgnoreCaseOrStudentCodeContainingIgnoreCase(String name, String code);
}
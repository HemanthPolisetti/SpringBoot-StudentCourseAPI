package com.example.hemanth.course.repository;

import com.example.hemanth.course.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Long>{
    List<Student> findByNameContaining(String name);
}
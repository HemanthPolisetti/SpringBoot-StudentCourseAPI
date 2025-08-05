package com.example.hemanth.course.repository;

import com.example.hemanth.course.model.Course;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long>{
    List<Course> findByTitleContaining(String title);
}
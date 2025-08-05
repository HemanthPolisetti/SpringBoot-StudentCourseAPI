package com.example.hemanth.course.controller;
import com.example.hemanth.course.dto.CourseDTO;
import com.example.hemanth.course.service.CourseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/courses")
public class CourseController{
    @Autowired
    private CourseService courseService;

    @GetMapping
    public List<CourseDTO> getCourses(){
        return  courseService.getCourses();
    }

    @GetMapping("/{id}")
    public CourseDTO getCourseById(@PathVariable Long id){
        return courseService.getCourseById(id);
    }
    
    @PostMapping
    public CourseDTO createCourse(@RequestBody CourseDTO dto){
        return courseService.createCourse(dto);
    }

    @PutMapping("/{id}")
    public CourseDTO updateCourse(@PathVariable Long id , @RequestBody CourseDTO dto){
        return courseService.updateCourse(id , dto);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id){
        courseService.deleteCourse(id);
    }

}
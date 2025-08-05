package com.example.hemanth.course.service;

import com.example.hemanth.course.dto.StudentDTO;
import com.example.hemanth.course.model.Course;
import com.example.hemanth.course.model.Student;
import com.example.hemanth.course.dto.CourseDTO;
import com.example.hemanth.course.repository.CourseRepository;
import com.example.hemanth.course.repository.StudentRepository;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class CourseService{
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private StudentRepository studentRepository;

    private CourseDTO maptoDto(Course course){
        Set<Long> studentIds = course.getStudents()
        .stream()
        .map(Student::getId)
        .collect(Collectors.toSet());
        return new CourseDTO(course.getId(),course.getTitle(),course.getDescription(),studentIds);
    }

    private Course mapToEntity(CourseDTO dto){ 
        Course course = new Course();   // id , title , description and studentdetails
        course.setId(dto.getId()); //id
        course.setTitle(dto.getTitle()); //title 
        course.setDescription(dto.getDescription()); //description

        Set<Student> students = new HashSet<>();
        for(Long studentId:dto.getStudentIds()){
            Student student = studentRepository.findById(studentId)
            .orElseThrow(()->new NoSuchElementException("No student found with id"+studentId));
            
            students.add(student);
        }
        course.setStudents(students);

        return course;
    }



    public List<CourseDTO> getCourses(){
        return courseRepository.findAll()
                .stream()
                .map(this::maptoDto)
                .collect(Collectors.toList());
    
    }

    public CourseDTO getCourseById(Long id){
        Course course = courseRepository.findById(id)
                        .orElseThrow(()-> new NoSuchElementException("Course ledhu"+id));
        return(maptoDto(course));
        
    }

    public CourseDTO createCourse(CourseDTO dto){
        Course course = mapToEntity(dto);
        courseRepository.save(course);
        return maptoDto(course);
    }

    public CourseDTO updateCourse(Long id , CourseDTO dto){
        Course existing = courseRepository.findById(id)
                          .orElseThrow(()-> new NoSuchElementException("NO COURSE FOUND WITH THE ID"+id));
        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        
        Set<Student> students = new HashSet<>();

        for(Long studentId : dto.getStudentIds()){
            Student student = studentRepository.findById(studentId)
                                .orElseThrow(()->new NoSuchElementException("Not Found"+studentId));
            students.add(student);
        }
        existing.setStudents(students);

    courseRepository.save(existing);
    return maptoDto(existing);
    }

    public void deleteCourse(Long id){
        Course course = courseRepository.findById(id)
                        .orElseThrow(()->new NoSuchElementException("Not Found"+id));
        courseRepository.delete(course);
    }

}

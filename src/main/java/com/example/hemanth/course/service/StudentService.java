package com.example.hemanth.course.service;

import com.example.hemanth.course.dto.StudentDTO;
import com.example.hemanth.course.repository.StudentRepository;
import com.example.hemanth.course.repository.CourseRepository;
import com.example.hemanth.course.model.Student;
import com.example.hemanth.course.model.Course;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private  StudentRepository studentRepository;
    @Autowired
    private  CourseRepository courseRepository;

    private StudentDTO mapToDTO(Student student){
        Set<Long> courseIds = student.getCourses()
        .stream()
        .map(Course::getId)
        .collect(Collectors.toSet());
        return new StudentDTO(student.getId(),student.getName(),student.getEmail(),courseIds);
    }
    private Student mapToEntity(StudentDTO dto){
        Student student = new Student();
        student.setId(dto.getId());
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());

        Set<Course> courses = new HashSet<>();


        
        for(Long courseId:dto.getCourseIds()){
            Course course = courseRepository.findById(courseId).orElseThrow(()->new NoSuchElementException("No Course Found With this ID"+courseId));
            courses.add(course);
        }
        student.setCourses(courses);
        return student;
    }



    public List<StudentDTO> getAllStudents(){
        return studentRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
    public StudentDTO getStudentId(Long id){
        Student student = studentRepository.findById(id)
                        .orElseThrow(()->new NoSuchElementException("Student Not found with this id"+id));
        return mapToDTO(student);
    }


    public StudentDTO createStudent(StudentDTO reqBody){
        Student student = mapToEntity(reqBody);
        return mapToDTO(studentRepository.save(student));
    }

    public StudentDTO updateStudent(Long id , StudentDTO dto){
        Student existing = studentRepository.findById(id).orElseThrow(()->new NoSuchElementException("Student not found with the id "+id));
        existing.setName(dto.getName());
        existing.setEmail(dto.getEmail());
        return mapToDTO(studentRepository.save(existing));   
    }

    public void deleteStudent(Long id){
        Student existing = studentRepository.findById(id).orElseThrow(()-> new NoSuchElementException("No Student found to delete "+id));
        studentRepository.delete(existing);
    }
    public StudentDTO enrollStudentInCourse(Long studentId , Long courseId){
        Student student = studentRepository.findById(studentId)
                            .orElseThrow(()->new NoSuchElementException(
                                "Student Not found "+studentId
                            ));
        Course course = courseRepository.findById(courseId)
                        .orElseThrow(()->new NoSuchElementException(
                                "Course Not found "+courseId
                            ));

        student.getCourses().add(course);
        course.getStudents().add(student);

        return mapToDTO(student);
    }



}

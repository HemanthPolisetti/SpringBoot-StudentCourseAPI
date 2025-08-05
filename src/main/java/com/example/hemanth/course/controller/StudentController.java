package com.example.hemanth.course.controller;

import com.example.hemanth.course.dto.StudentDTO;
//Student Service
import com.example.hemanth.course.service.StudentService;

// import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/students")

public class StudentController{

@Autowired
private StudentService studentService; 

@GetMapping
public List<StudentDTO> getAllStudents(){
    return studentService.getAllStudents();

}

@GetMapping("/{id}")
public StudentDTO getStudentById(@PathVariable Long id){
    return studentService.getStudentId(id);
}

@PostMapping
public StudentDTO createStudent(@RequestBody StudentDTO reqBody){
    return studentService.createStudent(reqBody);
}

@PutMapping("/{id}")
public StudentDTO updateStudent(@PathVariable Long id , @RequestBody StudentDTO dto){
    return studentService.updateStudent(id,dto);
}

@DeleteMapping("/{id}")
public void deleteStudent(@PathVariable Long id){
    studentService.deleteStudent(id);
}

@PostMapping("/{studentId}/courses/{courseId}")
public StudentDTO enrollInCourse(@PathVariable Long studentId , @PathVariable Long courseId){
    return studentService.enrollStudentInCourse(studentId,courseId);
}










// @PutMapping
// public StudentDTO updateStudent(@PathVariable Long id , @Valid @RequestBody StudentDTO dto){
//     return studentService.updateStudent(id , dto);
// }

// @DeleteMapping("/{id}")
// public void deleteStudent(@PathVariable Long id){
//     return studentService.deleteStudent(id);
// }
}


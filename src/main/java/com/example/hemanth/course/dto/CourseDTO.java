package com.example.hemanth.course.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.HashSet;
import java.util.Set;

public class CourseDTO{
    private Long id;

    @NotBlank(message = "TITLE IVVARA")
    private String title;

    private String description;

    private Set<Long> studentIds = new HashSet<>();

    //Constructors
    public CourseDTO(){}

    public CourseDTO(Long id , String title , String description ,Set<Long> studentIds){
        this.id = id;
        this.title = title;
        this.description = description;
        this.studentIds = studentIds;
    }

    //GETTERS and Setters
     public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getTitle() {
    return title;
}

public void setTitle(String title) {
    this.title = title;
}

public String getDescription() {
    return description;
}

public void setDescription(String description) {
    this.description = description;
}

public Set<Long> getStudentIds() {
    return studentIds;
}

public void setStudents(Set<Long> studentIds) {
    this.studentIds = studentIds;
}

}
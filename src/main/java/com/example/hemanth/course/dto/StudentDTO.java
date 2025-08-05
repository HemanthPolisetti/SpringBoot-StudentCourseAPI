package com.example.hemanth.course.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.HashSet;
import java.util.Set;

public class StudentDTO{

    private Long id;

    @NotBlank(message = "Name should not be blank")
    private String name;

    @Email(message = "Email is not valid! try again")
    @NotBlank(message = "Email lekunda account entra edhava")
    private String email;

    private Set<Long> courseIds = new HashSet<>();

    //Constructor
    public StudentDTO(){}

    public StudentDTO(Long id, String name , String email , Set<Long> courseIds){
        this.id = id;
        this.name = name;
        this.email = email;
        this.courseIds = courseIds;
    }

    //Getters and Setters
public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getName() {
    return name;
}

public void setName(String name) {
    this.name = name;
}

public String getEmail() {
    return email;
}

public void setEmail(String email) {
    this.email = email;
}

public Set<Long> getCourseIds() {
    return courseIds;
}

public void setCourseIds(Set<Long> courseIds) {
    this.courseIds = courseIds;
}

}
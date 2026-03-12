package com.klu.springmvc;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id){

        if(id<=0){
            throw new InvalidInputException("Student ID must be positive");
        }

        if(id!=1){
            throw new StudentNotFoundException("Student not found with id "+id);
        }

        return new Student(1,"Rahul","Computer Science");
    }
}
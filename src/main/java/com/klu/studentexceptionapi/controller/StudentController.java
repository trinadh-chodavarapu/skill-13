package com.klu.studentexceptionapi.controller;

import com.klu.studentexceptionapi.model.Student;
import com.klu.studentexceptionapi.exception.StudentNotFoundException;
import com.klu.studentexceptionapi.exception.InvalidInputException;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {

        int studentId;

        // Check if input is a number
        try {
            studentId = Integer.parseInt(id);
        } 
        catch(NumberFormatException e) {
            throw new InvalidInputException("Student ID must be a number");
        }

        // Invalid ID
        if(studentId <= 0){
            throw new InvalidInputException("Invalid Student ID: " + studentId);
        }

        // Student not found
        if(studentId > 10){
            throw new StudentNotFoundException("Student not found with ID: " + studentId);
        }

        // Valid student
        return new Student(studentId,"Trinadh","CSE");
    }
}
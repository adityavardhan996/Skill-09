package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.exception.StudentNotFoundException;
import com.example.demo.exception.InvalidInputException;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable String id) {

        int studentId;

        try {
            studentId = Integer.parseInt(id);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Student ID must be a number");
        }

        if (studentId == 1) {
            return new Student(1, "Aditya", "CSE");
        } else {
            throw new StudentNotFoundException("Student with ID " + studentId + " not found");
        }
    }
}
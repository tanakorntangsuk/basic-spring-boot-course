package com.example4.restAPIs.controller;

import com.example4.restAPIs.entity.Student;
import com.example4.restAPIs.entity.StudentErrorResponse;
import com.example4.restAPIs.exception.StudentNotFoundException;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {
    //mock data student
    private List<Student> students ;

    @PostConstruct
    public void loadData(){
        students = new ArrayList<>();
        students.add(new Student("tanakorn","taengsuk"));
        students.add(new Student("jarupin","penrudom"));
        students.add(new Student("siriruk","janhome"));
    }

    // getAll
    @GetMapping("/students")
    public List<Student> getStudents() {
        return students;
    }

    // getStudent by id Path Variables
    @GetMapping("/students/{id}")
    public Student getStudent(@PathVariable int id) {

        if ((id >= students.size()) || (id < 0)){
            throw new StudentNotFoundException("id not found - " + id); // Message error
        }
        return students.get(id);
    }
}

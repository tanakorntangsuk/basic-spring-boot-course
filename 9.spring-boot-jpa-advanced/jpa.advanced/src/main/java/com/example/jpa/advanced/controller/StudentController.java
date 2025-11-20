package com.example.jpa.advanced.controller;

import com.example.jpa.advanced.Service.StudentService;
import com.example.jpa.advanced.dto.StudentDto;
import com.example.jpa.advanced.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    StudentService studentService;

    //student
    @PostMapping("/")
    public ResponseEntity<Student> createStudent(@RequestBody StudentDto studentDto) {
        Student saved = studentService.createStudentAddCourse(studentDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/")
    public List<Student> searchStudentAll(){
        return studentService.getAllCourse();
    }

    @GetMapping("/{id}")
    public Optional<Student> getStudentById(@PathVariable Integer id) {
        return studentService.findStudentById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        studentService.deleteStudentById(id);
        return "Student deleted successfully";
    }
}

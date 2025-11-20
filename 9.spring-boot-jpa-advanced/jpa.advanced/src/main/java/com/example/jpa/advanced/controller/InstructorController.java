package com.example.jpa.advanced.controller;

import com.example.jpa.advanced.Service.InstructorService;
import com.example.jpa.advanced.entity.Instructor;
import com.example.jpa.advanced.entity.InstructorDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/instructor")
public class InstructorController {

    @Autowired
    InstructorService instructorService;

    @PostMapping("/")
    public Instructor addInstuctor (@RequestBody Instructor instructor){
        return instructorService.addInstructor(instructor);
    }

    @GetMapping("/")
    public List<Instructor> searchInstructorAll(){
        return instructorService.getAllInstructor();
    }

    @GetMapping("/{id}")
    public Optional<Instructor> searchInstructorById (@PathVariable Integer id){
        return instructorService.findInstructorById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteInstructor (@PathVariable Integer id){
        instructorService.deleteInstructorById(id);
        return "delete succeed";
    }

    @PutMapping("/{id}")
    public Instructor updateInstructor(@PathVariable Integer id, @RequestBody Instructor instructor) {
        return instructorService.updateInstructor(id, instructor);
    }

    @PatchMapping("/{id}")
    public Instructor patchInstructorAndDetail(@PathVariable Integer id, @RequestBody Instructor instructor) {
        return instructorService.updateInstructorAndDetail(id, instructor);
    }

    // detail
    @GetMapping("/detail/{id}")
    public ResponseEntity<?> getInstructorDetail(@PathVariable Integer id) {
        Optional<InstructorDetail> detail = instructorService.findInstructorDetailById(id);
        if (detail.isPresent()) {
            return ResponseEntity.ok(detail.get());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("InstructorDetail with id " + id + " not found");
    }

    @DeleteMapping("/detail/{id}")
    public ResponseEntity<?> deleteDetail(@PathVariable Integer id) {
        instructorService.deleteInstructorDetailById(id);
        return ResponseEntity.ok("Deleted detail with id = " + id);
    }
}

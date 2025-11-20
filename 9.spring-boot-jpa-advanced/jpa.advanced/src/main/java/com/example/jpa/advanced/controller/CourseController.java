package com.example.jpa.advanced.controller;

import com.example.jpa.advanced.Service.CourseService;
import com.example.jpa.advanced.dto.InstructorDto;
import com.example.jpa.advanced.entity.Course;
import com.example.jpa.advanced.entity.Review;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/course")
public class CourseController {
    @Autowired
    CourseService courseService;

    //course
    @GetMapping("/")
    public List<Course> searchCourseAll(){
        return courseService.getAllCourse();
    }

    //createCourse
    @PostMapping("/{instructorId}")
    public ResponseEntity<Course> createCourseById(@PathVariable Integer instructorId, @RequestBody Course course){
        Course newCourse = courseService.createCourseById(instructorId, course);
        return ResponseEntity.status(HttpStatus.CREATED).body(newCourse);
    }

    // เพิ่ม Student เข้าไปใน Course
    @PostMapping("/{courseId}/students/{studentId}")
    public ResponseEntity<Course> addStudentToCourse(@PathVariable Integer courseId, @PathVariable Integer studentId) {
        Course updated = courseService.addStudentToCourse(courseId, studentId);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}")
    public Optional<Course> getCoursesById(@PathVariable Integer id) {
        return courseService.findCourseById(id);
    }

    // Instructor คนนี้สอน Course ไหนบ้าง
    @GetMapping("/instructor/{id}")
    public List<Course> getCoursesByIdInstructor(@PathVariable Integer id) {
        return courseService.findCourseByIdInstructor(id);
    }

    // Course นี Instructor ไหนสอน
    @GetMapping("{courseId}/instructor")
    public InstructorDto getInstructorByCourse(@PathVariable Integer courseId) {
        return courseService.getInstructorByCourseId(courseId);
    }

    @PatchMapping("/{id}")
    public Course patchCourse(@PathVariable Integer id, @RequestBody Course course) {
        return courseService.updateCourse(id, course);
    }

    @DeleteMapping("/{id}")
    public String deleteCourse(@PathVariable Integer id){
        courseService.deleteCourseById(id);
        return "delete succeed";
    }

    // Review
    // addReviewByCourseId
    @PostMapping("/reviews/{courseId}")
    public ResponseEntity<Review> addReview(@PathVariable Integer courseId, @RequestBody Review review) {
        Review addReview = courseService.addReviewToCourseById(courseId, review);
        return ResponseEntity.status(HttpStatus.CREATED).body(addReview);
    }


}

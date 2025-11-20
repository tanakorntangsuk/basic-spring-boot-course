package com.example.jpa.advanced.repository;

import com.example.jpa.advanced.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course,Integer> {
    List<Course> findByInstructor_Id(Integer instructorId);
}

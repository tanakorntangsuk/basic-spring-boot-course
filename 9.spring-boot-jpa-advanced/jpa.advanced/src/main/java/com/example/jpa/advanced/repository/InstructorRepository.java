package com.example.jpa.advanced.repository;

import com.example.jpa.advanced.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorRepository extends JpaRepository<Instructor, Integer> {
}

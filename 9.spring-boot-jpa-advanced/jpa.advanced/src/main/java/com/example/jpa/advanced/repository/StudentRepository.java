package com.example.jpa.advanced.repository;

import com.example.jpa.advanced.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}

package com.example.jpa.advanced.repository;

import com.example.jpa.advanced.entity.InstructorDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorDetailRepository extends JpaRepository<InstructorDetail,Integer> {
}

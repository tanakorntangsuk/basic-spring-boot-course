package com.example.jpa.advanced.repository;

import com.example.jpa.advanced.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ReviewRepository extends JpaRepository<Review, Integer> {
}

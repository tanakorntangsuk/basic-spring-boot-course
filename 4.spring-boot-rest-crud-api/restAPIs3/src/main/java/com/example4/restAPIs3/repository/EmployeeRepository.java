package com.example4.restAPIs3.repository;

import com.example4.restAPIs3.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
    Optional<Employee> findById(Integer Id);
    void deleteById(Integer Id);
}

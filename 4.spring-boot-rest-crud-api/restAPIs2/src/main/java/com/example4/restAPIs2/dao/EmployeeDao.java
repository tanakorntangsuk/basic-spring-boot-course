package com.example4.restAPIs2.dao;

import com.example4.restAPIs2.entity.Employee;

import java.util.List;

public interface EmployeeDao {
    List<Employee> findAll();
    Employee findById(int Id);
    Employee save(Employee employee);
    void deleteById(int Id);

}

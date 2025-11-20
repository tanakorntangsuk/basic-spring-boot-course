package com.example4.restAPIs3.service;

import com.example4.restAPIs3.entity.Employee;
import com.example4.restAPIs3.repository.EmployeeRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }


    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    public Optional<Employee> findById(int id) {
        Optional<Employee> employee = employeeRepository.findById(id);

        if (employee.isPresent()) { // เช็กว่าข้างใน Optional มีค่ามั้ย
            employee.get();
        } else { // ไม่พบ id ที่ค้นหา
            throw new RuntimeException("Did not find employee id - " + id);
        }
        return employee;
    }

    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    public void deleteById(int id) {
        employeeRepository.deleteById(id);
    }
}

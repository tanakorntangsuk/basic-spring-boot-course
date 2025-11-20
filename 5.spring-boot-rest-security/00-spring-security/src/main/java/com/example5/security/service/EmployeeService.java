package com.example5.security.service;

import com.example5.security.entity.Employee;
import com.example5.security.repository.EmployeeRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private PasswordEncoder passwordEncoder;

    public EmployeeService(EmployeeRepository employeeRepository, PasswordEncoder passwordEncoder) {
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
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

    //ต้องสร้าง entity ก่อน
//    public void registerUser(User user) {
//        String encodedPassword = passwordEncoder.encode(user.getPassword());
//        user.setPassword(encodedPassword);
//
//        userRepository.save(user);
//    }
}

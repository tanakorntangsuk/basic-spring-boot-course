package com.example4.restAPIs3.controller;

import com.example4.restAPIs3.entity.Employee;
import com.example4.restAPIs3.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class EmployeeController {

    private final EmployeeService employeeService;

    private final ObjectMapper objectMapper;

    public EmployeeController(EmployeeService employeeService, ObjectMapper objectMapper) {
        this.employeeService = employeeService;
        this.objectMapper = objectMapper;
    }

    @GetMapping("/employees")
    public List<Employee> findAll(){
        return employeeService.findAll();
    }

    @GetMapping("/employees/{id}")
    public Optional<Employee> findById(@PathVariable Integer id){
        Optional<Employee> employee = employeeService.findById(id);
        if (employee.isEmpty()){
            throw new RuntimeException("Employee id not found : "+ id);
        }
        return employee ;
    }

    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee employee){
        employee.setId(null);
        Employee dbEmployee = employeeService.save(employee);
        return dbEmployee;
    }

    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee employee){
        Employee daEmployee = employeeService.save(employee);
        return daEmployee;
    }

    @PatchMapping("/employees/{id}")
    public Employee patchEmployee(@PathVariable Integer id, @RequestBody Map<String, Object> patchPayload){
        Optional<Employee> employee = employeeService.findById(id); //ดึงข้อมูล employee โดยใช้ Id

        if(employee.isEmpty()){
            throw new RuntimeException("Employee id not found - " + id);
        }
        // ไม่สารมารถ update id ได้
        if(patchPayload.containsKey("id")){
            throw new RuntimeException("Employee id not allowed in  request body - " + id);
        }

        Employee patchedEmployee = apply(patchPayload,employee);

        Employee dbEmployee = employeeService.save(patchedEmployee);
        return dbEmployee;
    }

    private Employee apply(Map<String, Object> patchPayload, Optional<Employee> employee) {
         // employee แปลงเป็น Json
        ObjectNode employeeNode = objectMapper.convertValue(employee, ObjectNode.class);

        // patchPayload แปลงเป็น Json
        ObjectNode patchNode = objectMapper.convertValue(patchPayload, ObjectNode.class);

        // Update รวมลง employee
        employeeNode.setAll(patchNode);

        return objectMapper.convertValue(employeeNode, Employee.class);
    }

    @DeleteMapping("/employees/{id}")
    public String deleteEmployee (@PathVariable Integer id) {
        Optional<Employee> employee = employeeService.findById(id); //ดึงข้อมูล employee โดยใช้ Id
        if(employee.isEmpty()){
            throw new RuntimeException("Employee id not found - " + id);
        }
        employeeService.deleteById(id);

        return "Delete employee id - " + id;
    }
}

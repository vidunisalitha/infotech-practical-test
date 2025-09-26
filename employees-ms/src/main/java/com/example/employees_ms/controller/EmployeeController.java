package com.example.employees_ms.controller;

import com.example.employees_ms.data.Employee;
import com.example.employees_ms.data.EmployeeLoginDto;
import com.example.employees_ms.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping(path = "/employees")
    public List<Employee> getAllEmployees(){
        return employeeService.getAllEmployees();
    }

    @GetMapping(path = "/employees/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        return employeeService.getEmployeeById(id);
    }

    @PostMapping(path = "/employees")
    public Employee createEmployee(@RequestBody Employee emp){
        return employeeService.createEmployee(emp);
    }

    @PutMapping(path = "/employees")
    public Employee updateEmployee(@RequestBody Employee emp){
        return employeeService.updateEmployee(emp);
    }

    @DeleteMapping(path = "/employees/{id}")
    public String deleteEmployee(@PathVariable int id){
        employeeService.deleteEmployee(id);
        return "Record of "+id+" deleted.";
    }

    @GetMapping(path = "/employees", params = {"email"})
    public Employee getEmployeeByEmail(@RequestParam String email){
        return employeeService.getEmployeeByEmail(email);
    }

    @PostMapping(path = "/employees/login")
    public ResponseEntity<?> employeeLogin(@RequestBody EmployeeLoginDto req){
        return employeeService.employeeLogin(req);
    }
}

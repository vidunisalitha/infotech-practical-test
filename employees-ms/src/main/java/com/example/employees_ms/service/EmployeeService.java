package com.example.employees_ms.service;

import com.example.employees_ms.data.Employee;
import com.example.employees_ms.data.EmployeeLoginDto;
import com.example.employees_ms.data.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository employeeRepo;

    public List<Employee> getAllEmployees(){
        return employeeRepo.findAll();
    }

    public Employee getEmployeeById(int id) {
        Optional<Employee> emp = employeeRepo.findById(id);
        return emp.orElse(null);
    }

    public Employee createEmployee(Employee emp){
        return employeeRepo.save(emp);
    }

    public Employee updateEmployee(Employee emp){
        return employeeRepo.save(emp);
    }

    public void deleteEmployee(int id){
        employeeRepo.deleteById(id);
    }

    public Employee getEmployeeByEmail(String email){
        Optional<Employee> emp = employeeRepo.getEmployeeByEmail(email);
        return emp.orElse(null);
    }

    public ResponseEntity<?> employeeLogin(EmployeeLoginDto req){
        Optional<Employee> empOpt = employeeRepo.getEmployeeByEmail(req.getEmail());

        if(empOpt.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Email is not registered");
        }
        Employee emp = empOpt.get();
        if(!(req.getPassword().equals(emp.getPassword()))){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Password is incorrect");
        }
        Map<String, Object> resp = new HashMap<>();
        resp.put("id", emp.getId());
        resp.put("name", emp.getName());
        resp.put("email", emp.getEmail());
        resp.put("position", emp.getPosition());
        resp.put("message", "Login Successful");

        return ResponseEntity.ok(resp);
    }
}

package com.example.department_ms.controller;

import com.example.department_ms.data.Department;
import com.example.department_ms.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @GetMapping(path = "/departments")
    public List<Department> getAllDepartments(){
        return departmentService.getAllDepartments();
    }

    @GetMapping(path = "/departments/{id}")
    public Department getDepartmentById(@PathVariable int id) {
        return departmentService.getDepartmentById(id);
    }

    @PostMapping(path = "/departments")
    public Department createDepartment(@RequestBody Department dep){
        return departmentService.createDepartment(dep);
    }

    @PutMapping(path = "/departments")
    public Department updateDepartment(@RequestBody Department dep){
        return departmentService.updateDepartment(dep);
    }

    @DeleteMapping(path = "/departments/{id}")
    public String deleteDepartment(@PathVariable int id){
        departmentService.deleteDepartment(id);
        return "Record of "+id+" deleted.";
    }
}

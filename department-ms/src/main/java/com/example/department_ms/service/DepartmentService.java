package com.example.department_ms.service;

import com.example.department_ms.data.Department;
import com.example.department_ms.data.DepartmentRepsitory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {
    @Autowired
    private DepartmentRepsitory departmentRepo;

    public List<Department> getAllDepartments(){
        return departmentRepo.findAll();
    }

    public Department getDepartmentById(int id) {
        Optional<Department> dep = departmentRepo.findById(id);
        return dep.orElse(null);
    }

    public Department createDepartment(Department dep){
        return departmentRepo.save(dep);
    }

    public Department updateDepartment(Department dep){
        return departmentRepo.save(dep);
    }

    public void deleteDepartment(int id){
        departmentRepo.deleteById(id);
    }
}

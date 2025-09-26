package com.example.employees_ms.data;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    @Query("select emp from Employee emp where emp.email=?1")
    Optional<Employee> getEmployeeByEmail(String email);
}

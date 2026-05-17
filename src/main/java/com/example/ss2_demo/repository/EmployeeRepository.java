package com.example.ss2_demo.repository;

import com.example.ss2_demo.model.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> getEmployeesByEmpNameContaining(String empName);
}

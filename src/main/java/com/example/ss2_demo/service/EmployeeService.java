package com.example.ss2_demo.service;

import com.example.ss2_demo.model.entity.Employee;

import java.util.List;

public interface EmployeeService {
    List<Employee> getEmployees();
    Employee getEmployeeById(Long empId);
    Employee insertEmployee(Employee employee);
    Employee updateEmployee(Long id, Employee employee);
    Boolean deleteEmployeeId(Long id);
    List<Employee> getEmployeeByName(String empName);
}

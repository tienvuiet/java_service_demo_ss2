package com.example.ss2_demo.service.impl;

import com.example.ss2_demo.model.entity.Employee;
import com.example.ss2_demo.repository.EmployeeRepository;
import com.example.ss2_demo.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    @Override
    public List<Employee> getEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeById(Long empId) {
        return employeeRepository.findById(empId).orElseThrow(() -> new NoSuchElementException("Khong ton tai id"));
    }

    @Override
    public Employee insertEmployee(Employee employee) {
       return employeeRepository.save(employee);
    }

    @Override
    public Employee updateEmployee(Long empId, Employee employee) {
        employeeRepository.findById(empId).orElseThrow(() -> new NoSuchElementException("Khong ton tai id"));
        employee.setEmpId(empId);
        return  employeeRepository.save(employee);
    }

    @Override
    public Boolean deleteEmployeeId(Long empId) {
        employeeRepository.findById(empId).orElseThrow(() -> new NoSuchElementException("Khong ton tai id"));
        employeeRepository.deleteById(empId);
        return true;
    }

    @Override
    public List<Employee> getEmployeeByName(String empName) {
        return employeeRepository.getEmployeesByEmpNameContaining(empName);
    }
}

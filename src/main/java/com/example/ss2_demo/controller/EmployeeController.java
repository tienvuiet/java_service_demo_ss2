package com.example.ss2_demo.controller;


import com.example.ss2_demo.model.dto.response.ApiDataResponse;
import com.example.ss2_demo.model.entity.Employee;
import com.example.ss2_demo.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;
    @GetMapping
    public ResponseEntity<ApiDataResponse<List<Employee>>> getEmployees(){
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Lay danh sach nhan vien thanh cong",
                employeeService.getEmployees(),
                HttpStatus.OK
        ), HttpStatus.OK);
    }


    @PostMapping
    public ResponseEntity<ApiDataResponse<Employee>> insertEmployee(
            @RequestBody Employee employee
    ){
         return new ResponseEntity<>(
                 new ApiDataResponse<>(
                         true,
                         "Them moi nhan vien thanh cong",
                         employeeService.insertEmployee(employee),
                         HttpStatus.CREATED
                 ), HttpStatus.CREATED
         );
    }
}

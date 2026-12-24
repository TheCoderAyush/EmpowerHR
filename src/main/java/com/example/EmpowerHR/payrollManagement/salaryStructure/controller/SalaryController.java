package com.example.EmpowerHR.payrollManagement.salaryStructure.controller;

import com.example.EmpowerHR.payrollManagement.salaryStructure.dto.RequestDto;
import com.example.EmpowerHR.payrollManagement.salaryStructure.entity.Salary;
import com.example.EmpowerHR.payrollManagement.salaryStructure.service.SalaryService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/salary")
@RequiredArgsConstructor
public class SalaryController {

    private final SalaryService salaryService;

    @PostMapping("/create")
    public ResponseEntity<Salary> createSalary(RequestDto  salary){
        return ResponseEntity.ok(salaryService.createSalary(salary));
    }
}

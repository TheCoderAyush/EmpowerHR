package com.example.EmpowerHR.payrollManagement.salaryStructure.controller;

import com.example.EmpowerHR.payrollManagement.salaryStructure.dto.RequestDto;
import com.example.EmpowerHR.payrollManagement.salaryStructure.dto.ResponseDto;
import com.example.EmpowerHR.payrollManagement.salaryStructure.entity.Salary;
import com.example.EmpowerHR.payrollManagement.salaryStructure.service.SalaryService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salary")
@RequiredArgsConstructor
public class SalaryController {

    private final SalaryService salaryService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createSalary(@RequestBody RequestDto  salary){
        return ResponseEntity.ok(salaryService.createSalary(salary));
    }
    @GetMapping("/employee")
    public ResponseEntity<ResponseDto> getSalaryOfEmployee(@RequestParam Long id){
        return ResponseEntity.ok(salaryService.getSalaryOfAEmployee(id));
    }
    @GetMapping("/all")
    public  ResponseEntity<List<ResponseDto>> getSalaryOfAllEmployee(){
        return ResponseEntity.ok(salaryService.getAllSalary());
    }
    @PatchMapping("/updateSalary")
    public ResponseEntity<ResponseDto> updateSalaryStructure(@RequestBody RequestDto dto){
        return ResponseEntity.ok(salaryService.updateSalary(dto.getEmployeeId(),dto));
    }
}

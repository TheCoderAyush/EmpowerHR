package com.example.EmpowerHR.employee.controller;


import com.example.EmpowerHR.employee.dto.RequestDto;
import com.example.EmpowerHR.employee.dto.ResponseDto;
import com.example.EmpowerHR.employee.dto.UpdateRequestDto;
import com.example.EmpowerHR.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    private EmployeeService employeeService;

    EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }

    @PostMapping
    public ResponseEntity<ResponseDto> createEmployee(@Valid @RequestBody RequestDto requestDto){

       return ResponseEntity.ok( employeeService.createEmployee(requestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDto> getAEmployee( @PathVariable Long id){
        return ResponseEntity.ok(employeeService.getAEmployee(id));
    }

    @GetMapping
    public ResponseEntity<List<ResponseDto>> getAllEmployee(){
        return ResponseEntity.ok(employeeService.getAllEmployee());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ResponseDto> updateEmployee(@Valid @RequestBody UpdateRequestDto requestDto, @PathVariable Long id){
        return ResponseEntity.ok(employeeService.updateEmployee(requestDto,id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(employeeService.deleteEmployee(id));
    }
    @GetMapping("/getAllEmp/{id}")
    public ResponseEntity<List<ResponseDto>> getAllEmp(@PathVariable Long id){

        return ResponseEntity.ok(employeeService.getAllEmployeess(id));
    }
}

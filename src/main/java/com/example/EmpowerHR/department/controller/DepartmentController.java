package com.example.EmpowerHR.department.controller;


import com.example.EmpowerHR.department.dto.DepartmentRequestDto;
import com.example.EmpowerHR.department.dto.DepartmentResponseDto;
import com.example.EmpowerHR.department.service.DepartmentService;
import com.example.EmpowerHR.employee.entity.Employee;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/department")
public class DepartmentController{

    private  final DepartmentService departmentService;

    DepartmentController(DepartmentService service){
        this.departmentService=service;
    }

    // create
    @PostMapping
    public ResponseEntity<DepartmentResponseDto> createDepartment( @Valid @RequestBody  DepartmentRequestDto requestDto){
       DepartmentResponseDto departmentResponseDto= departmentService.createDepartment(requestDto);
        return ResponseEntity.ok(departmentResponseDto);
    }

    // Get A single Department
    @GetMapping("/{id}")
    public ResponseEntity<DepartmentResponseDto> getADepartment(@PathVariable Long id){

       return ResponseEntity.status(HttpStatus.OK).body(departmentService.getADepartment(id));
    }

    // Get All Department
    @GetMapping
    public ResponseEntity<List<DepartmentResponseDto>> getAllDepartment(){

        return ResponseEntity.status(HttpStatus.OK).body(departmentService.getAllDepartment());
    }

    // Delete Department
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDepartment( @PathVariable Long id){

        departmentService.deleteDepartment(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Department Deleted ");
    }

    //Update Department
    @PatchMapping("/{id}")
    public ResponseEntity<DepartmentResponseDto> updateDepartment(@RequestBody DepartmentRequestDto requestDto,@PathVariable Long id){

       return  ResponseEntity.status(HttpStatus.CREATED).body(departmentService.updateDepartment(requestDto,id));


    }

}

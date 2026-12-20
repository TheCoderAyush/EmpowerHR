package com.example.EmpowerHR.department.service;

import com.example.EmpowerHR.department.dto.DepartmentRequestDto;
import com.example.EmpowerHR.department.dto.DepartmentResponseDto;
import com.example.EmpowerHR.employee.entity.Employee;

import java.util.List;

public interface DepartmentService {

    DepartmentResponseDto createDepartment(DepartmentRequestDto department);

     DepartmentResponseDto  updateDepartment(DepartmentRequestDto requestDto,Long id);

     void deleteDepartment(Long id);

     DepartmentResponseDto getADepartment(Long id);

     List<DepartmentResponseDto> getAllDepartment();


}

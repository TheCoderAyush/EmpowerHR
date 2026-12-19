package com.example.EmpowerHR.department.service;

import com.example.EmpowerHR.department.dto.DepartmentRequestDto;
import com.example.EmpowerHR.department.dto.DepartmentResponseDto;

import java.util.List;

public interface DepartmentService {

    public DepartmentResponseDto createDepartment(DepartmentRequestDto department);

    public DepartmentResponseDto  updateDepartment(DepartmentRequestDto requestDto,Long id);

    public void deleteDepartment(Long id);

    public DepartmentResponseDto getADepartment(Long id);

    public List<DepartmentResponseDto> getAllDepartment();
}

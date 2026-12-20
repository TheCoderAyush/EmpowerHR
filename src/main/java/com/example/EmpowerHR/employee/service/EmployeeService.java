package com.example.EmpowerHR.employee.service;

import com.example.EmpowerHR.employee.dto.RequestDto;
import com.example.EmpowerHR.employee.dto.ResponseDto;
import com.example.EmpowerHR.employee.dto.UpdateRequestDto;


import java.util.List;

public interface EmployeeService {
    ResponseDto createEmployee(RequestDto requestDto);

    ResponseDto getAEmployee(Long id);

    List<ResponseDto> getAllEmployee();

    ResponseDto updateEmployee(UpdateRequestDto requestDto,Long id);

    String deleteEmployee(Long id);
     List<ResponseDto> getAllEmployeess(Long id);


}

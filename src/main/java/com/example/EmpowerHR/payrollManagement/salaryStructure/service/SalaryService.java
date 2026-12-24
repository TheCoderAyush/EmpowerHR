package com.example.EmpowerHR.payrollManagement.salaryStructure.service;

import com.example.EmpowerHR.employee.entity.Employee;
import com.example.EmpowerHR.employee.entity.EmployeeStatus;
import com.example.EmpowerHR.employee.repository.EmployeeRepository;
import com.example.EmpowerHR.exception.ResourceNotFoundException;
import com.example.EmpowerHR.payrollManagement.salaryStructure.dto.RequestDto;
import com.example.EmpowerHR.payrollManagement.salaryStructure.entity.Salary;
import com.example.EmpowerHR.payrollManagement.salaryStructure.repository.SalaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class SalaryService {

    private final SalaryRepository salaryRepository;
    private final EmployeeRepository employeeRepository;

    public Salary createSalary(RequestDto requestDto){
        return salaryRepository.save(mapToentity(requestDto));


    }
    public Salary mapToentity(RequestDto requestDto){
        Salary salary = new Salary();
        Employee employee = employeeRepository.findByIdAndStatusNot( requestDto.getEmployeeId(), EmployeeStatus.TERMINATED)
                .orElseThrow(()-> new ResourceNotFoundException("EMployee Not found"));
        salary.setBasicSalary(requestDto.getBasicSalary());
        salary.setPf(requestDto.getPf());
        salary.setAllowances(requestDto.getAllowances());
        salary.setHra(requestDto.getHra());
        salary.setEmployee(employee);
        salary.setProfessionalTax(requestDto.getProfessionalTax());
        return salary;
    }
}

package com.example.EmpowerHR.payrollManagement.salaryStructure.service;

import com.example.EmpowerHR.employee.entity.Employee;
import com.example.EmpowerHR.employee.entity.EmployeeStatus;
import com.example.EmpowerHR.employee.repository.EmployeeRepository;
import com.example.EmpowerHR.exception.DuplicationException;
import com.example.EmpowerHR.exception.ResourceNotFoundException;
import com.example.EmpowerHR.payrollManagement.salaryStructure.dto.RequestDto;
import com.example.EmpowerHR.payrollManagement.salaryStructure.dto.ResponseDto;
import com.example.EmpowerHR.payrollManagement.salaryStructure.entity.Salary;
import com.example.EmpowerHR.payrollManagement.salaryStructure.repository.SalaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor

public class SalaryService {

    private final SalaryRepository salaryRepository;
    private final EmployeeRepository employeeRepository;

    public ResponseDto createSalary(RequestDto requestDto) {
        if (isCreatingAgain(requestDto))
            throw new DuplicationException("Salary Already Defined for Employee : " + requestDto.getEmployeeId());
        Salary salary = mapToentity(requestDto);
        salaryRepository.save(salary);
        return entityToDto(salary);
    }

    public ResponseDto getSalaryOfAEmployee(Long id) {
        Salary salary = salaryRepository.findByEmployeeId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee Salary not defined"));
        return entityToDto(salary);
    }

    public ResponseDto updateSalary(Long id, RequestDto dto) {
        Salary salary = salaryRepository.findByEmployeeId(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee Salary is not Defined"));
        if (dto.getBasicSalary() != null)
            salary.setBasicSalary(dto.getBasicSalary());
        if (dto.getAllowances() != null)
            salary.setAllowances(dto.getAllowances());
        if (dto.getPf() != null)
            salary.setPf(dto.getPf());
        if (dto.getProfessionalTax() != null)
            salary.setProfessionalTax(dto.getProfessionalTax());
        if (dto.getHra() != null)
            salary.setHra(dto.getHra());

        salaryRepository.save(salary);
        return entityToDto(salary);
    }

    public Salary mapToentity(RequestDto requestDto) {
        Salary salary = new Salary();
        Employee employee = employeeRepository.findByIdAndStatusNot(requestDto.getEmployeeId(), EmployeeStatus.TERMINATED)
                .orElseThrow(() -> new ResourceNotFoundException("Employee Not found"));
        salary.setBasicSalary(requestDto.getBasicSalary());
        salary.setPf(requestDto.getPf());
        salary.setAllowances(requestDto.getAllowances());
        salary.setHra(requestDto.getHra());
        salary.setEmployee(employee);
        salary.setProfessionalTax(requestDto.getProfessionalTax());
        return salary;
    }

    public ResponseDto entityToDto(Salary salary) {
        ResponseDto dto = new ResponseDto();
        dto.setPf(salary.getPf());
        dto.setHra(salary.getHra());
        dto.setBasicSalary(salary.getBasicSalary());
        dto.setAllowances(salary.getAllowances());
        dto.setEmployeeName(salary.getEmployee().getName());
        dto.setEmployeeId(salary.getEmployee().getId());
        dto.setProfessionalTax(salary.getProfessionalTax());
        dto.setTotalCtc(salary.getTotalCtc());

        return dto;
    }
    public  boolean isCreatingAgain(RequestDto dto){
       return salaryRepository.existsByEmployeeId(dto.getEmployeeId());
    }
    public List<ResponseDto> getAllSalary(){
        List<Salary> s = salaryRepository.findAll();
        return s.stream().map(this::entityToDto).toList();
    }
}

package com.example.EmpowerHR.payrollManagement.salaryStructure.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
public class ResponseDto {

    private BigDecimal basicSalary;
    private BigDecimal hra;
    private BigDecimal allowances;
    private BigDecimal professionalTax;
    private BigDecimal pf;
    private Long employeeId;
    private String employeeName;
}

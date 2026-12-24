package com.example.EmpowerHR.payrollManagement.salaryStructure.dto;

import com.example.EmpowerHR.employee.entity.Employee;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
public class RequestDto {
    @NotNull(message = "Basics Salary Cannot be NUll")
    private BigDecimal basicSalary;
    @NotNull(message = "hra  Cannot be NUll")
    private BigDecimal hra;
    @NotNull(message = "allowances Cannot be NUll")
    private BigDecimal allowances;
    @NotNull(message = "professional tax Cannot be NUll")
    private BigDecimal professionalTax;
    @NotNull(message = "provident fund Cannot be NUll")
    private BigDecimal pf;
    @NotNull(message = "EMployee Id cannot be null")
    private long employeeId;
}

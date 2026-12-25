package com.example.EmpowerHR.payrollManagement.payroll.entity;

import com.example.EmpowerHR.employee.entity.Employee;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Setter
@Getter
@Entity
public class Payroll {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "employeeId")
    private Employee employee;
    @Enumerated(EnumType.STRING)
    private PayrollStatus status;
    private BigDecimal grossSalary;
    private BigDecimal netSalary;
    private BigDecimal totalDeductions;
    private LocalDate month;
    private LocalDate year;
    private Long payableDays;
}

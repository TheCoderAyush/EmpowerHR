package com.example.EmpowerHR.payrollManagement.salaryStructure.entity;

import com.example.EmpowerHR.employee.entity.Employee;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
@Entity
public class Salary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private BigDecimal basicSalary;
    private BigDecimal hra;
    private BigDecimal allowances;
    private BigDecimal professionalTax;
    private BigDecimal pf;
    @ManyToOne
    @JoinColumn(name = "employee_Id")
    private Employee employee;
}

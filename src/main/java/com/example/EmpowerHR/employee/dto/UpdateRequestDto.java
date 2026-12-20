package com.example.EmpowerHR.employee.dto;

import com.example.EmpowerHR.department.entity.Department;
import com.example.EmpowerHR.employee.entity.EmployeeStatus;
import com.example.EmpowerHR.employee.entity.EmployeeType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Setter
@Getter
public class UpdateRequestDto {


    private String Name;
    private String email;
    private String phone_No;
    private String designation;
    private BigDecimal salary;
    private int age;
    @Enumerated(EnumType.STRING)
    private EmployeeStatus status;
    @Enumerated(EnumType.STRING)
    private EmployeeType type;
    @ManyToOne
    @JoinColumn(name = "dept_id")
    private long departmentId;
}

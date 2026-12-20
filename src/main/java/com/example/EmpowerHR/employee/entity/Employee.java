package com.example.EmpowerHR.employee.entity;


import com.example.EmpowerHR.department.entity.Department;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String Name;
    private String email;
    private String phone_No;
    private String designation;
    private BigDecimal salary;
    private LocalDate dob;
    private int age;
    private  LocalDate joiningDate;
    @Enumerated(EnumType.STRING)
    private EmployeeStatus status;

    @Enumerated(EnumType.STRING)
    private EmployeeType type;

    @ManyToOne
    @JoinColumn(name = "dept_id")
    private Department department;
}

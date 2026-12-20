package com.example.EmpowerHR.employee.dto;

import com.example.EmpowerHR.employee.entity.EmployeeStatus;
import com.example.EmpowerHR.employee.entity.EmployeeType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Setter
@Getter

public class ResponseDto {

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


    private long departmentId;
    private String departmentName;

}

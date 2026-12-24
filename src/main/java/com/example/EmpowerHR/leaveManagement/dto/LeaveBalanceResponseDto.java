package com.example.EmpowerHR.leaveManagement.dto;

import com.example.EmpowerHR.employee.entity.Employee;
import com.example.EmpowerHR.leaveManagement.entity.LeaveType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

public class LeaveBalanceResponseDto {

    private LeaveType type;
    private long totalAllotted;
    private long used;
    private long remaining;
    private long year;
    private long employeeId;
    private String employeeName;
}

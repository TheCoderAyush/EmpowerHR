package com.example.EmpowerHR.leaveManagement.dto;

import com.example.EmpowerHR.leaveManagement.entity.LeaveType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class LeaveRequestDto {

    private LocalDate startDate;
    private LocalDate endDate;

    private String reason;
    private int leaveDays;

    private LeaveType type;

    private Long employeeId;

}

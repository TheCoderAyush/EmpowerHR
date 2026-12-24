package com.example.EmpowerHR.leaveManagement.dto;


import com.example.EmpowerHR.leaveManagement.entity.LeaveStatus;
import com.example.EmpowerHR.leaveManagement.entity.LeaveType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


@Setter
@Getter
@AllArgsConstructor
public class LeaveResponseDto {
    private LocalDate startDate;
    private LocalDate endDate;

   // private String reason;
    private long leaveDays;
    @Enumerated(EnumType.STRING)
    private LeaveStatus status;
    @Enumerated(EnumType.STRING)
    private LeaveType type;
    private Long employeeId;
    private LocalDate appliedDate;
    private LocalDate operationalDate;
    private Long year;
}

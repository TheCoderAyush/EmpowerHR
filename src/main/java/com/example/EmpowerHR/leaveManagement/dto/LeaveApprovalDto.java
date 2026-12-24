package com.example.EmpowerHR.leaveManagement.dto;

import com.example.EmpowerHR.leaveManagement.entity.LeaveStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class LeaveApprovalDto {

    private long id;
    private String employeeName;
    private long employeeId;
    private LocalDate appliedDate;
    private LocalDate operationalDate;
    private LeaveStatus status;
}

package com.example.EmpowerHR.attendance.dto;

import com.example.EmpowerHR.attendance.entity.AttendanceStatus;
import lombok.Getter;
import lombok.Setter;


@Setter
@Getter

public class MonthlyResponseDto {


    private Long employeeId;
    private String empName;
    private Long duration;
    private AttendanceStatus status;
}

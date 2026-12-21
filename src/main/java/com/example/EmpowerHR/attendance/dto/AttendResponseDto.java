package com.example.EmpowerHR.attendance.dto;

import com.example.EmpowerHR.attendance.entity.AttendanceStatus;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

@Setter
@Getter
@NoArgsConstructor
public class AttendResponseDto {


    private Long employeeId;
    private LocalDate localDate;
    private LocalTime checkInTime;
    private LocalTime checkOutTime;
    private String empName;
    private Long duration;
    private AttendanceStatus status;

}

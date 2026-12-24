package com.example.EmpowerHR.leaveManagement.entity;

import com.example.EmpowerHR.employee.entity.Employee;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@Entity
@Table(name = "LeavesTable")
public class Leave {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private LocalDate startDate;
    private LocalDate endDate;

    //private String reason;
    private long leaveDays;
    @Enumerated(EnumType.STRING)
    private LeaveStatus status;
    @Enumerated(EnumType.STRING)
    private LeaveType type;

    private long year;
    @ManyToOne
    @JoinColumn(name = "employee_Id")
    private Employee employee;

    private LocalDate appliedDate;
    private LocalDate operationalDate;


}

package com.example.EmpowerHR.leaveManagement.entity;

import com.example.EmpowerHR.employee.entity.Employee;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class LeaveBalance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Enumerated(EnumType.STRING)
    private LeaveType type;
    private long totalAllotted;
    private long used;
    private long remaining;
    private long year;
    @ManyToOne
    @JoinColumn(name = "employeeId")
    private Employee employee;



}

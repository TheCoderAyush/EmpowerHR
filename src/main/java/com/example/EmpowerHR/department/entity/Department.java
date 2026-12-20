package com.example.EmpowerHR.department.entity;

import com.example.EmpowerHR.employee.entity.Employee;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

@Entity
public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    String name;

    LocalDateTime createdAt;

    boolean active;

    String code;

    @OneToMany(mappedBy = "department",cascade = CascadeType.ALL)
    private List<Employee> employee;



}

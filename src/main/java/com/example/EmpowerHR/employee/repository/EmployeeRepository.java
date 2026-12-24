package com.example.EmpowerHR.employee.repository;


import com.example.EmpowerHR.employee.entity.Employee;
import com.example.EmpowerHR.employee.entity.EmployeeStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository  extends JpaRepository<Employee,Long> {

    Optional<Employee> findByIdAndStatusNot(Long id,EmployeeStatus status);

    Optional<List<Employee>> findByStatusNot(EmployeeStatus status);

    boolean existsByEmail(String email);

    boolean existsByIdAndStatusIs(Long id,EmployeeStatus status);
}

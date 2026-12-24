package com.example.EmpowerHR.payrollManagement.salaryStructure.repository;

import com.example.EmpowerHR.payrollManagement.salaryStructure.entity.Salary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalaryRepository extends JpaRepository<Salary, Long> {
}

package com.example.EmpowerHR.payrollManagement.payroll.repository;

import com.example.EmpowerHR.payrollManagement.payroll.entity.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PayrollRepository extends JpaRepository<Payroll , Long> {
}

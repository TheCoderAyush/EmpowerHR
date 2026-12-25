package com.example.EmpowerHR.payrollManagement.payroll.service;

import com.example.EmpowerHR.payrollManagement.payroll.repository.PayrollRepository;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class PayrollService {
    private final PayrollRepository payrollRepository;

}

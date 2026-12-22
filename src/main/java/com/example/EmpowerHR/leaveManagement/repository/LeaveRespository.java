package com.example.EmpowerHR.leaveManagement.repository;

import com.example.EmpowerHR.leaveManagement.entity.Leave;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveRespository extends JpaRepository<Leave,Long> {
}

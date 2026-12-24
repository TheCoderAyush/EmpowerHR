package com.example.EmpowerHR.leaveManagement.repository;

import com.example.EmpowerHR.leaveManagement.entity.LeaveBalance;
import com.example.EmpowerHR.leaveManagement.entity.LeaveType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LeaveBalanceRepository extends JpaRepository<LeaveBalance , Long> {

    List<LeaveBalance> findByEmployeeIdAndYear(Long id, Long year);

    List<LeaveBalance> findByYear(Long year);

    Optional<LeaveBalance> findByEmployeeIdAndYearAndType(Long id, Long year,LeaveType type);
}

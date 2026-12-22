package com.example.EmpowerHR.leaveManagement.repository;

import com.example.EmpowerHR.leaveManagement.entity.Leave;
import com.example.EmpowerHR.leaveManagement.entity.LeaveStatus;
import com.example.EmpowerHR.leaveManagement.entity.LeaveType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LeaveRepository extends JpaRepository<Leave,Long> {
    Optional<List<Leave>> findByStatus(LeaveStatus status);

    boolean existsByEmployeeIdAndStatusIsOrStatusIs(long employeeId,LeaveStatus status,LeaveStatus status2);

    Optional<List<Leave>> findByEmployeeId(long employeeId);

    Optional<List<Leave>> findByType(LeaveType type);
}

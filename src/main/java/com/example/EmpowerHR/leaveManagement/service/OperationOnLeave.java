package com.example.EmpowerHR.leaveManagement.service;

import com.example.EmpowerHR.exception.ResourceNotFoundException;
import com.example.EmpowerHR.leaveManagement.dto.LeaveApprovalDto;
import com.example.EmpowerHR.leaveManagement.entity.Leave;
import com.example.EmpowerHR.leaveManagement.entity.LeaveStatus;
import com.example.EmpowerHR.leaveManagement.repository.LeaveRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class OperationOnLeave {


    private final LeaveRepository leaveRepository;
    private final LeaveBalanceMaintainance maintainance;

    @Transactional
    public LeaveApprovalDto approveOrRejectLeave(long leaveId, LeaveStatus status){
        Leave leave = leaveRepository.findByIdAndStatusIs(leaveId,LeaveStatus.PENDING)
                .orElseThrow(()->new ResourceNotFoundException("EMPLOYEE DIDN'T APPLIED FOR LEAVE"));
        leave.setOperationalDate(LocalDate.now());
        leave.setStatus(status);
        Leave leave1= leaveRepository.save(leave);
        if (status.equals(LeaveStatus.APPROVED))
            maintainance.deductLeave(leaveId,leave.getType(),(long)LocalDate.now().getYear());



        return entityToDto(leave1);


    }
    public LeaveApprovalDto entityToDto(Leave leave){
        LeaveApprovalDto approvalDto = new LeaveApprovalDto();

        approvalDto.setId(leave.getId());
        approvalDto.setOperationalDate(LocalDate.now());
        approvalDto.setStatus(leave.getStatus());
        approvalDto.setAppliedDate(leave.getAppliedDate());
        approvalDto.setEmployeeName(leave.getEmployee().getName());
        approvalDto.setEmployeeId(leave.getEmployee().getId());

        return approvalDto;
    }
}

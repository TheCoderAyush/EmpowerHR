package com.example.EmpowerHR.leaveManagement.service;

import com.example.EmpowerHR.employee.entity.Employee;
import com.example.EmpowerHR.exception.ResourceNotFoundException;
import com.example.EmpowerHR.leaveManagement.dto.LeaveBalanceResponseDto;
import com.example.EmpowerHR.leaveManagement.dto.LeaveRequestDto;
import com.example.EmpowerHR.leaveManagement.entity.Leave;
import com.example.EmpowerHR.leaveManagement.entity.LeaveBalance;
import com.example.EmpowerHR.leaveManagement.entity.LeaveStatus;
import com.example.EmpowerHR.leaveManagement.entity.LeaveType;
import com.example.EmpowerHR.leaveManagement.repository.LeaveBalanceRepository;
import com.example.EmpowerHR.leaveManagement.repository.LeaveRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveBalanceMaintainance {

    private final LeaveBalanceRepository leaveRepository;
    private final LeaveRepository repository;

    private long getAllocatedLeave(LeaveType type){
        return switch (type){
            case CASUAL -> 5 ;
            case PAID -> 2;
            case SICK -> 10;
            case UNPAID -> 3;
        };
    }
    @Transactional
    public void initializeLeaves(Employee employee){
        long year = LocalDate.now().getYear();

        for (LeaveType type1 : LeaveType.values()){

            long allocatedLeave= getAllocatedLeave(type1);
            LeaveBalance leave = new LeaveBalance();
            leave.setEmployee(employee);
            leave.setType(type1);
            leave.setTotalAllotted(allocatedLeave);
            leave.setUsed(0);
            leave.setRemaining(allocatedLeave);
            leave.setYear(year);
            leaveRepository.save(leave);
        }
    }

    public List<LeaveBalanceResponseDto> getLeaveBalance(Long id,Long year){
        List<LeaveBalance> balances = leaveRepository.findByEmployeeIdAndYear(id,year);
        if (balances.isEmpty()) throw new ResourceNotFoundException("Employee Not Exists");
        return balances.stream().map(this::entityToDto).toList();

    }

    public LeaveBalanceResponseDto entityToDto(LeaveBalance leaveBalance){
        LeaveBalanceResponseDto responseDto = new LeaveBalanceResponseDto();

        responseDto.setTotalAllotted(leaveBalance.getTotalAllotted());
        responseDto.setUsed(leaveBalance.getUsed());
        responseDto.setYear(leaveBalance.getYear());
        responseDto.setRemaining(leaveBalance.getRemaining());
        responseDto.setType(leaveBalance.getType());
        responseDto.setEmployeeId(leaveBalance.getEmployee().getId());
        responseDto.setEmployeeName(leaveBalance.getEmployee().getName());

        return responseDto;
    }

    public void deductLeave(Long id,LeaveType type,Long year){
        Leave leave = repository.findByIdAndStatusIs(id,LeaveStatus.APPROVED)
                .orElseThrow(()->new ResourceNotFoundException("Leave is Not Listed"));
        LeaveBalance balance = leaveRepository.findByEmployeeIdAndYearAndType(leave.getEmployee().getId(),year,type).orElseThrow(()->new ResourceNotFoundException("Employee Didn't have approved leave"));

        if(leave.getLeaveDays() > balance.getRemaining() ) throw new RuntimeException("Leave not Available");

        long getLeave =  balance.getRemaining()-leave.getLeaveDays();
        balance.setUsed(leave.getLeaveDays());
        balance.setRemaining(getLeave);

        leaveRepository.save(balance);

    }
}

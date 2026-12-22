package com.example.EmpowerHR.leaveManagement.service;

import com.example.EmpowerHR.exception.DuplicationException;
import com.example.EmpowerHR.exception.ResourceNotFoundException;
import com.example.EmpowerHR.exception.WrongDateFormat;
import com.example.EmpowerHR.employee.entity.Employee;
import com.example.EmpowerHR.employee.entity.EmployeeStatus;
import com.example.EmpowerHR.employee.repository.EmployeeRepository;
import com.example.EmpowerHR.leaveManagement.dto.LeaveRequestDto;
import com.example.EmpowerHR.leaveManagement.dto.LeaveResponseDto;
import com.example.EmpowerHR.leaveManagement.entity.Leave;
import com.example.EmpowerHR.leaveManagement.entity.LeaveStatus;
import com.example.EmpowerHR.leaveManagement.entity.LeaveType;
import com.example.EmpowerHR.leaveManagement.repository.LeaveRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;


@Service
public class LeaveService  {

    private LeaveRepository leaveRespository;
    private EmployeeRepository employeeRepository;

     LeaveService(LeaveRepository leaveRespository, EmployeeRepository employeeRepository) {
        this.leaveRespository = leaveRespository;
        this.employeeRepository = employeeRepository;
    }


    public LeaveResponseDto applyLeave(LeaveRequestDto requestDto){
        if (!(isBefore(requestDto.getStartDate(),requestDto.getEndDate()))) throw new WrongDateFormat("Start date should not be after end date");
        if (isApplyingAgainForLeave(requestDto)) throw  new DuplicationException("You Leave is still Pending \nCannot apply Again");
      Leave leave=  leaveRespository.save(dtoToEntity(requestDto));

        return entityToDto(leave);
    }

    public Leave dtoToEntity(LeaveRequestDto requestDto){
        Leave leave = new Leave();

        Employee employee = employeeRepository.findByIdAndStatusNot(requestDto.getEmployeeId(), EmployeeStatus.TERMINATED)
                .orElseThrow(()-> new ResourceNotFoundException("Employee not found In database"));

        leave.setEmployee(employee);
        leave.setStatus(LeaveStatus.PENDING);
        leave.setLeaveDays((calculateLeaveDays(requestDto.getStartDate(),requestDto.getEndDate())));
        leave.setType(requestDto.getType());
        leave.setStartDate(requestDto.getStartDate());
        leave.setEndDate(requestDto.getEndDate());
        leave.setAppliedDate(LocalDate.now());

        return leave;
    }


    public LeaveResponseDto entityToDto(Leave leave){
       LeaveResponseDto leaveResponseDto = new LeaveResponseDto(
               leave.getStartDate(),
               leave.getEndDate(),
               leave.getLeaveDays(),
               leave.getStatus(),
               leave.getType(),
               leave.getEmployee().getId(),
               leave.getAppliedDate(),
               leave.getOperationalDate()
       );
       return leaveResponseDto;
    }

    public boolean isBefore(LocalDate startDate, LocalDate endDate){
       if (startDate.isBefore(endDate)) return true;
       return false;
    }


    public long calculateLeaveDays(LocalDate startDate, LocalDate endDate){
        long days = ChronoUnit.DAYS.between(startDate,endDate);
        return days;
    }


    public List<LeaveResponseDto> getApplicationByStatus(LeaveStatus status){
        List<Leave> leaves = leaveRespository.findByStatus(status).orElseThrow(()-> new ResourceNotFoundException("No "+status+" leaves Exists"));
        return leaves.stream().map(this::entityToDto).toList();
    }

    public boolean isApplyingAgainForLeave(LeaveRequestDto requestDto){

         return leaveRespository.existsByEmployeeIdAndStatusIsOrStatusIs(requestDto.getEmployeeId(),LeaveStatus.PENDING,LeaveStatus.REJECTED);
    }

    public List<LeaveResponseDto> getLeavesOfEmployee(long emloyeeId){

         List<Leave> leave = leaveRespository.findByEmployeeId(emloyeeId).orElseThrow(()-> new ResourceNotFoundException("Employee Not Exists"));

         return leave.stream().map(this::entityToDto).toList();
    }


    public List<LeaveResponseDto> getLeavesByType(LeaveType type){
         List<Leave> leave = leaveRespository.findByType(type).orElseThrow(()-> new ResourceNotFoundException("No "+type+" leave Exist"));
         return leave.stream().map(this::entityToDto).toList();
    }

}

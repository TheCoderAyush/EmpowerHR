package com.example.EmpowerHR.leaveManagement.controller;

import com.example.EmpowerHR.leaveManagement.dto.LeaveApprovalDto;
import com.example.EmpowerHR.leaveManagement.dto.LeaveRequestDto;
import com.example.EmpowerHR.leaveManagement.dto.LeaveResponseDto;
import com.example.EmpowerHR.leaveManagement.entity.LeaveStatus;
import com.example.EmpowerHR.leaveManagement.entity.LeaveType;
import com.example.EmpowerHR.leaveManagement.service.LeaveService;
import com.example.EmpowerHR.leaveManagement.service.OperationOnLeave;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leave")
public class LeaveController {

    private LeaveService leaveService;
    private OperationOnLeave operationOnLeave;

    LeaveController(LeaveService leaveService,OperationOnLeave leave) {
        this.leaveService = leaveService;
        this.operationOnLeave=leave;
    }

    @PostMapping("/apply")
    public ResponseEntity<LeaveResponseDto> applyToLeave(@Valid @RequestBody LeaveRequestDto requestDto) {
        return ResponseEntity.ok(leaveService.applyLeave(requestDto));
    }

    @GetMapping("/status")
    public ResponseEntity<List<LeaveResponseDto>> getAllLeavesByStatus(@RequestParam LeaveStatus status) {
        return ResponseEntity.ok(leaveService.getApplicationByStatus(status));
    }

    @GetMapping("/employee")
    private ResponseEntity<List<LeaveResponseDto>> getAllLeavesOfEmployee(@RequestParam long id,@RequestParam Long year) {
        return ResponseEntity.ok(leaveService.getLeavesOfEmployee(id,year));
    }

    @GetMapping("/type")
    private ResponseEntity<List<LeaveResponseDto>> getAllLeavesByType(@RequestParam LeaveType type) {
        return ResponseEntity.ok(leaveService.getLeavesByType(type));
    }

    @PutMapping("/operation")
    public ResponseEntity<LeaveApprovalDto> operationOnLeave(@RequestParam long id, @RequestParam LeaveStatus status)
    {
        return ResponseEntity.ok(operationOnLeave.approveOrRejectLeave(id,status));
    }



}

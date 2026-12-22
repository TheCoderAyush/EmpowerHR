package com.example.EmpowerHR.leaveManagement.controller;

import com.example.EmpowerHR.leaveManagement.dto.LeaveRequestDto;
import com.example.EmpowerHR.leaveManagement.dto.LeaveResponseDto;
import com.example.EmpowerHR.leaveManagement.entity.LeaveStatus;
import com.example.EmpowerHR.leaveManagement.entity.LeaveType;
import com.example.EmpowerHR.leaveManagement.service.LeaveService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leave")
public class LeaveController {

    private LeaveService leaveService;

     LeaveController(LeaveService leaveServiceImp){
        this.leaveService = leaveService;
    }

    @PostMapping("/apply")
    public ResponseEntity<LeaveResponseDto> applyToLeave(  @Valid @RequestBody LeaveRequestDto requestDto){
        return ResponseEntity.ok(leaveService.applyLeave(requestDto));
    }
    @GetMapping("/status")
    public ResponseEntity<List<LeaveResponseDto>> getAllLeavesByStatus(@RequestParam LeaveStatus status){
         return ResponseEntity.ok(leaveService.getApplicationByStatus(status));
    }
    @GetMapping("/employee")
    private ResponseEntity<List<LeaveResponseDto>> getAllLeavesOfEmployee(@RequestParam long id){
         return ResponseEntity.ok(leaveService.getLeavesOfEmployee(id));
    }
    @GetMapping("/type")
    private ResponseEntity<List<LeaveResponseDto>> getAllLeavesByType(@RequestParam LeaveType type){
         return ResponseEntity.ok(leaveService.getLeavesByType(type));
    }


}

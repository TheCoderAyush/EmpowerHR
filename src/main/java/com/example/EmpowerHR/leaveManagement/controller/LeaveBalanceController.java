package com.example.EmpowerHR.leaveManagement.controller;

import com.example.EmpowerHR.leaveManagement.dto.LeaveBalanceResponseDto;
import com.example.EmpowerHR.leaveManagement.entity.LeaveBalance;
import com.example.EmpowerHR.leaveManagement.service.LeaveBalanceMaintainance;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/balance")
public class LeaveBalanceController {

    private final LeaveBalanceMaintainance maintainance;

    LeaveBalanceController(LeaveBalanceMaintainance maintainance){
        this.maintainance=maintainance;
    }

    @GetMapping("/getBalance")
    private ResponseEntity<List<LeaveBalanceResponseDto>> getByEmployeeId(@RequestParam long id, @RequestParam long year){
        return ResponseEntity.ok(maintainance.getLeaveBalance(id,year));
    }


}

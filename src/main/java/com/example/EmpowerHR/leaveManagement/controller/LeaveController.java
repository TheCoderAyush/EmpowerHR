package com.example.EmpowerHR.leaveManagement.controller;

import com.example.EmpowerHR.leaveManagement.service.LeaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/leave")
@RequiredArgsConstructor
public class LeaveController {

    private LeaveService leaveService;


}

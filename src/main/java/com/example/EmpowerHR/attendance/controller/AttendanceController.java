package com.example.EmpowerHR.attendance.controller;

import com.example.EmpowerHR.attendance.dto.AttendRequestDto;
import com.example.EmpowerHR.attendance.dto.AttendResponseDto;
import com.example.EmpowerHR.attendance.dto.MonthlyResponseDto;
import com.example.EmpowerHR.attendance.service.AttendanceService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/attendence")
public class AttendanceController {

    private final AttendanceService attendanceService;

    AttendanceController(AttendanceService attendanceService){
        this.attendanceService=attendanceService;
    }

    @PostMapping("/checkIn")
    public ResponseEntity<AttendResponseDto> checkIn(@Valid @RequestBody AttendRequestDto requestDto){

        return ResponseEntity.ok(attendanceService.saveCheckIn(requestDto));

    }

    @PutMapping("/checkOut")
    public ResponseEntity<String> checkOut( @Valid @RequestBody AttendRequestDto requestDto){

        return ResponseEntity.ok(attendanceService.saveCheckOut(requestDto));
    }

    @GetMapping("/{id}")

    public ResponseEntity<List<AttendResponseDto>> getEmployeeAttendence(@PathVariable  Long id){

        return ResponseEntity.ok(attendanceService.getEmployeeAttendance(id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmpAttendance(@PathVariable Long id){

        attendanceService.deleteEmployeeAttendance(id);

        return ResponseEntity.noContent().build();
    }
    @GetMapping("/date")
    public ResponseEntity<List<MonthlyResponseDto>> getDayWiseAttendance(@RequestParam LocalDate date){
        return ResponseEntity.ok(attendanceService.getDateWiseReport(date));
    }
    @GetMapping("/month")
    public ResponseEntity<List<MonthlyResponseDto>> getMonthlyAttendance(@RequestParam int year, @RequestParam int month){
        return ResponseEntity.ok(attendanceService.getMonthlyAttendance(year,month));
    }


}

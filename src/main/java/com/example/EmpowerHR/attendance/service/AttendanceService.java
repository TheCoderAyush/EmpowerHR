package com.example.EmpowerHR.attendance.service;

import com.example.EmpowerHR.attendance.dto.AttendRequestDto;
import com.example.EmpowerHR.attendance.dto.AttendResponseDto;
import com.example.EmpowerHR.attendance.entity.Attendance;
import com.example.EmpowerHR.attendance.entity.AttendanceStatus;
import com.example.EmpowerHR.attendance.repository.AttendanceRepository;
import com.example.EmpowerHR.department.exception.DuplicationException;
import com.example.EmpowerHR.department.exception.ResourceNotFoundException;
import com.example.EmpowerHR.employee.entity.Employee;
import com.example.EmpowerHR.employee.entity.EmployeeStatus;
import com.example.EmpowerHR.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class AttendanceService {

    private  AttendanceRepository attendenceRepository;
    private EmployeeRepository employeeRepository;

    AttendanceService(AttendanceRepository attendenceRepository,EmployeeRepository repository){
        this.attendenceRepository=attendenceRepository;
        this.employeeRepository=repository;
    }

    public AttendResponseDto saveCheckIn(AttendRequestDto attendance ){
      Attendance attendance1=  dtoToEntity(attendance);

        if ((isDuplicateCheckIn(attendance1))) throw new DuplicationException("You Cannot Check Again");
        attendance1.setStatus(AttendanceStatus.PRESENT);
        attendenceRepository.save(attendance1);

        return entityToDto(attendance1);
     }

    public String saveCheckOut(AttendRequestDto requestDto){
        Attendance attendance = attendenceRepository.findByEmployeeIdAndLocalDate(requestDto.getEmployeeId(),LocalDate.now()).orElseThrow(()-> new ResourceNotFoundException("Employee did not Checked In"));

        if (isCheckingOutAgain(attendance)) throw new DuplicationException("You Cannot CheckOut Twice a Day");
        attendance.setCheckOutTime(LocalTime.now());

        Duration duration = Duration.between(attendance.getCheckInTime(),attendance.getCheckOutTime());

        long getDuration =  duration.toHours();
        attendance.setDuration(getDuration);
        attendenceRepository.save(attendance);
        

        return "Checked Out \n Have a Nice Day";
    }
     public void  deleteEmployeeAttendance(Long id){
        List<Attendance> a = attendenceRepository.findByEmployeeId(id);

        if (a.isEmpty())  throw new ResourceNotFoundException("EMPLOYEE DOES NOT EXISTS");

        attendenceRepository.deleteAll(a);

    }


    private Attendance dtoToEntity(AttendRequestDto requestDto){
        Attendance attendance = new Attendance();

        attendance.setCheckInTime(LocalTime.now());
        attendance.setLocalDate(LocalDate.now());
        Employee employee = employeeRepository.findByIdAndStatusNot(requestDto.getEmployeeId(), EmployeeStatus.TERMINATED).orElseThrow(()-> new ResourceNotFoundException("Employee Not Exists"));
        attendance.setEmployee(employee);


        return attendance;
    }

    public List<AttendResponseDto> getEmployeeAttendance(Long id){
        List<Attendance> attendance = attendenceRepository.findByEmployeeId(id);

        if (attendance.isEmpty()) throw new ResourceNotFoundException("EMPLOYEE DOES NOT EXISTS");

        return attendance.stream().map(this::entityToDto).toList();
    }
    public AttendResponseDto entityToDto(Attendance
                                         attendance){
        AttendResponseDto responseDto = new AttendResponseDto();

        responseDto.setCheckInTime(attendance.getCheckInTime());
        responseDto.setCheckOutTime(attendance.getCheckOutTime());
        responseDto.setLocalDate(attendance.getLocalDate());
        responseDto.setEmployeeId(attendance.getEmployee().getId());
        responseDto.setEmpName(attendance.getEmployee().getName());

        return responseDto;
    }
    public boolean isDuplicateCheckIn(Attendance attendance){
      return attendenceRepository.existsByEmployeeIdAndLocalDate(attendance.getEmployee().getId(),LocalDate.now());
    }

    public boolean isCheckingOutAgain(Attendance attendance) {
        return attendance.getCheckOutTime() != null;
    }


}

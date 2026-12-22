package com.example.EmpowerHR.leaveManagement.dto;

import com.example.EmpowerHR.leaveManagement.entity.LeaveType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
public class LeaveRequestDto {

    @NotNull(message = "Starting Date should not be Null")
    private LocalDate startDate;
    @NotNull(message = "End Date Should be Given")
    private LocalDate endDate;

   // @NotBlank(message = "Reason Should be given")
   // private String reason;



    @NotNull
    private LeaveType type;

    @NotNull
    private Long employeeId;

}

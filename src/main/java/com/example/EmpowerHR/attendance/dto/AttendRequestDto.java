package com.example.EmpowerHR.attendance.dto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class AttendRequestDto {

    @NotNull(message = "Employee Id cannot Be Null")
    @Positive(message = "Employee Id Should Positive")
    private Long employeeId;

}

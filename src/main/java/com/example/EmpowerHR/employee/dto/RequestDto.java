package com.example.EmpowerHR.employee.dto;

import com.example.EmpowerHR.employee.entity.EmployeeStatus;
import com.example.EmpowerHR.employee.entity.EmployeeType;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import java.math.BigDecimal;
import java.time.LocalDate;


@Setter
@Getter
public class RequestDto {

    @NotBlank(message = "Name Cannot Be Blanked")
    @Size(min = 3, max = 100)
    private String Name;
    @Email(message = "Email is not valid")
    @NotBlank(message = "Email Cannot be Empty")

    private String email;

    @NotBlank(message = "Phone Number Cannot Be Blanked")
    @Length(min = 10,max = 10)
    @Pattern(regexp = "^[0-9]{10}$",
            message = "Phone number must contain exactly 10 digits")
    private String phone_No;

    @NotBlank(message = "Designation Cannot be Blanked")
    private String designation;

    @NotNull(message = "Salary cannot be blanked")
    private BigDecimal salary;

    @NotNull
    private LocalDate dob;

    private int age;

    private EmployeeStatus status;

    private EmployeeType type;

    @NotNull
    @Positive
    private long departmentId;
}

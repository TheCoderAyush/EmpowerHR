package com.example.EmpowerHR.department.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Setter
@Getter
@NoArgsConstructor
public class DepartmentRequestDto {

    @NotNull
    String name;

    @NotNull
    int code;
}

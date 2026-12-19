package com.example.EmpowerHR.department.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Setter
@Getter
@NoArgsConstructor
public class DepartmentRequestDto {

    @NotBlank(message = "Name cannot Be Blanked")
            @Size(min = 3,max = 100)
    String name;

    @NotBlank(message = "Code Cannot Be Blanked")
    String code;
}

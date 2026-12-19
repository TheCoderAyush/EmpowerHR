package com.example.EmpowerHR.department.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;

@Setter
@Getter
@AllArgsConstructor
public class ValidationDto {

    private LocalDateTime dateTime;
    private   int statusCode;
    private   String pathName;
    private   String message;
    private   String errorName;
    private Map<String, String> fieldError;


}

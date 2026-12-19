package com.example.EmpowerHR.department.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
public class ErrorResponseDto {

  private   LocalDateTime dateTime;
  private   int statusCode;
  private   String pathName;
  private   String message;
  private   String errorName;



}

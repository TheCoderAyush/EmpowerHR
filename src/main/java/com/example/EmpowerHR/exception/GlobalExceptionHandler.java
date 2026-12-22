package com.example.EmpowerHR.exception;

import com.example.EmpowerHR.department.dto.ErrorResponseDto;
import com.example.EmpowerHR.department.dto.ValidationDto;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> genericExecption(HttpServletRequest request, Exception ex) {

        ErrorResponseDto responseDto = new ErrorResponseDto(
                LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                request.getRequestURI(),
                ex.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase()

        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(responseDto);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> resourceNotFoundResources(HttpServletRequest request, ResourceNotFoundException ex) {

        ErrorResponseDto res = new ErrorResponseDto(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                request.getRequestURI(),
                ex.getMessage(),
                HttpStatus.NOT_FOUND.getReasonPhrase()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(res);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationDto> methodArgumentNotValidException(HttpServletRequest request, MethodArgumentNotValidException e){

        Map<String, String > fieldError = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(error -> fieldError.put(error.getField(), error.getDefaultMessage()));
        ValidationDto dto = new ValidationDto(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                request.getRequestURI(),
                "Invalid Input",
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                fieldError
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(dto);
    }

    @ExceptionHandler(DuplicationException.class)
    public ResponseEntity<ErrorResponseDto> duplicationException(HttpServletRequest request, DuplicationException ex){

        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                LocalDateTime.now(),
                HttpStatus.CONFLICT.value(),
                request.getRequestURI(),
                ex.getMessage(),
                HttpStatus.CONFLICT.getReasonPhrase()
        );
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorResponseDto);
    }

    @ExceptionHandler(WrongDateFormat.class)
    public ResponseEntity<ErrorResponseDto> wrongDateFormat(HttpServletRequest request, WrongDateFormat e){
        ErrorResponseDto errorResponseDto = new ErrorResponseDto(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                request.getRequestURI(),
                "EndDate is Before Start date",
                HttpStatus.BAD_GATEWAY.getReasonPhrase()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponseDto);
    }
}






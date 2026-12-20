package com.example.EmpowerHR.department.service;

import com.example.EmpowerHR.department.dto.DepartmentRequestDto;
import com.example.EmpowerHR.department.dto.DepartmentResponseDto;
import com.example.EmpowerHR.department.entity.Department;
import com.example.EmpowerHR.department.exception.DuplicationException;
import com.example.EmpowerHR.department.exception.ResourceNotFoundException;
import com.example.EmpowerHR.department.repository.DepartmentRepository;
import com.example.EmpowerHR.employee.dto.ResponseDto;
import com.example.EmpowerHR.employee.entity.Employee;
import org.springframework.stereotype.Service;
import  java.util.*;

import java.time.LocalDateTime;


@Service
public class DepartmentServiceImpl implements DepartmentService {

    private DepartmentRepository departmentRepository;

    DepartmentServiceImpl(DepartmentRepository departmentRepository){
        this.departmentRepository=departmentRepository;
    }

    @Override
    public DepartmentResponseDto createDepartment(DepartmentRequestDto department){


        Department department1 = dtoToEntity(department);

        if (existsName(department1)) throw new  DuplicationException("Department with "+department1.getName()+ " already exists");

        departmentRepository.save(department1);

        return entityToDto(department1);
    }



    @Override
    public DepartmentResponseDto updateDepartment(DepartmentRequestDto requestDto,Long id){

        Department department = departmentRepository.findByIdAndActiveIsTrue(id).orElseThrow(()-> new ResourceNotFoundException("Department NOt Available"));

        if(existsName(department)) throw new DuplicationException("Department with this name already Exists");

       department.setName(requestDto.getName());
       department.setCode(requestDto.getCode());

       departmentRepository.save(department);

        return entityToDto(department);

    }

    @Override
    public List<DepartmentResponseDto> getAllDepartment(){

        List<Department> getAll = departmentRepository.findByActiveIsTrue().orElseThrow(()-> new ResourceNotFoundException("Department Not Available"));

        return getAll.stream().map(this::entityToDto).toList();
    }

    @Override
    public DepartmentResponseDto getADepartment(Long id){

       Department department = departmentRepository.findByIdAndActiveIsTrue(id).orElseThrow(()-> new ResourceNotFoundException("Department Not Available"));
        return entityToDto(department);
    }


    @Override
    public void deleteDepartment(Long id){

        Department department = departmentRepository.findByIdAndActiveIsTrue(id).orElseThrow(()-> new ResourceNotFoundException("Department NOt Available"));
        department.setActive(false);

        departmentRepository.save(department);

    }


    public Department dtoToEntity(DepartmentRequestDto requestDto){
        Department department = new Department();

        department.setName(requestDto.getName());
        department.setCode(requestDto.getCode());
        department.setCreatedAt(LocalDateTime.now());
        department.setActive(true);

        return department;


    }

    public DepartmentResponseDto entityToDto(Department department){
        DepartmentResponseDto departmentResponseDto= new DepartmentResponseDto();

        departmentResponseDto.setName(department.getName());
        departmentResponseDto.setCode(department.getCode());
        departmentResponseDto.setId(department.getId());
         return departmentResponseDto;
    }

    public boolean existsName(Department department){
      return   departmentRepository.existsByName(department.getName());
    }



}

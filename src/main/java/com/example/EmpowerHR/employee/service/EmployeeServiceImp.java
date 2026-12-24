package com.example.EmpowerHR.employee.service;

import com.example.EmpowerHR.department.entity.Department;
import com.example.EmpowerHR.exception.DuplicationException;
import com.example.EmpowerHR.exception.ResourceNotFoundException;
import com.example.EmpowerHR.department.repository.DepartmentRepository;
import com.example.EmpowerHR.employee.dto.RequestDto;
import com.example.EmpowerHR.employee.dto.ResponseDto;
import com.example.EmpowerHR.employee.dto.UpdateRequestDto;
import com.example.EmpowerHR.employee.entity.Employee;
import com.example.EmpowerHR.employee.entity.EmployeeStatus;
import com.example.EmpowerHR.employee.repository.EmployeeRepository;
import com.example.EmpowerHR.leaveManagement.service.LeaveBalanceMaintainance;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service

public class EmployeeServiceImp implements EmployeeService{

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final LeaveBalanceMaintainance maintainance;

    EmployeeServiceImp(EmployeeRepository employeeRepository,DepartmentRepository departmentRepository,LeaveBalanceMaintainance maintainance){
        this.employeeRepository=employeeRepository;
        this.departmentRepository=departmentRepository;
        this.maintainance=maintainance;
    }

    @Override
    public ResponseDto createEmployee(RequestDto requestDto){



        Employee employee = dtoToEntity(requestDto);

        if (existsEmail(employee)) throw  new DuplicationException("Employee with this email Already Exists");
    //    if (existsPhoneNo(employee)) throw new DuplicationException("Employee with this PHone Number Already Exists");

        employeeRepository.save(employee);
        maintainance.initializeLeaves(employee);

        return entityToDto(employee);
    }
    @Override
    public ResponseDto getAEmployee(Long id){
        Employee employee = employeeRepository.findByIdAndStatusNot(id,EmployeeStatus.TERMINATED).orElseThrow(()-> new ResourceNotFoundException("Employee Not Found"));

        return entityToDto(employee);
    }

    @Override
    public List<ResponseDto> getAllEmployee(){
        List<Employee> getAll = employeeRepository.findByStatusNot(EmployeeStatus.TERMINATED).orElseThrow(()-> new ResourceNotFoundException("Not Found"));

        return getAll.stream().map(this::entityToDto).toList();
    }

    @Override
    public ResponseDto updateEmployee(UpdateRequestDto requestDto, Long id){

        Department department = departmentRepository.findByIdAndActiveIsTrue(id).orElseThrow(()-> new ResourceNotFoundException("Department NOt Found"));
        Employee e = employeeRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Employee Not Found"));


     //   if (existsPhoneNo(e)) throw  new DuplicationException("Employee With this Email Already Exists");
        e.setAge(requestDto.getAge());
        e.setName(requestDto.getName());
        e.setEmail(requestDto.getEmail());
        if (existsEmail(e)) throw new DuplicationException("User With This Email Already Exists");
        e.setDesignation(requestDto.getDesignation());
        e.setSalary(requestDto.getSalary());
        e.setStatus(requestDto.getStatus());
        e.setPhone_No(requestDto.getPhone_No());
        e.setDepartment(department);
        e.setType(requestDto.getType());

        employeeRepository.save(e);

        return entityToDto(e);

    }
        @Override
        public List<ResponseDto> getAllEmployeess(Long id){
        Department departments = departmentRepository.findByIdAndActiveIsTrue(id).orElseThrow(()-> new ResourceNotFoundException("Department Not Available"));
        List<Employee> employees = departments.getEmployee();
        return employees.stream().map(this::entityToDto).toList();
    }


    @Override
    public String deleteEmployee(Long id){
        Employee e = employeeRepository.findByIdAndStatusNot(id,EmployeeStatus.TERMINATED).orElseThrow(()-> new ResourceNotFoundException("Employee Not Found"));

        e.setStatus(EmployeeStatus.TERMINATED);

        employeeRepository.save(e);

        return "Employee Deleted";
    }


    public Employee dtoToEntity(RequestDto requestDto){

        Department department = departmentRepository.findByIdAndActiveIsTrue(requestDto.getDepartmentId()).orElseThrow(()-> new ResourceNotFoundException("Department NOt Found"));
        Employee employee = new Employee();

        employee.setName(requestDto.getName());
        employee.setDob(requestDto.getDob());
        employee.setDesignation(requestDto.getDesignation());
        employee.setJoiningDate(LocalDate.now());
        employee.setEmail(requestDto.getEmail());
        employee.setType(requestDto.getType());
        employee.setSalary(requestDto.getSalary());
        employee.setStatus(EmployeeStatus.ACTIVE);
        employee.setPhone_No(requestDto.getPhone_No());
        employee.setAge(requestDto.getAge());
        employee.setDepartment(department);

        return employee;
    }

    public ResponseDto entityToDto(Employee employee){
        ResponseDto responseDto = new ResponseDto();

        responseDto.setId(employee.getId());
        responseDto.setDesignation(employee.getDesignation());
        responseDto.setDob(employee.getDob());
        responseDto.setName(employee.getName());
        responseDto.setEmail(employee.getEmail());
        responseDto.setDepartmentId(employee.getDepartment().getId());
        responseDto.setPhone_No(employee.getPhone_No());
        responseDto.setStatus(employee.getStatus());
        responseDto.setSalary(employee.getSalary());
        responseDto.setJoiningDate(employee.getJoiningDate());
        responseDto.setAge(employee.getAge());
        responseDto.setType(employee.getType());
        responseDto.setDepartmentName(employee.getDepartment().getName());

        return responseDto;
    }

    public boolean existsEmail(Employee employee){
        return employeeRepository.existsByEmail(employee.getEmail());
    }

   // public boolean existsPhoneNo(Employee employee){ return  employeeRepository.existsByPhone_no(employee.getPhone_No());}


}

package com.example.EmpowerHR.department.repository;

import com.example.EmpowerHR.department.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department,Long> {

    public List<Department> findByActiveIsTrue();

    public Department findByIdAndActiveIsFalse(Long id);

    public Department findByIdAndActiveIsTrue(Long id);

    public boolean existsByName(String name);
}

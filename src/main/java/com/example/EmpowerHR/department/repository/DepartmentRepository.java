package com.example.EmpowerHR.department.repository;

import com.example.EmpowerHR.department.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DepartmentRepository extends JpaRepository<Department,Long> {

     Optional<List<Department>> findByActiveIsTrue();

    public Department findByIdAndActiveIsFalse(Long id);

    public Optional<Department> findByIdAndActiveIsTrue(Long id);

    public boolean existsByName(String name);
}

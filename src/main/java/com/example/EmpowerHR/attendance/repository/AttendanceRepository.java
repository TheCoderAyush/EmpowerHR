package com.example.EmpowerHR.attendance.repository;

import com.example.EmpowerHR.attendance.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance,Long> {

    boolean existsByEmployeeIdAndLocalDate(Long id,LocalDate date);

   Optional<Attendance> findByEmployeeIdAndLocalDate(Long id,LocalDate date);

   List<Attendance> findByEmployeeId(Long id);

   void deleteByEmployeeId(Long id);


}

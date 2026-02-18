package com.hrms.repository;

import com.hrms.entity.EmployeeLetter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeLetterRepository
        extends JpaRepository<EmployeeLetter, Long> {

    List<EmployeeLetter> findByEmployeeId(Long employeeId);
}

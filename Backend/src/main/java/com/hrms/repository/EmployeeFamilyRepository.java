package com.hrms.repository;

import com.hrms.entity.EmployeeFamily;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeFamilyRepository extends JpaRepository<EmployeeFamily, Long> {

    List<EmployeeFamily> findByEmployeeId(Long employeeId);
}

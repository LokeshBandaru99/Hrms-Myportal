package com.hrms.repository;

import com.hrms.entity.EmployeeAddress;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmployeeAddressRepository
        extends JpaRepository<EmployeeAddress, Long> {

    List<EmployeeAddress> findByEmployeeId(Long employeeId);
}

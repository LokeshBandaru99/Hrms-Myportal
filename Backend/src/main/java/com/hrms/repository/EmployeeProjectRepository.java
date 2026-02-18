package com.hrms.repository;

import com.hrms.entity.EmployeeProject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeProjectRepository extends JpaRepository<EmployeeProject, Long> {

    @Query("SELECT DISTINCT p FROM EmployeeProject p " +
           "JOIN FETCH p.employee e " +
           "LEFT JOIN FETCH e.manager " +
           "LEFT JOIN FETCH p.teamMembers " +
           "WHERE e.id = :employeeId")
    List<EmployeeProject> findByEmployeeIdWithTeam(@Param("employeeId") Long employeeId);
}

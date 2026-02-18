package com.hrms.service;

import com.hrms.dto.ProjectResponse;
import com.hrms.dto.TeamMemberResponse;
import com.hrms.entity.Employee;
import com.hrms.entity.EmployeeProject;
import com.hrms.repository.EmployeeProjectRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class EmployeeProjectService {

    private final EmployeeProjectRepository projectRepository;

    public EmployeeProjectService(EmployeeProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public List<ProjectResponse> getProjectsByEmployeeId(Long employeeId) {
        List<EmployeeProject> projects = projectRepository.findByEmployeeIdWithTeam(employeeId);

        return projects.stream().map(p -> {
            ProjectResponse dto = new ProjectResponse();
            dto.setId(p.getId());
            dto.setProjectName(p.getProjectName());
            dto.setProjectCode(p.getProjectCode());
            dto.setRoleName(p.getRoleName());
            dto.setDescription(p.getDescription()); 
            dto.setTechStack(p.getTechStack());
            dto.setStartDate(p.getStartDate());
            dto.setEndDate(p.getEndDate());

            Employee manager = p.getEmployee().getManager();
            if (manager != null) {
                dto.setManagerFirstName(manager.getFirstName());
                dto.setManagerLastName(manager.getLastName());
            }

            if (p.getTeamMembers() != null) {
                dto.setTeamMembers(
                        p.getTeamMembers().stream()
                                .map(tm -> new TeamMemberResponse(
                                        tm.getId(), 
                                        tm.getFirstName(),
                                        tm.getLastName()))
                                .collect(Collectors.toList())
                );
            }

            return dto;
        }).collect(Collectors.toList());
    }
}

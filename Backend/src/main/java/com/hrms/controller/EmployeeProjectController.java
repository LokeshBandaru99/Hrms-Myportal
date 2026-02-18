package com.hrms.controller;

import com.hrms.dto.ProjectResponse;
import com.hrms.service.EmployeeProjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class EmployeeProjectController {

    private final EmployeeProjectService projectService;

    public EmployeeProjectController(EmployeeProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping("/employee/{employeeId}")
    public List<ProjectResponse> getProjects(@PathVariable Long employeeId) {
        return projectService.getProjectsByEmployeeId(employeeId);
    }
}

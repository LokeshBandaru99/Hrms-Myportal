package com.hrms.controller;

import com.hrms.dto.EmployeeProfileResponse;
import com.hrms.dto.ProjectResponse;
import com.hrms.service.EmployeeProfileService;
import com.hrms.service.EmployeeProjectService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "*")
public class EmployeeProfileController {

    private final EmployeeProfileService profileService;
    private final EmployeeProjectService projectService;

    public EmployeeProfileController(EmployeeProfileService profileService,
                                     EmployeeProjectService projectService) {
        this.profileService = profileService;
        this.projectService = projectService;
    }

    @GetMapping("/{id}")
    public EmployeeProfileResponse getProfile(@PathVariable Long id) {
        return profileService.getFullProfile(id);
    }

    @GetMapping("/{id}/projects")
    public List<ProjectResponse> getProjects(@PathVariable Long id) {
        return projectService.getProjectsByEmployeeId(id);
    }
}

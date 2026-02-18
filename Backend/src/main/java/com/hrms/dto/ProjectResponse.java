package com.hrms.dto;

import java.time.LocalDate;
import java.util.List;

public class ProjectResponse {

    private Long id;
    private String projectCode;
    private String projectName;
    private String roleName;
    private String description;
    private String techStack;

    private String managerFirstName;
    private String managerLastName;

    private String managerName;

    private List<TeamMemberResponse> teamMembers;

    private LocalDate startDate;
    private LocalDate endDate;


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getProjectCode() { return projectCode; }
    public void setProjectCode(String projectCode) { this.projectCode = projectCode; }

    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }

    public String getRoleName() { return roleName; }
    public void setRoleName(String roleName) { this.roleName = roleName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTechStack() { return techStack; }
    public void setTechStack(String techStack) { this.techStack = techStack; }

    public String getManagerFirstName() { return managerFirstName; }
    public void setManagerFirstName(String managerFirstName) {
        this.managerFirstName = managerFirstName;
        buildManagerName();
    }

    public String getManagerLastName() { return managerLastName; }
    public void setManagerLastName(String managerLastName) {
        this.managerLastName = managerLastName;
        buildManagerName();
    }

    public String getManagerName() { return managerName; }

    private void buildManagerName() {
        if (managerFirstName != null) {
            this.managerName =
                managerFirstName +
                (managerLastName != null ? " " + managerLastName : "");
        }
    }

    public List<TeamMemberResponse> getTeamMembers() { return teamMembers; }
    public void setTeamMembers(List<TeamMemberResponse> teamMembers) {
        this.teamMembers = teamMembers;
    }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
	public void setStartDate(String startDate2) {
		// TODO Auto-generated method stub
		
	}
	public void setEndDate(String endDate2) {
		// TODO Auto-generated method stub
		
	}
}

package com.hrms.dto;

import java.util.List;
import com.hrms.entity.*;

public class EmployeeProfileResponse {
    private EmployeeResponse employee;
    private ManagerResponse manager;
    private List<EmployeeAddress> address;
    private List<ProjectResponse> projects;
    private List<EmployeeFamily> family;
    private List<EmployeeDocument> documents;
    private List<EmployeeLetter> letters;

    public EmployeeResponse getEmployee() { return employee; }
    public void setEmployee(EmployeeResponse employee) { this.employee = employee; }
    public ManagerResponse getManager() { return manager; }
    public void setManager(ManagerResponse manager) { this.manager = manager; }
    public List<EmployeeAddress> getAddress() { return address; }
    public void setAddress(List<EmployeeAddress> address) { this.address = address; }
    public List<ProjectResponse> getProjects() { return projects; }
    public void setProjects(List<ProjectResponse> projects) { this.projects = projects; }
    public List<EmployeeFamily> getFamily() { return family; }
    public void setFamily(List<EmployeeFamily> family) { this.family = family; }
    public List<EmployeeDocument> getDocuments() { return documents; }
    public void setDocuments(List<EmployeeDocument> documents) { this.documents = documents; }
    public List<EmployeeLetter> getLetters() { return letters; }
    public void setLetters(List<EmployeeLetter> letters) { this.letters = letters; }
}

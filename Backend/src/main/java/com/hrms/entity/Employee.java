package com.hrms.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "employees")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "employee_code")
    private String employeeCode;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    private String email;
    private String phone;
    private String department;
    private String designation;
    private String location;

    @Column(name = "date_of_join")
    private LocalDate dateOfJoin;

    private LocalDate dob;
    private String gender;

    @Column(name = "blood_group")
    private String bloodGroup;

    @Column(name = "marital_status")
    private String maritalStatus;

    @Column(name = "profile_image")
    private String profileImage;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id")
    @JsonIgnore
    private Employee manager;

    @OneToMany(mappedBy = "manager")
    @JsonIgnore
    private List<Employee> subordinates;

    @OneToMany(mappedBy = "employee")
    @JsonIgnore
    private List<EmployeeProject> projects;

    @OneToMany(mappedBy = "employee")
    @JsonIgnore
    private List<ProjectTeamMember> projectMemberships;

    public Long getId() { return id; }
    public String getEmployeeCode() { return employeeCode; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getDepartment() { return department; }
    public String getDesignation() { return designation; }
    public String getLocation() { return location; }
    public LocalDate getDateOfJoin() { return dateOfJoin; }
    public LocalDate getDob() { return dob; }
    public String getGender() { return gender; }
    public String getBloodGroup() { return bloodGroup; }
    public String getMaritalStatus() { return maritalStatus; }
    public Employee getManager() { return manager; }
    public List<EmployeeProject> getProjects() { return projects; }
    public List<ProjectTeamMember> getProjectMemberships() { return projectMemberships; }
    public String getProfileImage() { return profileImage; }

    public void setId(Long id) { this.id = id; }
    public void setEmployeeCode(String employeeCode) { this.employeeCode = employeeCode; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setDepartment(String department) { this.department = department; }
    public void setDesignation(String designation) { this.designation = designation; }
    public void setLocation(String location) { this.location = location; }
    public void setDateOfJoin(LocalDate dateOfJoin) { this.dateOfJoin = dateOfJoin; }
    public void setDob(LocalDate dob) { this.dob = dob; }
    public void setGender(String gender) { this.gender = gender; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }
    public void setMaritalStatus(String maritalStatus) { this.maritalStatus = maritalStatus; }
    public void setManager(Employee manager) { this.manager = manager; }
    public void setProjects(List<EmployeeProject> projects) { this.projects = projects; }
    public void setProjectMemberships(List<ProjectTeamMember> projectMemberships) { this.projectMemberships = projectMemberships; }
    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }
}

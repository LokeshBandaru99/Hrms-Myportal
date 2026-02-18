package com.hrms.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "employee_family")
public class EmployeeFamily {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long employeeId;
    private String name;
    private String relation;
    private String phone;

    public EmployeeFamily() {}

    public Long getId() { return id; }
    public Long getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public String getRelation() { return relation; }
    public String getPhone() { return phone; }

    public void setId(Long id) { this.id = id; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
    public void setName(String name) { this.name = name; }
    public void setRelation(String relation) { this.relation = relation; }
    public void setPhone(String phone) { this.phone = phone; }
}

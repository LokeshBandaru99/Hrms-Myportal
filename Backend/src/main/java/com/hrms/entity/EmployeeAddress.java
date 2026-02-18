package com.hrms.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "employee_address")
public class EmployeeAddress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "employee_id")
    private Long employeeId;

    private String addressLine;
    private String city;
    private String state;
    private String country;
    private String zipcode;

    // getters & setters
    public Long getId() { return id; }
    public Long getEmployeeId() { return employeeId; }
    public String getAddressLine() { return addressLine; }
    public String getCity() { return city; }
    public String getState() { return state; }
    public String getCountry() { return country; }
    public String getZipcode() { return zipcode; }

    public void setId(Long id) { this.id = id; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
    public void setAddressLine(String addressLine) { this.addressLine = addressLine; }
    public void setCity(String city) { this.city = city; }
    public void setState(String state) { this.state = state; }
    public void setCountry(String country) { this.country = country; }
    public void setZipcode(String zipcode) { this.zipcode = zipcode; }
}

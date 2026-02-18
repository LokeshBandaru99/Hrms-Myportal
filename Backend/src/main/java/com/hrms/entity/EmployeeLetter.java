package com.hrms.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "employee_letters")
public class EmployeeLetter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "employee_id")
    private Long employeeId;

    @Column(name = "letter_name")
    private String letterName;

    @Column(name = "issued_date")
    private LocalDate issuedDate;

    @Column(name = "file_url")
    private String fileUrl;


    public Long getId() {
        return id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public String getLetterName() {
        return letterName;
    }

    public LocalDate getIssuedDate() {
        return issuedDate;
    }

    public String getFileUrl() {
        return fileUrl;
    }


    public void setId(Long id) {
        this.id = id;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public void setLetterName(String letterName) {
        this.letterName = letterName;
    }

    public void setIssuedDate(LocalDate issuedDate) {
        this.issuedDate = issuedDate;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }
}
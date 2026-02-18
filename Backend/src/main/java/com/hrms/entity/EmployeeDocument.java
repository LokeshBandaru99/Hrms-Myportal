package com.hrms.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "employee_documents")
public class EmployeeDocument {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long employeeId;
    private String documentName;
    private String fileType;
    private String fileSize;
    private String fileUrl;

    public EmployeeDocument() {}

    public Long getId() { return id; }
    public Long getEmployeeId() { return employeeId; }
    public String getDocumentName() { return documentName; }
    public String getFileType() { return fileType; }
    public String getFileSize() { return fileSize; }
    public String getFileUrl() { return fileUrl; }

    public void setId(Long id) { this.id = id; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }
    public void setDocumentName(String documentName) { this.documentName = documentName; }
    public void setFileType(String fileType) { this.fileType = fileType; }
    public void setFileSize(String fileSize) { this.fileSize = fileSize; }
    public void setFileUrl(String fileUrl) { this.fileUrl = fileUrl; }
}

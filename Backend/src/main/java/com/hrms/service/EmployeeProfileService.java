package com.hrms.service;

import com.hrms.dto.*;
import com.hrms.entity.*;
import com.hrms.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class EmployeeProfileService {

    private static final String BASE_URL = "http://localhost:8080";

    private final EmployeeRepository employeeRepository;
    private final EmployeeProjectRepository projectRepository;
    private final EmployeeFamilyRepository familyRepository;
    private final EmployeeDocumentRepository documentRepository;
    private final EmployeeLetterRepository letterRepository;
    private final EmployeeAddressRepository addressRepository;

    public EmployeeProfileService(EmployeeRepository employeeRepository,
                                  EmployeeProjectRepository projectRepository,
                                  EmployeeFamilyRepository familyRepository,
                                  EmployeeDocumentRepository documentRepository,
                                  EmployeeLetterRepository letterRepository,
                                  EmployeeAddressRepository addressRepository) {
        this.employeeRepository = employeeRepository;
        this.projectRepository = projectRepository;
        this.familyRepository = familyRepository;
        this.documentRepository = documentRepository;
        this.letterRepository = letterRepository;
        this.addressRepository = addressRepository;
    }

    public EmployeeProfileResponse getFullProfile(Long employeeId) {

        Employee emp = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        EmployeeProfileResponse response = new EmployeeProfileResponse();


        EmployeeResponse empDto = new EmployeeResponse();
        empDto.setId(emp.getId());
        empDto.setEmployeeCode(emp.getEmployeeCode());
        empDto.setFirstName(emp.getFirstName());
        empDto.setLastName(emp.getLastName());
        empDto.setEmail(emp.getEmail());
        empDto.setPhone(emp.getPhone());
        empDto.setDepartment(emp.getDepartment());
        empDto.setDesignation(emp.getDesignation());
        empDto.setLocation(emp.getLocation());
        empDto.setDateOfJoin(emp.getDateOfJoin());
        empDto.setDob(emp.getDob());
        empDto.setGender(emp.getGender());
        empDto.setBloodGroup(emp.getBloodGroup());
        empDto.setMaritalStatus(emp.getMaritalStatus());
        if (emp.getProfileImage() != null && !emp.getProfileImage().isBlank()) {
            empDto.setProfileImage(BASE_URL + emp.getProfileImage());
        }

        response.setEmployee(empDto);

        Employee manager = emp.getManager();
        if (manager != null) {
            ManagerResponse mr = new ManagerResponse();
            mr.setId(manager.getId());
            mr.setName(
                    (manager.getFirstName() != null ? manager.getFirstName() : "") + " " +
                    (manager.getLastName() != null ? manager.getLastName() : "")
            );
            mr.setEmail(manager.getEmail());
            mr.setPhone(manager.getPhone());
            mr.setRole(manager.getDesignation());
            mr.setDepartment(manager.getDepartment());
            mr.setLocation(manager.getLocation());
            mr.setDateOfJoin(manager.getDateOfJoin());
            response.setManager(mr);
        }


        response.setAddress(addressRepository.findByEmployeeId(employeeId));


        List<ProjectResponse> projects =
                projectRepository.findByEmployeeIdWithTeam(employeeId)
                        .stream()
                        .map(p -> {
                            ProjectResponse pr = new ProjectResponse();
                            pr.setId(p.getId());
                            pr.setProjectCode(p.getProjectCode());
                            pr.setProjectName(p.getProjectName());
                            pr.setRoleName(p.getRoleName());
                            pr.setDescription(p.getDescription());
                            pr.setTechStack(p.getTechStack());
                            pr.setStartDate(p.getStartDate());
                            pr.setEndDate(p.getEndDate());

                            Employee projectManager = p.getEmployee().getManager();
                            if (projectManager != null) {
                                pr.setManagerFirstName(projectManager.getFirstName());
                                pr.setManagerLastName(projectManager.getLastName());
                            }

                            if (p.getTeamMembers() != null) {
                                pr.setTeamMembers(
                                        p.getTeamMembers()
                                                .stream()
                                                .map(tm -> new TeamMemberResponse(
                                                        tm.getId(),
                                                        tm.getFirstName(),
                                                        tm.getLastName()
                                                ))
                                                .collect(Collectors.toList())
                                );
                            }
                            return pr;
                        })
                        .collect(Collectors.toList());

        response.setProjects(projects);


        response.setFamily(familyRepository.findByEmployeeId(employeeId));


        response.setDocuments(documentRepository.findByEmployeeId(employeeId));


        response.setLetters(letterRepository.findByEmployeeId(employeeId));

        return response;
    }
}

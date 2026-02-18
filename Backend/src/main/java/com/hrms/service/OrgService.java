package com.hrms.service;

import com.hrms.dto.OrgNodeResponse;
import com.hrms.entity.Employee;
import com.hrms.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrgService {

    private final EmployeeRepository employeeRepository;

    public OrgService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public OrgNodeResponse buildOrgTree(Long employeeId) {

        Employee root = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return buildNode(root);
    }

    public OrgNodeResponse buildCeoTree() {

        Employee ceo = employeeRepository.findByManagerIsNull()
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("CEO not found"));

        return buildNode(ceo);
    }

    private OrgNodeResponse buildNode(Employee employee) {

        OrgNodeResponse node = new OrgNodeResponse(
                employee.getId(),
                employee.getFirstName() + " " +
                        (employee.getLastName() != null ? employee.getLastName() : ""),
                employee.getDesignation()
        );

        List<Employee> subs =
                employeeRepository.findByManager_Id(employee.getId());

        for (Employee e : subs) {
            node.getChildren().add(buildNode(e));
        }

        return node;
    }
}

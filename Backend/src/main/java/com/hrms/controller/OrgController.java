package com.hrms.controller;

import com.hrms.dto.OrgNodeResponse;
import com.hrms.service.OrgService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/org")
@CrossOrigin(origins = "*")
public class OrgController {

    private final OrgService orgService;

    public OrgController(OrgService orgService) {
        this.orgService = orgService;
    }

    @GetMapping("/{employeeId}")
    public OrgNodeResponse getOrgTree(@PathVariable Long employeeId) {
        return orgService.buildOrgTree(employeeId);
    }

    @GetMapping("/ceo")
    public OrgNodeResponse getCeoTree() {
        return orgService.buildCeoTree();
    }
}

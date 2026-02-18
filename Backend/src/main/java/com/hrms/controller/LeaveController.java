package com.hrms.controller;

import com.hrms.entity.*;
import com.hrms.service.LeaveService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees/{employeeId}/leaves")
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @GetMapping("/balances")
    public List<LeaveBalance> getBalances(@PathVariable Long employeeId) {
        return leaveService.getLeaveBalances(employeeId);
    }

    @GetMapping("/history")
    public List<LeaveRequest> getHistory(@PathVariable Long employeeId) {
        return leaveService.getLeaveRequests(employeeId);
    }

    @GetMapping("/holidays")
    public List<Holiday> getHolidays() {
        return leaveService.getHolidays();
    }

    @GetMapping("/total")
    public Float getYearlyTotal(@PathVariable Long employeeId, @RequestParam Integer year) {
        return leaveService.getYearlyTotal(employeeId, year);
    }
}

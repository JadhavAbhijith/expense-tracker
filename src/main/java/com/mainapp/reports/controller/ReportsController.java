package com.mainapp.reports.controller;

import com.mainapp.reports.dto.ReportsResponse;
import com.mainapp.reports.service.ReportsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin("*")
public class ReportsController {

    private final ReportsService reportsService;

    public ReportsController(ReportsService reportsService) {
        this.reportsService = reportsService;
    }

    @GetMapping
    public ReportsResponse getReports(@RequestParam Long userId) {
        return reportsService.generateReports(userId);
    }
}

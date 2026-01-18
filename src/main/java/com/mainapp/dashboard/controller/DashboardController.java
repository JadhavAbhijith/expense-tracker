package com.mainapp.dashboard.controller;

import com.mainapp.dashboard.dto.*;
import com.mainapp.dashboard.service.DashboardService;
import com.mainapp.transaction.entity.Transaction;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.io.PrintWriter;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin("*")
public class DashboardController {

    private final DashboardService dashboardService;

    public DashboardController(DashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    // 📊 Dashboard summary
    @GetMapping
    public DashboardResponse dashboard(@RequestParam Long userId) {
        return dashboardService.getDashboard(userId);
    }

    // ➕ Add transaction
    @PostMapping("/transaction")
    public Transaction addTransaction(
            @RequestParam Long userId,
            @RequestBody AddTransactionRequest request) {

        return dashboardService.addTransaction(userId, request);
    }

    // ❌ Soft delete transaction
    @DeleteMapping("/transaction/{id}")
    public void deleteTransaction(
            @RequestParam Long userId,
            @PathVariable Long id) {

        dashboardService.softDeleteTransaction(userId, id);
    }

    // 📄 Paginated transactions
    @GetMapping("/transactions")
    public Page<Transaction> transactions(
            @RequestParam Long userId,
            @RequestParam int page,
            @RequestParam int size) {

        return dashboardService.getTransactions(userId, page, size);
    }

    // 🧾 Export CSV
    @GetMapping("/export")
    public void exportCsv(
            @RequestParam Long userId,
            HttpServletResponse response) throws Exception {

        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=dashboard.csv");

        PrintWriter writer = response.getWriter();
        dashboardService.exportCsv(userId, writer);
        writer.flush();
    }
}

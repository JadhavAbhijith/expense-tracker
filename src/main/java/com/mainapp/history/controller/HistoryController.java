package com.mainapp.history.controller;

import com.mainapp.history.dto.*;
import com.mainapp.history.service.*;

import org.springframework.web.bind.annotation.*;
import java.io.PrintWriter;
import java.util.List;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/history")
@CrossOrigin("*")
public class HistoryController {

    private final HistoryService historyService;
    private final WeeklyTrendService weeklyTrendService;
    private final CsvExportService csvExportService;
    private final OfflineSyncService offlineSyncService;

    public HistoryController(
            HistoryService historyService,
            WeeklyTrendService weeklyTrendService,
            CsvExportService csvExportService,
            OfflineSyncService offlineSyncService) {

        this.historyService = historyService;
        this.weeklyTrendService = weeklyTrendService;
        this.csvExportService = csvExportService;
        this.offlineSyncService = offlineSyncService;
    }

    // 📅 Monthly + cursor-based history
    @GetMapping
    public CursorPageResponse<TransactionResponseDTO> history(
            @RequestParam Long userId,
            @RequestParam(required = false) Long cursor,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam int month,
            @RequestParam int year,
            @RequestParam(required = false) String search) {

        return historyService.getHistory(userId, cursor, size, month, year, search);
    }

    // 📈 Weekly time-series
    @GetMapping("/weekly-trend")
    public List<WeeklyTrendDTO> weeklyTrend(@RequestParam Long userId) {
        return weeklyTrendService.getWeeklyTrend(userId);
    }

    // 📊 Category breakdown
    @GetMapping("/categories")
    public List<CategorySummaryDTO> categorySummary(@RequestParam Long userId) {
        return historyService.getCategorySummary(userId);
    }

    // 🧾 CSV export
    @GetMapping("/export")
    public void exportCsv(@RequestParam Long userId, HttpServletResponse response) throws Exception {

        response.setContentType("text/csv");
        response.setHeader("Content-Disposition", "attachment; filename=history.csv");

        PrintWriter writer = response.getWriter();
        csvExportService.export(userId, writer);
        writer.flush();
    }

    // 📱 Offline-first sync
    @PostMapping("/sync")
    public void sync(@RequestBody OfflineSyncRequest request) {
        offlineSyncService.sync(request);
    }
}

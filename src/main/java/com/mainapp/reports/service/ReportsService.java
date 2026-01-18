package com.mainapp.reports.service;

import com.mainapp.reports.dto.*;
import com.mainapp.reports.repository.ReportsRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReportsService {

    private final ReportsRepository repo;
    private final ForecastService forecastService;
    private final AiSummaryService aiSummaryService;

    public ReportsService(
            ReportsRepository repo,
            ForecastService forecastService,
            AiSummaryService aiSummaryService) {

        this.repo = repo;
        this.forecastService = forecastService;
        this.aiSummaryService = aiSummaryService;
    }

    public ReportsResponse generateReports(Long userId) {

        ReportsResponse res = new ReportsResponse();

        // 🤖 AI Summary
        res.setAiSummary(aiSummaryService.generateSummary(userId));

        // 🟠 Category spending
        res.setCategorySpending(
                repo.categorySpending(userId)
                        .stream()
                        .map(r -> new CategorySpendingDTO(
                                (String) r[0],
                                (Double) r[1]))
                        .toList()
        );

        // 📈 Balance forecast (next 7 days)
        res.setForecast(
                forecastService.forecastBalance(userId)
        );

        // 📊 Spending habits (month over month)
        res.setSpendingHabits(
                repo.spendingHabits(
                        userId,
                        LocalDate.now().minusMonths(1),
                        LocalDate.now())
        );

        return res;
    }
}

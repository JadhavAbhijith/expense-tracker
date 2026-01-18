package com.mainapp.reports.service;

import com.mainapp.reports.dto.ForecastPointDTO;
import com.mainapp.reports.repository.ReportsRepository;
import com.mainapp.transaction.entity.Transaction;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class ForecastService {

    private final ReportsRepository reportsRepository;

    public ForecastService(ReportsRepository reportsRepository) {
        this.reportsRepository = reportsRepository;
    }

    /**
     * Simple balance forecast:
     * - Calculates average daily expense
     * - Projects next 7 days
     */
    public List<ForecastPointDTO> forecastBalance(Long userId) {

        List<Transaction> transactions =
                reportsRepository.findAll().stream()
                        .filter(t ->
                                t.getUser().getId().equals(userId) &&
                                !t.isDeleted() &&
                                !t.isIncome())
                        .toList();

        double totalSpent = transactions.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();

        double avgDailySpend =
                transactions.isEmpty() ? 0 : totalSpent / 30;

        double currentBalance =
                reportsRepository.findAll().stream()
                        .filter(t ->
                                t.getUser().getId().equals(userId) &&
                                !t.isDeleted())
                        .mapToDouble(t ->
                                t.isIncome() ? t.getAmount() : -t.getAmount())
                        .sum();

        List<ForecastPointDTO> forecast = new ArrayList<>();
        double balance = currentBalance;

        for (int i = 1; i <= 7; i++) {
            balance -= avgDailySpend;
            forecast.add(
                    new ForecastPointDTO(
                            LocalDate.now().plusDays(i),
                            balance
                    )
            );
        }

        return forecast;
    }
}

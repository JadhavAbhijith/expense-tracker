package com.mainapp.history.service;

import com.mainapp.history.dto.WeeklyTrendDTO;
import com.mainapp.history.repository.HistoryRepository;
import com.mainapp.transaction.entity.Transaction;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class WeeklyTrendService {

    private final HistoryRepository repo;

    public WeeklyTrendService(HistoryRepository repo) {
        this.repo = repo;
    }

    public List<WeeklyTrendDTO> getWeeklyTrend(Long userId) {

        LocalDate start = LocalDate.now().minusDays(6);

        List<Transaction> txs =
                repo.findAllForExport(userId);

        Map<LocalDate, Double> grouped =
                txs.stream()
                        .filter(t -> !t.isDeleted())
                        .filter(t -> t.getCreatedAt()
                                .toLocalDate()
                                .isAfter(start.minusDays(1)))
                        .collect(Collectors.groupingBy(
                                t -> t.getCreatedAt().toLocalDate(),
                                Collectors.summingDouble(Transaction::getAmount)
                        ));

        return grouped.entrySet()
                .stream()
                .map(e -> new WeeklyTrendDTO(e.getKey(), e.getValue()))
                .toList();
    }
}

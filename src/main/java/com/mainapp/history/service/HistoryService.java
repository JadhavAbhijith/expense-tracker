package com.mainapp.history.service;

import com.mainapp.history.dto.*;
import com.mainapp.history.repository.HistoryRepository;
import com.mainapp.transaction.entity.Transaction;

import org.springframework.stereotype.Service;

import java.time.*;
import java.util.List;

@Service
public class HistoryService {

    private final HistoryRepository repo;

    public HistoryService(HistoryRepository repo) {
        this.repo = repo;
    }

    // 📜 Cursor-based history
    public CursorPageResponse<TransactionResponseDTO> getHistory(
            Long userId,
            Long cursor,
            int size,   // kept for API consistency
            int month,
            int year,
            String search) {

        LocalDateTime start =
                LocalDate.of(year, month, 1).atStartOfDay();

        LocalDateTime end =
                start.plusMonths(1);

        List<Transaction> txs =
                repo.fetchHistory(
                        userId,
                        cursor,
                        start,
                        end,
                        search
                );

        List<TransactionResponseDTO> data =
                txs.stream()
                        .map(TransactionResponseDTO::fromEntity)
                        .toList();

        Long nextCursor =
                txs.isEmpty()
                        ? null
                        : txs.get(txs.size() - 1).getId();

        return new CursorPageResponse<>(data, nextCursor);
    }

    // 📊 Category summary (CONSTRUCTOR-BASED DTO)
    public List<CategorySummaryDTO> getCategorySummary(Long userId) {

        return repo.findCategorySummary(userId)
                .stream()
                .map(row ->
                        new CategorySummaryDTO(
                                (String) row[0],
                                (Double) row[1]
                        ))
                .toList();
    }
}

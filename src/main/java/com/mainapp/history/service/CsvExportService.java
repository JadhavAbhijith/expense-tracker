package com.mainapp.history.service;

import com.mainapp.history.repository.HistoryRepository;
import com.mainapp.transaction.entity.Transaction;

import org.springframework.stereotype.Service;

import java.io.PrintWriter;

@Service
public class CsvExportService {

    private final HistoryRepository repo;

    public CsvExportService(HistoryRepository repo) {
        this.repo = repo;
    }

    public void export(Long userId, PrintWriter writer) {

        writer.println("Date,Title,Category,Amount,Currency");

        for (Transaction tx : repo.findAllForExport(userId)) {
            writer.println(
                    tx.getCreatedAt() + "," +
                    tx.getTitle() + "," +
                    tx.getCategory() + "," +
                    tx.getAmount() + "," +
                    tx.getCurrency());
        }
    }
}

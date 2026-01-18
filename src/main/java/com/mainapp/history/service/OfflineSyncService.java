package com.mainapp.history.service;

import com.mainapp.history.dto.OfflineSyncRequest;
import com.mainapp.transaction.entity.Transaction;
import com.mainapp.history.repository.HistoryRepository;

import org.springframework.stereotype.Service;

@Service
public class OfflineSyncService {

    private final HistoryRepository repo;

    public OfflineSyncService(HistoryRepository repo) {
        this.repo = repo;
    }

    public void sync(OfflineSyncRequest request) {
        for (Transaction tx : request.getTransactions()) {
            repo.save(tx);
        }
    }
}

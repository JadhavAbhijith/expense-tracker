package com.mainapp.history.dto;

import com.mainapp.transaction.entity.Transaction;
import java.util.List;

public class OfflineSyncRequest {

    private Long userId;
    private List<Transaction> transactions;

    public Long getUserId() {
        return userId;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }
}

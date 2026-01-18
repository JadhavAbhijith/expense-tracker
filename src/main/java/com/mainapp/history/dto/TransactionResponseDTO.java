package com.mainapp.history.dto;

import com.mainapp.transaction.entity.Transaction;
import java.time.LocalDateTime;

public class TransactionResponseDTO {

    public Long id;
    public String title;
    public String category;
    public Double amount;
    public boolean income;
    public String currency;
    public LocalDateTime createdAt;

    public static TransactionResponseDTO fromEntity(Transaction t) {
        TransactionResponseDTO d = new TransactionResponseDTO();
        d.id = t.getId();
        d.title = t.getTitle();
        d.category = t.getCategory();
        d.amount = t.getAmount();
        d.income = t.isIncome();
        d.currency = t.getCurrency();
        d.createdAt = t.getCreatedAt();
        return d;
    }
}

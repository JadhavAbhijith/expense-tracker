package com.mainapp.ai.service;

import com.mainapp.transaction.entity.Transaction;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AiContextBuilder {

    public String buildContext(List<Transaction> transactions) {

        double totalSpent = transactions.stream()
                .filter(t -> !t.isIncome())
                .mapToDouble(Transaction::getAmount)
                .sum();

        double totalIncome = transactions.stream()
                .filter(Transaction::isIncome)
                .mapToDouble(Transaction::getAmount)
                .sum();

        return """
                User Financial Summary:
                Total Income: %s
                Total Spent: %s
                Net Balance: %s
                Transaction Count: %s
                """
                .formatted(
                        totalIncome,
                        totalSpent,
                        totalIncome - totalSpent,
                        transactions.size()
                );
    }
}

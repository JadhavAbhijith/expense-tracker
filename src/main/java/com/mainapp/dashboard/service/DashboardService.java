package com.mainapp.dashboard.service;

import com.mainapp.dashboard.dto.*;
import com.mainapp.dashboard.entity.UserBudget;
import com.mainapp.dashboard.repository.BudgetRepository;
import com.mainapp.dashboard.repository.TransactionRepository;
import com.mainapp.transaction.entity.Transaction;
import com.mainapp.entity.User;
import com.mainapp.repository.UserRepository;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.io.PrintWriter;
import java.time.*;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final TransactionRepository txRepo;
    private final BudgetRepository budgetRepo;
    private final UserRepository userRepo;

    public DashboardService(TransactionRepository txRepo,
                            BudgetRepository budgetRepo,
                            UserRepository userRepo) {
        this.txRepo = txRepo;
        this.budgetRepo = budgetRepo;
        this.userRepo = userRepo;
    }

    // ➕ Add transaction (100% SAFE)
    public Transaction addTransaction(Long userId, AddTransactionRequest req) {

        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Transaction tx = new Transaction();
        tx.setUser(user);
        tx.setCategory(req.getCategory());
        tx.setAmount(req.getAmount());

        return txRepo.save(tx);
    }

    // ❌ Soft delete
    public void softDeleteTransaction(Long userId, Long txId) {

        Transaction tx = txRepo.findById(txId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        if (!tx.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized");
        }

        tx.setDeleted(true);
        txRepo.save(tx);
    }

    // 📊 Dashboard summary
    public DashboardResponse getDashboard(Long userId) {

        LocalDateTime start =
                LocalDate.now().withDayOfMonth(1).atStartOfDay();
        LocalDateTime now = LocalDateTime.now();

        List<Transaction> txs =
                txRepo.findByUserIdAndDeletedFalseAndCreatedAtBetween(
                        userId, start, now);

        double spent =
                txs.stream().mapToDouble(Transaction::getAmount).sum();

        UserBudget budget =
                budgetRepo.findByUserIdAndMonthAndYear(
                        userId,
                        LocalDate.now().getMonthValue(),
                        LocalDate.now().getYear())
                        .orElse(null);

        DashboardResponse res = new DashboardResponse();
        res.setTotalBudget(budget != null ? budget.getTotalBudget() : 0);
        res.setSpent(spent);
        res.setRemaining(res.getTotalBudget() - spent);

        // 📈 Weekly trend
        res.setWeeklyTrend(
                txs.stream()
                        .filter(t -> t.getCreatedAt().isAfter(now.minusDays(6)))
                        .collect(Collectors.groupingBy(
                                t -> t.getCreatedAt().toLocalDate(),
                                Collectors.summingDouble(Transaction::getAmount)))
                        .entrySet()
                        .stream()
                        .map(e -> {
                            WeeklySpendingDto dto = new WeeklySpendingDto();
                            dto.setDate(e.getKey());
                            dto.setTotalSpent(e.getValue());
                            return dto;
                        })
                        .toList()
        );

        // 📊 Category analytics
        res.setCategoryAnalytics(
                txs.stream()
                        .collect(Collectors.groupingBy(
                                Transaction::getCategory,
                                Collectors.summingDouble(Transaction::getAmount)))
                        .entrySet()
                        .stream()
                        .map(e -> {
                            CategoryAnalyticsDto dto = new CategoryAnalyticsDto();
                            dto.setCategory(e.getKey());
                            dto.setTotalSpent(e.getValue());
                            return dto;
                        })
                        .toList()
        );

        return res;
    }

    // 📄 Pagination
    public Page<Transaction> getTransactions(Long userId, int page, int size) {

        return txRepo.findByUserIdAndDeletedFalseOrderByCreatedAtDesc(
                userId, PageRequest.of(page, size));
    }

    // 🧾 CSV export
    public void exportCsv(Long userId, PrintWriter writer) {

        writer.println("Date,Category,Amount");

        txRepo.findByUserIdAndDeletedFalseOrderByCreatedAtDesc(
                userId, PageRequest.of(0, Integer.MAX_VALUE))
                .forEach(tx ->
                        writer.println(
                                tx.getCreatedAt() + "," +
                                tx.getCategory() + "," +
                                tx.getAmount()));
    }
}

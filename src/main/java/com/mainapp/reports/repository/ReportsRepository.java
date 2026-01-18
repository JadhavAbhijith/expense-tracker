package com.mainapp.reports.repository;

import com.mainapp.reports.dto.SpendingHabitDTO;
import com.mainapp.transaction.entity.Transaction;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface ReportsRepository extends JpaRepository<Transaction, Long> {

    // 🟠 Category spending
    @Query("""
        SELECT t.category, SUM(t.amount)
        FROM Transaction t
        WHERE t.user.id = :userId
          AND t.deleted = false
          AND t.income = false
        GROUP BY t.category
    """)
    List<Object[]> categorySpending(Long userId);

    // 📊 Spending habits comparison
    @Query("""
        SELECT new com.mainapp.reports.dto.SpendingHabitDTO(
            t.title,
            SUM(CASE WHEN t.createdAt >= :currentStart THEN t.amount ELSE 0 END),
            SUM(CASE WHEN t.createdAt < :currentStart THEN t.amount ELSE 0 END)
        )
        FROM Transaction t
        WHERE t.user.id = :userId
          AND t.deleted = false
          AND t.income = false
        GROUP BY t.title
    """)
    List<SpendingHabitDTO> spendingHabits(
            @Param("userId") Long userId,
            @Param("previousStart") LocalDate previousStart,
            @Param("currentStart") LocalDate currentStart
    );
}

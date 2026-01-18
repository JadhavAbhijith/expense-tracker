package com.mainapp.history.repository;

import com.mainapp.transaction.entity.Transaction;

import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface HistoryRepository extends JpaRepository<Transaction, Long> {

    @Query("""
        SELECT t FROM Transaction t
        WHERE t.user.id = :userId
          AND t.deleted = false
          AND t.createdAt BETWEEN :start AND :end
          AND (:cursor IS NULL OR t.id < :cursor)
          AND (:search IS NULL OR LOWER(t.title) LIKE LOWER(CONCAT('%',:search,'%')))
        ORDER BY t.id DESC
        """)
    List<Transaction> fetchHistory(
            @Param("userId") Long userId,
            @Param("cursor") Long cursor,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end,
            @Param("search") String search
    );

    @Query("""
        SELECT t.category, SUM(t.amount)
        FROM Transaction t
        WHERE t.user.id = :userId
          AND t.deleted = false
        GROUP BY t.category
        """)
    List<Object[]> findCategorySummary(@Param("userId") Long userId);

    // ✅ FIXED WEEKLY TREND (NO DTO CONSTRUCTOR)
    @Query("""
        SELECT FUNCTION('DATE', t.createdAt), SUM(t.amount)
        FROM Transaction t
        WHERE t.user.id = :userId
          AND t.createdAt >= :start
          AND t.deleted = false
        GROUP BY FUNCTION('DATE', t.createdAt)
        ORDER BY FUNCTION('DATE', t.createdAt)
        """)
    List<Object[]> weeklyTrendRaw(
            @Param("userId") Long userId,
            @Param("start") LocalDateTime start
    );

    @Query("""
        SELECT t FROM Transaction t
        WHERE t.user.id = :userId
          AND t.deleted = false
        ORDER BY t.createdAt DESC
        """)
    List<Transaction> findAllForExport(@Param("userId") Long userId);
}

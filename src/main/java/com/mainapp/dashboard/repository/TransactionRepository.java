package com.mainapp.dashboard.repository;

import com.mainapp.transaction.entity.Transaction;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    Page<Transaction> findByUserIdAndDeletedFalseOrderByCreatedAtDesc(Long userId, Pageable pageable);

    List<Transaction> findByUserIdAndDeletedFalseAndCreatedAtBetween(
            Long userId, LocalDateTime start, LocalDateTime end);
}

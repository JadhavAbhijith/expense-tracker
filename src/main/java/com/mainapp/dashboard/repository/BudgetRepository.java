package com.mainapp.dashboard.repository;

import com.mainapp.dashboard.entity.UserBudget;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BudgetRepository extends JpaRepository<UserBudget, Long> {

    Optional<UserBudget> findByUserIdAndMonthAndYear(Long userId, int month, int year);
}

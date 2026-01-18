package com.mainapp.transaction.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.mainapp.entity.User;

@Entity
@Table(name = "transactions",
       indexes = {
           @Index(name = "idx_user_date", columnList = "user_id, created_at"),
           @Index(name = "idx_category", columnList = "category")
       })
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔗 Connected to users table
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Transaction info
    private String title;          // e.g. "Amazon Order"
    private String category;       // Food, Travel, Rent, etc.

    private Double amount;         // +income / -expense handled by type
    private boolean income;        // true = credited, false = spent

    private String currency;       // INR, USD, EUR

    // Metadata
    private LocalDateTime createdAt;

    private boolean deleted;       // soft delete

    // =========================
    // Lifecycle hook
    // =========================
    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.deleted = false;
    }

    // =========================
    // Getters & Setters
    // =========================
    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public boolean isIncome() {
        return income;
    }

    public void setIncome(boolean income) {
        this.income = income;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }
}

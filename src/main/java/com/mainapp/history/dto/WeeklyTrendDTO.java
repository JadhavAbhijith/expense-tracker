package com.mainapp.history.dto;

import java.time.LocalDate;

public class WeeklyTrendDTO {

    private LocalDate date;
    private Double totalAmount;

    // 🔴 REQUIRED constructor for JPQL
    public WeeklyTrendDTO(LocalDate date, Double totalAmount) {
        this.date = date;
        this.totalAmount = totalAmount;
    }

    // optional no-args constructor
    public WeeklyTrendDTO() {}

    public LocalDate getDate() {
        return date;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }
}

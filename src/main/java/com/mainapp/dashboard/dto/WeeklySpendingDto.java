package com.mainapp.dashboard.dto;

import java.time.LocalDate;

public class WeeklySpendingDto {
    private LocalDate date;
    private Double totalSpent;
    // getters and setters
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public Double getTotalSpent() {
		return totalSpent;
	}
	public void setTotalSpent(Double totalSpent) {
		this.totalSpent = totalSpent;
	}
    
    
}

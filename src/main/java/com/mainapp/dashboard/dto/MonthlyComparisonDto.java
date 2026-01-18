package com.mainapp.dashboard.dto;

public class MonthlyComparisonDto {
    private Double currentMonthSpent;
    private Double previousMonthSpent;
    // getters and setters
	public Double getCurrentMonthSpent() {
		return currentMonthSpent;
	}
	public void setCurrentMonthSpent(Double currentMonthSpent) {
		this.currentMonthSpent = currentMonthSpent;
	}
	public Double getPreviousMonthSpent() {
		return previousMonthSpent;
	}
	public void setPreviousMonthSpent(Double previousMonthSpent) {
		this.previousMonthSpent = previousMonthSpent;
	}
    
    
}

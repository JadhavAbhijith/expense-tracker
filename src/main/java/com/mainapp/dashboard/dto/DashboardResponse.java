package com.mainapp.dashboard.dto;

import java.util.List;

public class DashboardResponse {

    private Double totalBudget;
    private Double spent;
    private Double remaining;

    private List<WeeklySpendingDto> weeklyTrend;
    private List<CategoryAnalyticsDto> categoryAnalytics;
    private MonthlyComparisonDto monthlyComparison;
    private List<RecentTransactionDto> recentTransactions;
    
 // getters and setters
    
    
	public Double getTotalBudget() {
		return totalBudget;
	}
	public void setTotalBudget(Double totalBudget) {
		this.totalBudget = totalBudget;
	}
	public Double getSpent() {
		return spent;
	}
	public void setSpent(Double spent) {
		this.spent = spent;
	}
	public Double getRemaining() {
		return remaining;
	}
	public void setRemaining(Double remaining) {
		this.remaining = remaining;
	}
	public List<WeeklySpendingDto> getWeeklyTrend() {
		return weeklyTrend;
	}
	public void setWeeklyTrend(List<WeeklySpendingDto> weeklyTrend) {
		this.weeklyTrend = weeklyTrend;
	}
	public List<CategoryAnalyticsDto> getCategoryAnalytics() {
		return categoryAnalytics;
	}
	public void setCategoryAnalytics(List<CategoryAnalyticsDto> categoryAnalytics) {
		this.categoryAnalytics = categoryAnalytics;
	}
	public MonthlyComparisonDto getMonthlyComparison() {
		return monthlyComparison;
	}
	public void setMonthlyComparison(MonthlyComparisonDto monthlyComparison) {
		this.monthlyComparison = monthlyComparison;
	}
	public List<RecentTransactionDto> getRecentTransactions() {
		return recentTransactions;
	}
	public void setRecentTransactions(List<RecentTransactionDto> recentTransactions) {
		this.recentTransactions = recentTransactions;
	}

    
    
    
}

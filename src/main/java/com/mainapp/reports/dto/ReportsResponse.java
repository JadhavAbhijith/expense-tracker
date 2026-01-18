package com.mainapp.reports.dto;

import java.util.List;

public class ReportsResponse {

    private AiSummaryDTO aiSummary;
    private List<CategorySpendingDTO> categorySpending;
    private List<ForecastPointDTO> forecast;
    private List<SpendingHabitDTO> spendingHabits;
	public AiSummaryDTO getAiSummary() {
		return aiSummary;
	}
	public void setAiSummary(AiSummaryDTO aiSummary) {
		this.aiSummary = aiSummary;
	}
	public List<CategorySpendingDTO> getCategorySpending() {
		return categorySpending;
	}
	public void setCategorySpending(List<CategorySpendingDTO> categorySpending) {
		this.categorySpending = categorySpending;
	}
	public List<ForecastPointDTO> getForecast() {
		return forecast;
	}
	public void setForecast(List<ForecastPointDTO> forecast) {
		this.forecast = forecast;
	}
	public List<SpendingHabitDTO> getSpendingHabits() {
		return spendingHabits;
	}
	public void setSpendingHabits(List<SpendingHabitDTO> spendingHabits) {
		this.spendingHabits = spendingHabits;
	}

    // getters & setters
    
}

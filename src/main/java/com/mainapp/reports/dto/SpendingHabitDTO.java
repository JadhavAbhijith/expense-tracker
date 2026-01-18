package com.mainapp.reports.dto;

public class SpendingHabitDTO {

    private String title;
    private Double currentMonth;
    private Double previousMonth;
    private Double percentageChange;

    public SpendingHabitDTO(String title, Double currentMonth, Double previousMonth) {
        this.title = title;
        this.currentMonth = currentMonth;
        this.previousMonth = previousMonth;

        if (previousMonth == 0) {
            this.percentageChange = 100.0;
        } else {
            this.percentageChange =
                    ((currentMonth - previousMonth) / previousMonth) * 100;
        }
    }
    
 // getters

	public String getTitle() {
		return title;
	}

	public Double getCurrentMonth() {
		return currentMonth;
	}

	public Double getPreviousMonth() {
		return previousMonth;
	}

	public Double getPercentageChange() {
		return percentageChange;
	}
 
}

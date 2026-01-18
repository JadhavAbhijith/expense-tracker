package com.mainapp.reports.dto;

import java.time.LocalDate;

public class ForecastPointDTO {

    private LocalDate date;
    private Double balance;

    public ForecastPointDTO(LocalDate date, Double balance) {
        this.date = date;
        this.balance = balance;
    }
    
 // getters

	public LocalDate getDate() {
		return date;
	}

	public Double getBalance() {
		return balance;
	}

    
}

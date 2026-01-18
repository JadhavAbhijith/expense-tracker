package com.mainapp.reports.dto;

public class CategorySpendingDTO {

    private String category;
    private Double amount;

    public CategorySpendingDTO(String category, Double amount) {
        this.category = category;
        this.amount = amount;
    }

    // getters
    
	public String getCategory() {
		return category;
	}

	public Double getAmount() {
		return amount;
	}   
    
}

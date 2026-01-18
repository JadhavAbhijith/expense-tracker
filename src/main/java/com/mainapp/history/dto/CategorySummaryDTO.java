package com.mainapp.history.dto;

public class CategorySummaryDTO {

    public String category;
    public Double total;

    public CategorySummaryDTO(String category, Double total) {
        this.category = category;
        this.total = total;
    }
}

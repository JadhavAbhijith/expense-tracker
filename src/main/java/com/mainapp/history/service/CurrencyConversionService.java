package com.mainapp.history.service;

import org.springframework.stereotype.Service;

@Service
public class CurrencyConversionService {

    public double convert(double amount, String from, String to) {
        // Placeholder – frontend-friendly
        if (from.equals(to)) return amount;

        // Example static rate
        return amount * 0.012;
    }
}

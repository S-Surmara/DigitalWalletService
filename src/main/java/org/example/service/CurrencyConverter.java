package org.example.service;


import org.example.enums.Currency;

import java.util.HashMap;
import java.util.Map;

public class CurrencyConverter {
    private static final Map<Currency, Double> RATES_TO_INR = new HashMap<>();

    static {
        RATES_TO_INR.put(Currency.INR, 1.0);
        RATES_TO_INR.put(Currency.USD, 83.0);
        RATES_TO_INR.put(Currency.EUR, 90.0);
        RATES_TO_INR.put(Currency.GBP, 105.0);
        RATES_TO_INR.put(Currency.JPY, 0.55);
    }

    public static double convert(double amount, Currency from, Currency to) {
        if (from == to) return amount;
        double amountInINR = amount * RATES_TO_INR.get(from);
        return amountInINR / RATES_TO_INR.get(to);
    }
}


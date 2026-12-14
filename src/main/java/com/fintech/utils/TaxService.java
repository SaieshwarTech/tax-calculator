package com.fintech.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class TaxService {

    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public double calculateTotal(double amount, double taxRatePercent) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative: " + amount);
        }
        if (taxRatePercent < 0) {
            throw new IllegalArgumentException("Tax rate cannot be negative: " + taxRatePercent);
        }
        return amount + (amount * (taxRatePercent / 100.0));
    }

    public String calculateTotalAsJson(double amount, double taxRatePercent) {
        double total = calculateTotal(amount, taxRatePercent);
        double taxAmount = total - amount;

        TaxResult result = new TaxResult(amount, taxRatePercent, taxAmount, total);
        return gson.toJson(result);
    }

    public static class TaxResult {
        private final double amount;
        private final double taxRatePercent;
        private final double taxAmount;
        private final double totalPrice;

        public TaxResult(double amount, double taxRatePercent, double taxAmount, double totalPrice) {
            this.amount = amount;
            this.taxRatePercent = taxRatePercent;
            this.taxAmount = taxAmount;
            this.totalPrice = totalPrice;
        }

        public double getAmount() {
            return amount;
        }

        public double getTaxRatePercent() {
            return taxRatePercent;
        }

        public double getTaxAmount() {
            return taxAmount;
        }

        public double getTotalPrice() {
            return totalPrice;
        }
    }
}

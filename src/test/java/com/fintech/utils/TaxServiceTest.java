package com.fintech.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TaxServiceTest {

    private final TaxService taxService = new TaxService();

    @Test
    @DisplayName("Normal tax calculation: 1000 at 18% GST = 1180")
    void testNormalTaxCalculation() {
        double total = taxService.calculateTotal(1000, 18);
        assertEquals(1180.0, total, 0.0001);
    }

    @Test
    @DisplayName("Another normal case: 250 at 5% = 262.5")
    void testAnotherNormalCase() {
        double total = taxService.calculateTotal(250, 5);
        assertEquals(262.5, total, 0.0001);
    }

    @Test
    @DisplayName("Zero tax edge case: tax rate of 0 returns the original amount")
    void testZeroTaxRate() {
        double total = taxService.calculateTotal(1000, 0);
        assertEquals(1000.0, total, 0.0001);
    }

    @Test
    @DisplayName("Zero amount edge case: amount of 0 returns 0")
    void testZeroAmount() {
        double total = taxService.calculateTotal(0, 18);
        assertEquals(0.0, total, 0.0001);
    }

    @Test
    @DisplayName("Negative amount throws IllegalArgumentException")
    void testNegativeAmountThrows() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> taxService.calculateTotal(-100, 18));
        assertTrue(ex.getMessage().contains("Amount cannot be negative"));
    }

    @Test
    @DisplayName("Negative tax rate throws IllegalArgumentException")
    void testNegativeTaxRateThrows() {
        assertThrows(
                IllegalArgumentException.class,
                () -> taxService.calculateTotal(100, -5));
    }

    @Test
    @DisplayName("JSON output contains the calculated total price")
    void testJsonOutput() {
        String json = taxService.calculateTotalAsJson(1000, 18);
        assertTrue(json.contains("\"totalPrice\""));
        assertTrue(json.contains("1180"));
    }
}

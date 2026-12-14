package com.fintech.utils;

public class App {

    public static void main(String[] args) {
        TaxService taxService = new TaxService();

        if (args.length != 2) {
            System.out.println("Currency and Tax Calculator Utility");
            System.out.println("Usage: java -jar tax-calculator-1.0-SNAPSHOT.jar <amount> <taxRatePercent>");
            System.out.println("Example: java -jar tax-calculator-1.0-SNAPSHOT.jar 1000 18");
            System.out.println();
            System.out.println("Running demo with amount=1000, taxRatePercent=18:");
            System.out.println(taxService.calculateTotalAsJson(1000, 18));
            return;
        }

        try {
            double amount = Double.parseDouble(args[0]);
            double taxRatePercent = Double.parseDouble(args[1]);
            System.out.println(taxService.calculateTotalAsJson(amount, taxRatePercent));
        } catch (NumberFormatException e) {
            System.err.println("Error: both arguments must be valid numbers.");
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }
}

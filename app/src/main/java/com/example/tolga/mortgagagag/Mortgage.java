package com.example.tolga.mortgagagag;

/** Fixed-rate loan with equal monthly payments. */
public class Mortgage {
    public final double principal;
    public final double monthlyPayment;
    public final double totalPayment;
    public final double totalInterest;

    /**
     * @param homeValue         price of the home
     * @param downPayment       amount paid up front
     * @param annualRatePercent yearly interest rate, for example 6 for 6%
     * @param years             loan term
     */
    public Mortgage(double homeValue, double downPayment, double annualRatePercent, int years) {
        if (years <= 0 || annualRatePercent < 0 || downPayment < 0 || downPayment > homeValue) {
            throw new IllegalArgumentException("Invalid loan values");
        }
        int months = years * 12;
        double rate = annualRatePercent / 1200;
        principal = homeValue - downPayment;
        monthlyPayment = rate == 0
                ? principal / months
                : principal * (rate + rate / (Math.pow(1 + rate, months) - 1));
        totalPayment = monthlyPayment * months;
        totalInterest = totalPayment - principal;
    }
}

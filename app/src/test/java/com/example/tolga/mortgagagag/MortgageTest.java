package com.example.tolga.mortgagagag;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class MortgageTest {
    @Test
    public void calculatesAKnownLoan() {
        // 200,000 borrowed for 30 years at 6% is the common textbook example: 1,199.10 per month.
        Mortgage loan = new Mortgage(250000, 50000, 6, 30);
        assertEquals(200000, loan.principal, 0);
        assertEquals(1199.10, loan.monthlyPayment, 0.005);
        assertEquals(loan.monthlyPayment * 360, loan.totalPayment, 0.001);
        assertEquals(loan.totalPayment - 200000, loan.totalInterest, 0.001);
    }

    @Test
    public void balanceReachesZeroAfterTheLastPayment() {
        Mortgage loan = new Mortgage(120000, 20000, 9, 10);
        double balance = loan.principal;
        for (int month = 0; month < 120; month++) {
            balance = balance * (1 + 9 / 1200.0) - loan.monthlyPayment;
        }
        assertEquals(0, balance, 0.01);
    }

    @Test
    public void interestFreeLoanIsSplitEvenly() {
        assertEquals(100, new Mortgage(12000, 0, 0, 10).monthlyPayment, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsAZeroTerm() {
        new Mortgage(1000, 0, 5, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void rejectsADownPaymentAboveTheHomeValue() {
        new Mortgage(1000, 2000, 5, 10);
    }
}

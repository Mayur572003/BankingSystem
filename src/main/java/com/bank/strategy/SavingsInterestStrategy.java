package com.bank.strategy;

/**
 * Interest calculation for Savings Accounts.
 * E.g., 4.0% p.a.
 */
public class SavingsInterestStrategy implements InterestStrategy {
    private static final double ANNUAL_RATE = 0.04;

    @Override
    public double calculateInterest(double balance, int days) {
        return balance * ANNUAL_RATE * days / 365.0;
    }
}

package com.bank.strategy;

/**
 * Interest calculation for Current Accounts.
 * E.g., 0.5% p.a.
 */
public class CurrentInterestStrategy implements InterestStrategy {
    private static final double ANNUAL_RATE = 0.005;

    @Override
    public double calculateInterest(double balance, int days) {
        return balance * ANNUAL_RATE * days / 365.0;
    }
}

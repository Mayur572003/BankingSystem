package com.bank.strategy;

/**
 * Interest calculation for Fixed Deposit Accounts.
 * E.g., 6.5% p.a.
 */
public class FixedDepositInterestStrategy implements InterestStrategy {
    private static final double ANNUAL_RATE = 0.065;

    @Override
    public double calculateInterest(double balance, int days) {
        return balance * ANNUAL_RATE * days / 365.0;
    }
}

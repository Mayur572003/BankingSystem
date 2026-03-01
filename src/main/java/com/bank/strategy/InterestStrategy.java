package com.bank.strategy;

/**
 * Strategy Pattern for interest calculation.
 */
public interface InterestStrategy {
    /**
     * Calculates interest for a given balance over a number of days.
     * 
     * @param balance The current balance
     * @param days    The number of days
     * @return The calculated interest
     */
    double calculateInterest(double balance, int days);
}

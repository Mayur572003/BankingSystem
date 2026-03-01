package com.bank.service;

import com.bank.enums.AccountType;
import com.bank.model.Account;
import com.bank.strategy.CurrentInterestStrategy;
import com.bank.strategy.FixedDepositInterestStrategy;
import com.bank.strategy.InterestStrategy;
import com.bank.strategy.SavingsInterestStrategy;
import java.util.EnumMap;
import java.util.Map;

/**
 * Service to handle interest calculations.
 * Shows Strategy Pattern usage.
 */
public class InterestService {
    private final Map<AccountType, InterestStrategy> strategies;
    private final DataStoreService dataStore;

    public InterestService() {
        this.dataStore = DataStoreService.getInstance();
        this.strategies = new EnumMap<>(AccountType.class);
        strategies.put(AccountType.SAVINGS, new SavingsInterestStrategy());
        strategies.put(AccountType.CURRENT, new CurrentInterestStrategy());
        strategies.put(AccountType.FIXED_DEPOSIT, new FixedDepositInterestStrategy());
    }

    /**
     * Calculates the total interest payable for all accounts for a standard 30-day
     * month.
     * Uses Java 8 streams.
     */
    public double calculateMonthlyInterestTotal() {
        return dataStore.getAccounts().values().stream()
                .mapToDouble(acc -> strategies.get(acc.getType()).calculateInterest(acc.getBalance(), 30))
                .sum();
    }
}

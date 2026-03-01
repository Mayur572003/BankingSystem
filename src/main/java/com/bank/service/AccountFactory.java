package com.bank.service;

import com.bank.enums.AccountType;
import com.bank.model.Account;
import com.bank.model.AccountBuilder;

/**
 * Factory Pattern for creating Accounts.
 * Encapsulates the instantiation logic and ensures minimum balances.
 */
public class AccountFactory {

    private static final double SAVINGS_MIN_BAL = 500.0;
    private static final double CURRENT_MIN_BAL = 1000.0;
    private static final double FD_MIN_BAL = 5000.0;

    public static Account createAccount(AccountType type, String accountNumber, String customerId,
            double initialBalance) {
        validateMinimumBalance(type, initialBalance);

        return new AccountBuilder()
                .setAccountNumber(accountNumber)
                .setCustomerId(customerId)
                .setType(type)
                .setBalance(initialBalance)
                .build();
    }

    private static void validateMinimumBalance(AccountType type, double initialBalance) {
        switch (type) {
            case SAVINGS:
                if (initialBalance < SAVINGS_MIN_BAL) {
                    throw new IllegalArgumentException("Minimum balance for Savings is " + SAVINGS_MIN_BAL);
                }
                break;
            case CURRENT:
                if (initialBalance < CURRENT_MIN_BAL) {
                    throw new IllegalArgumentException("Minimum balance for Current is " + CURRENT_MIN_BAL);
                }
                break;
            case FIXED_DEPOSIT:
                if (initialBalance < FD_MIN_BAL) {
                    throw new IllegalArgumentException("Minimum balance for Fixed Deposit is " + FD_MIN_BAL);
                }
                break;
        }
    }
}

package com.bank.model;

import com.bank.enums.AccountType;

/**
 * Builder Pattern for Account creation.
 * Allows step-by-step construction of complex Account objects.
 */
public class AccountBuilder {
    private String accountNumber;
    private String customerId;
    private double balance = 0.0;
    private AccountType type;

    public AccountBuilder setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
        return this;
    }

    public AccountBuilder setCustomerId(String customerId) {
        this.customerId = customerId;
        return this;
    }

    public AccountBuilder setBalance(double balance) {
        this.balance = balance;
        return this;
    }

    public AccountBuilder setType(AccountType type) {
        this.type = type;
        return this;
    }

    public Account build() {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalStateException("Account number cannot be empty.");
        }
        if (customerId == null || customerId.trim().isEmpty()) {
            throw new IllegalStateException("Customer ID cannot be empty.");
        }
        if (type == null) {
            throw new IllegalStateException("Account type cannot be null.");
        }
        if (balance < 0) {
            throw new IllegalStateException("Initial balance cannot be negative.");
        }

        return new Account(accountNumber, customerId, balance, type);
    }
}

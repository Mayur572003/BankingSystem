package com.bank.model;

import com.bank.enums.AccountType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Core Account class representing a bank account.
 */
public class Account implements Serializable {
    private static final long serialVersionUID = 1L;

    private String accountNumber;
    private String customerId;
    private double balance;
    private AccountType type;
    private List<Transaction> transactions;

    // Package-private constructor. Should be instantiated via AccountBuilder or
    // AccountFactory.
    Account(String accountNumber, String customerId, double balance, AccountType type) {
        this.accountNumber = accountNumber;
        this.customerId = customerId;
        this.balance = balance;
        this.type = type;
        this.transactions = new ArrayList<>();
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getCustomerId() {
        return customerId;
    }

    public double getBalance() {
        return balance;
    }

    public AccountType getType() {
        return type;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void addTransaction(Transaction transaction) {
        this.transactions.add(transaction);
    }

    public void deposit(double amount) {
        this.balance += amount;
    }

    public void withdraw(double amount) {
        this.balance -= amount;
    }

    @Override
    public String toString() {
        return "Account{" +
                "accNo='" + accountNumber + '\'' +
                ", type=" + type +
                ", balance=" + balance +
                '}';
    }
}

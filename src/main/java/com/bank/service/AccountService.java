package com.bank.service;

import com.bank.enums.AccountType;
import com.bank.enums.TransactionType;
import com.bank.exceptions.AccountNotFoundException;
import com.bank.exceptions.InsufficientFundsException;
import com.bank.exceptions.InvalidTransactionException;
import com.bank.model.Account;
import java.util.Map;
import java.util.Optional;

/**
 * Service orchestrating operations on Accounts.
 */
public class AccountService {
    private final DataStoreService dataStore;
    private final TransactionService transactionService;

    public AccountService(TransactionService transactionService) {
        this.dataStore = DataStoreService.getInstance();
        this.transactionService = transactionService;
    }

    public Account openAccount(AccountType type, String accountNumber, String customerId, double initialDeposit) {
        Account newAccount = AccountFactory.createAccount(type, accountNumber, customerId, initialDeposit);
        dataStore.saveAccount(newAccount);
        transactionService.createAndRecordTransaction(newAccount, initialDeposit, TransactionType.DEPOSIT, null);
        dataStore.saveData();
        return newAccount;
    }

    public Optional<Account> findAccount(String accountNumber) {
        return Optional.ofNullable(dataStore.getAccounts().get(accountNumber));
    }

    public Account getAccountOrFail(String accountNumber) {
        return findAccount(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account " + accountNumber + " not found."));
    }

    public synchronized void deposit(String accountNumber, double amount) {
        if (amount <= 0) {
            throw new InvalidTransactionException("Deposit amount must be positive.");
        }
        Account account = getAccountOrFail(accountNumber);
        account.deposit(amount);
        transactionService.createAndRecordTransaction(account, amount, TransactionType.DEPOSIT, null);
        dataStore.saveData();
    }

    public synchronized void withdraw(String accountNumber, double amount) {
        if (amount <= 0) {
            throw new InvalidTransactionException("Withdrawal amount must be positive.");
        }
        Account account = getAccountOrFail(accountNumber);
        if (account.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds in account " + accountNumber);
        }
        account.withdraw(amount);
        transactionService.createAndRecordTransaction(account, amount, TransactionType.WITHDRAWAL, null);
        dataStore.saveData();
    }

    public synchronized void transfer(String fromAccountNumber, String toAccountNumber, double amount) {
        if (amount <= 0) {
            throw new InvalidTransactionException("Transfer amount must be positive.");
        }
        Account fromAcc = getAccountOrFail(fromAccountNumber);
        Account toAcc = getAccountOrFail(toAccountNumber);

        if (fromAcc.getBalance() < amount) {
            throw new InsufficientFundsException("Insufficient funds for transfer.");
        }

        fromAcc.withdraw(amount);
        toAcc.deposit(amount);

        transactionService.createAndRecordTransaction(fromAcc, amount, TransactionType.TRANSFER_OUT, toAccountNumber);
        transactionService.createAndRecordTransaction(toAcc, amount, TransactionType.TRANSFER_IN, fromAccountNumber);
        dataStore.saveData();
    }

    public double getBalance(String accountNumber) {
        return getAccountOrFail(accountNumber).getBalance();
    }
}

package com.bank.service;

import com.bank.enums.AccountType;
import com.bank.exceptions.InsufficientFundsException;
import com.bank.exceptions.InvalidTransactionException;
import com.bank.model.Account;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class AccountServiceTest {

    private AccountService accountService;
    private TransactionService transactionService;

    @BeforeEach
    void setUp() {
        // Clean up data file to ensure isolated tests if DataStoreService reads from it
        File dataFile = new File("data/accounts.dat");
        if (dataFile.exists()) {
            dataFile.delete();
        }

        // Re-init singleton if needed, but since it's hard to reset a Singleton in
        // standard JUnit,
        // we will clear its inner map.
        DataStoreService.getInstance().getAccounts().clear();

        transactionService = new TransactionService();
        accountService = new AccountService(transactionService);
    }

    @Test
    void testOpenAccount_Success() {
        Account account = accountService.openAccount(AccountType.SAVINGS, "ACC-TEST1", "CUST-1", 1000);
        assertNotNull(account);
        assertEquals("ACC-TEST1", account.getAccountNumber());
        assertEquals(1000.0, account.getBalance());
        assertEquals(AccountType.SAVINGS, account.getType());
    }

    @Test
    void testOpenAccount_InsufficientInitialBalance_ThrowsException() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            accountService.openAccount(AccountType.SAVINGS, "ACC-TEST2", "CUST-2", 100);
        });
        assertTrue(exception.getMessage().contains("Minimum balance"));
    }

    @Test
    void testDeposit_Success() {
        accountService.openAccount(AccountType.CURRENT, "ACC-TEST3", "CUST-3", 2000);
        accountService.deposit("ACC-TEST3", 500);
        assertEquals(2500.0, accountService.getBalance("ACC-TEST3"));
    }

    @Test
    void testDeposit_NegativeAmount_ThrowsException() {
        accountService.openAccount(AccountType.CURRENT, "ACC-TEST4", "CUST-4", 2000);
        assertThrows(InvalidTransactionException.class, () -> accountService.deposit("ACC-TEST4", -100));
    }

    @Test
    void testWithdraw_Success() {
        accountService.openAccount(AccountType.SAVINGS, "ACC-TEST5", "CUST-5", 5000);
        accountService.withdraw("ACC-TEST5", 1000);
        assertEquals(4000.0, accountService.getBalance("ACC-TEST5"));
    }

    @Test
    void testWithdraw_InsufficientFunds_ThrowsException() {
        accountService.openAccount(AccountType.SAVINGS, "ACC-TEST6", "CUST-6", 1000);
        assertThrows(InsufficientFundsException.class, () -> accountService.withdraw("ACC-TEST6", 2000));
    }

    @Test
    void testTransfer_Success() {
        accountService.openAccount(AccountType.SAVINGS, "FROM-ACC", "CUST-7", 2000);
        accountService.openAccount(AccountType.CURRENT, "TO-ACC", "CUST-8", 2000);

        accountService.transfer("FROM-ACC", "TO-ACC", 500);

        assertEquals(1500.0, accountService.getBalance("FROM-ACC"));
        assertEquals(2500.0, accountService.getBalance("TO-ACC"));
    }
}

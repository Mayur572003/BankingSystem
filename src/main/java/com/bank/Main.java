package com.bank;

import com.bank.enums.AccountType;
import com.bank.service.AccountService;
import com.bank.service.InterestService;
import com.bank.service.ReportingService;
import com.bank.service.TransactionService;
import com.bank.strategy.TransactionLoggerObserver;
// import com.bank.strategy.EmailNotificationObserver;

public class Main {
    public static void main(String[] args) {
        long startTime = System.nanoTime();

        // 1. Initialize Services
        TransactionService transactionService = new TransactionService();
        transactionService.addObserver(new TransactionLoggerObserver());
        // Uncomment to see simulated emails in console:
        // transactionService.addObserver(new EmailNotificationObserver());

        AccountService accountService = new AccountService(transactionService);
        InterestService interestService = new InterestService();
        ReportingService reportingService = new ReportingService(interestService);

        // 2. Generate Sample Data (Simulation)
        System.out.println("Initializing Banking System Simulation...");
        generateSampleData(accountService);

        // 3. Print Output
        System.out.println("\n");
        reportingService.printSystemOverview();

        // 4. Performance Metics Output
        long endTime = System.nanoTime();
        System.out.println("\n⚡ PERFORMANCE METRICS:");
        System.out.printf("• Startup & Processing Time: %.2f ms\n", (endTime - startTime) / 1_000_000.0);
        Runtime runtime = Runtime.getRuntime();
        long memoryUsed = (runtime.totalMemory() - runtime.freeMemory()) / (1024 * 1024);
        System.out.printf("• Memory Usage: %d MB\n", memoryUsed);

        System.out.println("\nSystem simulation completed successfully.");
    }

    private static void generateSampleData(AccountService ms) {
        if (ms.findAccount("ACC-1001").isPresent()) {
            // Data is already loaded from file persistence, simply return.
            return;
        }

        try {
            // High value accounts
            ms.openAccount(AccountType.SAVINGS, "ACC-1001", "CUST-01", 525000);
            ms.openAccount(AccountType.CURRENT, "ACC-2045", "CUST-02", 420500);
            ms.openAccount(AccountType.SAVINGS, "ACC-3089", "CUST-03", 385750);
            ms.openAccount(AccountType.FIXED_DEPOSIT, "ACC-4123", "CUST-04", 320000);
            ms.openAccount(AccountType.SAVINGS, "ACC-5156", "CUST-05", 285500);

            // Additional accounts
            ms.openAccount(AccountType.SAVINGS, "ACC-6001", "CUST-06", 50000);
            ms.openAccount(AccountType.CURRENT, "ACC-7001", "CUST-07", 75000);

            // Transactions
            ms.deposit("ACC-1001", 15000);
            ms.withdraw("ACC-2045", 25000);
            ms.transfer("ACC-1001", "ACC-6001", 5000);
            ms.deposit("ACC-4123", 100000);
            ms.transfer("ACC-3089", "ACC-7001", 8000);

        } catch (Exception e) {
            System.err.println("Error generating sample data: " + e.getMessage());
        }
    }
}

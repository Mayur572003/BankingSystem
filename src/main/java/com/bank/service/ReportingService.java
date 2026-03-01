package com.bank.service;

import com.bank.enums.AccountType;
import com.bank.enums.TransactionType;
import com.bank.model.Account;
import com.bank.model.BankSystemMetadata;
import com.bank.model.Transaction;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service to generate system-wide reports.
 * Heavily utilizes Java 8 Streams, Lambdas, and DateTime API.
 */
public class ReportingService {

    private final DataStoreService dataStore;
    private final InterestService interestService;

    public ReportingService(InterestService interestService) {
        this.dataStore = DataStoreService.getInstance();
        this.interestService = interestService;
    }

    public List<Account> getHighValueAccounts(double threshold) {
        return dataStore.getAccounts().values().stream()
                .filter(acc -> acc.getBalance() > threshold)
                .sorted(Comparator.comparing(Account::getBalance).reversed())
                .limit(5)
                .collect(Collectors.toList());
    }

    public void printSystemOverview() {
        Map<String, Account> accounts = dataStore.getAccounts();

        long totalAccounts = accounts.size();
        double totalBalance = accounts.values().stream().mapToDouble(Account::getBalance).sum();

        LocalDate today = LocalDate.now();

        List<Transaction> todayTxs = accounts.values().stream()
                .flatMap(acc -> acc.getTransactions().stream())
                .filter(t -> t.getTimestamp().toLocalDate().isEqual(today))
                .collect(Collectors.toList());

        LocalDateTime startTime = BankSystemMetadata.getInstance().getStartTime();
        Duration uptime = Duration.between(startTime, LocalDateTime.now());

        System.out.println("🏦 JAVA BANKING SYSTEM SIMULATION");
        System.out.println("===================================");
        System.out.println("\n📊 SYSTEM OVERVIEW:");
        System.out.println("• Total Accounts: " + totalAccounts);
        System.out.printf("• Total Balance: ₹%,.2f\n", totalBalance);
        System.out.println("• Active Transactions Today: " + todayTxs.size());
        System.out.println(String.format("• System Uptime: %d seconds", uptime.getSeconds()));

        printAccountManagement(accounts);
        printHighValueAccounts();
        printTransactionSummary(todayTxs);
        printInterestCalculations();
    }

    private void printAccountManagement(Map<String, Account> accounts) {
        int totalAccounts = accounts.size();
        if (totalAccounts == 0)
            return;

        Map<AccountType, Long> typeCounts = accounts.values().stream()
                .collect(Collectors.groupingBy(Account::getType, Collectors.counting()));

        System.out.println("\n👥 ACCOUNT MANAGEMENT:");
        for (AccountType type : AccountType.values()) {
            long count = typeCounts.getOrDefault(type, 0L);
            double percentage = (double) count / totalAccounts * 100;
            System.out.printf("✅ %s: %d (%.0f%%)\n", type.getDisplayName(), count, percentage);
        }
    }

    private void printHighValueAccounts() {
        System.out.println("\n💰 HIGH-VALUE ACCOUNTS (>₹100,000):");
        List<Account> highValue = getHighValueAccounts(100000);
        int i = 1;
        for (Account acc : highValue) {
            System.out.printf("%d. %s - ₹%,.2f (%s)\n",
                    i++, acc.getAccountNumber(), acc.getBalance(), acc.getType().getDisplayName());
        }
    }

    private void printTransactionSummary(List<Transaction> todayTxs) {
        System.out.println("\n💸 TRANSACTION SUMMARY (Today):");

        Map<TransactionType, List<Transaction>> byType = todayTxs.stream()
                .collect(Collectors.groupingBy(Transaction::getType));

        double deposits = sumTransactions(byType.get(TransactionType.DEPOSIT));
        int depCount = countTransactions(byType.get(TransactionType.DEPOSIT));

        double withdrawals = sumTransactions(byType.get(TransactionType.WITHDRAWAL));
        int drawCount = countTransactions(byType.get(TransactionType.WITHDRAWAL));

        double transfers = sumTransactions(byType.get(TransactionType.TRANSFER_OUT));
        int transCount = countTransactions(byType.get(TransactionType.TRANSFER_OUT));

        System.out.printf("• Deposits: ₹%,.2f (%d transactions)\n", deposits, depCount);
        System.out.printf("• Withdrawals: ₹%,.2f (%d transactions)\n", withdrawals, drawCount);
        System.out.printf("• Transfers: ₹%,.2f (%d transactions)\n", transfers, transCount);
        System.out.printf("• Total Volume: ₹%,.2f (%d transactions)\n", (deposits + withdrawals + transfers),
                todayTxs.size());
    }

    private void printInterestCalculations() {
        System.out.println("\n📈 INTEREST CALCULATIONS:");
        System.out.println("• Savings Accounts: 4.0% p.a.");
        System.out.println("• Fixed Deposits: 6.5% p.a.");
        System.out.println("• Current Accounts: 0.5% p.a.");
        System.out.printf("• Total Interest Monthly: ₹%,.2f\n", interestService.calculateMonthlyInterestTotal());
    }

    private double sumTransactions(List<Transaction> txs) {
        if (txs == null)
            return 0;
        return txs.stream().mapToDouble(Transaction::getAmount).sum();
    }

    private int countTransactions(List<Transaction> txs) {
        if (txs == null)
            return 0;
        return txs.size();
    }
}

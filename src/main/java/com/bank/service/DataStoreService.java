package com.bank.service;

import com.bank.model.Account;
import java.io.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Singleton Service for Data Persistence.
 */
public class DataStoreService {
    private static final Logger logger = LoggerFactory.getLogger(DataStoreService.class);
    private static final String DATA_FILE = "data/accounts.dat";

    private static DataStoreService instance;
    private final Map<String, Account> accountStore;

    private DataStoreService() {
        accountStore = new ConcurrentHashMap<>();
        loadData();
    }

    public static synchronized DataStoreService getInstance() {
        if (instance == null) {
            instance = new DataStoreService();
        }
        return instance;
    }

    public Map<String, Account> getAccounts() {
        return accountStore;
    }

    public void saveAccount(Account account) {
        accountStore.put(account.getAccountNumber(), account);
        saveData();
    }

    @SuppressWarnings("unchecked")
    private void loadData() {
        File file = new File(DATA_FILE);
        if (file.exists() && file.length() > 0) {
            try (ObjectInputStream ios = new ObjectInputStream(new FileInputStream(file))) {
                Map<String, Account> loaded = (Map<String, Account>) ios.readObject();
                accountStore.putAll(loaded);
                logger.info("Loaded {} accounts from persistence store.", accountStore.size());
            } catch (Exception e) {
                logger.error("Failed to load data from {}: {}", DATA_FILE, e.getMessage());
            }
        }
    }

    public synchronized void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(accountStore);
        } catch (IOException e) {
            logger.error("Failed to save data: {}", e.getMessage());
        }
    }
}

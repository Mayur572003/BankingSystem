# Java Banking System Documentation

## 1. Project Overview & Objectives
The **Java Banking System** is a robust and scalable command-line application that powerfully demonstrates core object-oriented programming (OOP) principles and advanced Java functionalities. The main objective of this project is to simulate a realistic banking environment with support for complex account administration (Savings, Current, Fixed Deposit), diverse financial transactions (Deposits, Withdrawals, Transfers), dynamic interest computations, and real-time transaction reporting.

## 2. Explanation of How Technical Requirements Were Met
The project fully adheres to the required technical deliverables:
* **Advanced Java Features**: Implements Java 8+ features including the **Streams API** (for filtering/processing transactions and finding accounts), **Lambdas** (for inline functional execution), **Optional** (to avoid `NullPointerException` when fetching accounts), and the **DateTime API** (for immutable transaction timestamps).
* **Design Pattern Usage**: Integrates 5 distinct GOF design patterns: Factory, Builder, Singleton, Strategy, and Observer.
* **Collections Framework**: Employs `ConcurrentHashMap` for synchronized data access and `List` implementations for maintaining transaction histories.
* **Error Handling**: Custom runtime exceptions (`InsufficientFundsException`, `AccountNotFoundException`, `InvalidTransactionException`) encapsulate unique financial logic flows.
* **Data Persistence**: Uses automatic object serialization (`ObjectOutputStream`) to maintain state between running sessions.
* **Performance Considerations**: Evaluates execution times in `Main.java` using `System.nanoTime()` and memory footprint using runtime profiling tools (`Runtime.getRuntime().totalMemory()`). By leveraging `ConcurrentHashMap`, the system optimizes concurrent access during massive simulated data loads. 

## 3. Setup and Installation Instructions

### Prerequisites
* **Java Development Kit (JDK):** Version 8 or higher
* **Build Tool:** Maven 3.1+ 
* **IDE (Recommended):** IntelliJ IDEA or Eclipse

### Step-by-Step Configuration Guide
1. **Clone the repository from GitHub:**
   ```bash
   git clone <your_github_repository_url>
   cd BankingSystem
   ```
2. **Compile the source and run unit tests to guarantee clean build:**
   ```bash
   mvn clean test
   ```
3. **Run the simulation engine:**
   ```bash
   mvn exec:java -Dexec.mainClass="com.bank.Main"
   ```

## 4. Code Structure Explanation
The domain model organizes code hierarchically inside the `src/main/java` root:
```text
com.bank
├── Main.java                        # System orchestrator and performance profiling
├── enums
│   ├── AccountType.java             # Enum constraints (Savings, Current, FD)
│   └── TransactionType.java         # Enum constraints (Deposit, Withdraw, Transfer)
├── exceptions
│   ├── BankingException.java        # Core checked/unchecked exception superclass
│   ├── AccountNotFoundException.java
│   └── InsufficientFundsException.java
├── model
│   ├── Account.java                 # Immutable core fields & transaction lists
│   ├── Customer.java                # Client state records
│   └── Transaction.java             # Transaction ledger entries
├── service
│   ├── AccountService.java          # Operations entry-point map & coordination
│   ├── InterestService.java         # Routes interest calculations to Strategies
│   ├── TransactionService.java      # Manages Observer event triggers 
│   ├── DataStoreService.java        # Singleton for IO file operations
│   └── ReportingService.java        # Aggregates and displays metrics
└── strategy
    ├── InterestStrategy.java        # Algorithm encapsulation abstraction
    ├── CurrentInterestStrategy.java # O(1) specialized implementation
    └── TransactionObserver.java     # Communication pub/sub protocol abstraction
```

## 5. Technical Details (Algorithms, Data Structures, Architecture)
* **Architecture Design**: We maintain a decoupled, service-oriented architecture (SOA lite). Controllers (`Main.java`) talk to Services (`AccountService`), which manage Models (`Account.java`) and delegate to specialized implementations (`InterestStrategy`).
* **Data Structures**: 
    * `ConcurrentHashMap<String, Account>` in the `DataStoreService` singleton ensures thread-safe fetching and saving of active memory accounts, preventing `ConcurrentModificationException` under load.
    * An `ArrayList<Transaction>` is encapsulated in each `Account` model to provide O(1) indexed insertion of transactional history.
* **Algorithms**: 
    * The **Strategy Design Pattern** utilizes polymorphism to resolve complex algorithmic calculations dynamically. Rather than messy `switch-case` statments checking `AccountType`, the `InterestService` maps directly to modular O(1) classes like `FixedDepositInterestStrategy` ensuring Single Responsibility.

## 6. Testing Evidence
The application includes a comprehensive testing strategy driven by JUnit 5 (contained in `src/test/java`). 

**Validation Example (`AccountServiceTest.java`):**
```java
@Test
void testTransfer_Success() {
    // 1. Arrange: Setup account states
    accountService.openAccount(AccountType.SAVINGS, "FROM-ACC", "CUST-7", 2000);
    accountService.openAccount(AccountType.CURRENT, "TO-ACC", "CUST-8", 2000);

    // 2. Act: Execute boundary requirement operation
    accountService.transfer("FROM-ACC", "TO-ACC", 500);

    // 3. Assert: Validate system accuracy post-transaction
    assertEquals(1500.0, accountService.getBalance("FROM-ACC"));
    assertEquals(2500.0, accountService.getBalance("TO-ACC"));
}

@Test
void testWithdraw_InsufficientFunds_ThrowsException() {
    accountService.openAccount(AccountType.SAVINGS, "ACC-TEST6", "CUST-6", 1000);
    assertThrows(InsufficientFundsException.class, () -> accountService.withdraw("ACC-TEST6", 2000));
}
```
*Run `mvn clean test` mapped to output test case validations.* 

## 7. Visual Documentation
*(Replace the placeholder codes below with screenshots of your actual terminal output executing `mvn exec:java -Dexec.mainClass="com.bank.Main"`)*

> **Console Output: Booting System and Generating Data**
> 
> <img src="image-source-link-here.png" alt="Console Log Initialization Output Snippet" width="600"/>

> **Console Output: Final System Report & Performance Metrics Validation**
> 
> <img src="image-source-link-here.png" alt="Performance Metrics Overview Dashboard" width="600"/>

---
*Developed to meet standard specifications of the Java Banking System simulation.*

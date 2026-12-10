# Banking Management System

A console-based **Banking Management System** developed using Core Java. This project simulates basic banking operations such as creating accounts, depositing money, withdrawing money, transferring funds, viewing account details, and checking transaction history.

The project demonstrates practical implementation of Object-Oriented Programming (OOP), Java Collections, File Handling, Exception Handling, and basic banking business logic.

## Features

- Create new bank accounts.
- Support for Savings and Current account types.
- Generate unique account numbers.
- Deposit money into an account.
- Withdraw money from an account.
- Transfer money between two accounts.
- Maintain a minimum balance of ₹1,000 for Savings accounts.
- View all registered bank accounts.
- View individual account transaction statements.
- Record transaction type, amount, and timestamp.
- Validate deposits and withdrawals.
- Prevent transactions when the account balance is insufficient.
- Save account details in a text file.
- Load previously saved accounts when the application starts.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| OOP | Classes, objects, encapsulation, and constructors |
| Collections Framework | `ArrayList` and `List` |
| File Handling | Reading and writing account details |
| Exception Handling | Handling invalid operations |
| Enum | Account types and transaction types |
| Java Time API | Recording transaction timestamps using `LocalDateTime` |

## Project Structure

```text
BANKING-MANAGEMENT-SYSTEM/
│
├── Account.java
├── AccountType.java
├── Bank.java
├── Main.java
├── Transaction.java
├── TransactionType.java
├── FileStorage.java
├── accounts.txt
└── README.md
```

### Class Responsibilities

| Class | Responsibility |
|---|---|
| `Main.java` | Provides the console menu and handles user interaction. |
| `Account.java` | Manages account details, balance, deposits, withdrawals, and transfers. |
| `AccountType.java` | Defines account types: SAVINGS and CURRENT. |
| `Bank.java` | Manages bank accounts and provides account-related operations. |
| `Transaction.java` | Stores transaction type, amount, and timestamp. |
| `TransactionType.java` | Defines transaction types: DEPOSIT and WITHDRAWAL. |
| `FileStorage.java` | Handles saving and loading account information. |

## Banking Operations

The application provides the following menu:

```text
------ BANK MENU ------

1. Open Account
2. Deposit
3. Withdraw
4. List Accounts
5. Statement
6. Transfer Amount
7. Exit
```

### 1. Open Account

Users can create a new bank account by providing their name and selecting an account type.

Supported account types:

- SAVINGS
- CURRENT

### 2. Deposit Money

Users can deposit money into an existing account using its account number.

The system validates the deposit amount before updating the account balance.

### 3. Withdraw Money

Users can withdraw money from an existing account.

The system checks:
- Whether the withdrawal amount is valid.
- Whether sufficient balance is available.
- Whether the minimum balance requirement for Savings accounts is maintained.

### 4. List Accounts

Displays all registered accounts with their account number, holder name, account type, and current balance.

### 5. Transaction Statement

Displays the transaction history of a particular account, including:

- Transaction type
- Transaction amount
- Transaction timestamp

Transactions are displayed from oldest to newest.

### 6. Transfer Money

Allows users to transfer money between two existing bank accounts.

The system validates the sender and receiver accounts and checks whether the sender has sufficient funds before completing the transfer.

A successful transfer updates both account balances and records the corresponding withdrawal and deposit transactions.

## File Storage

The application uses a text file named `accounts.txt` to store account information.

**Example:**

```text
101,Rahul,5000.0,SAVINGS
102,Amit,3000.0,CURRENT
```

### How File Storage Works

1. When the application starts, previously saved account details are loaded from `accounts.txt`.
2. The loaded accounts are used to initialize the Bank object.
3. Users can perform banking operations during application execution.
4. When the user exits, the latest account information is saved back to `accounts.txt`.

**Note:** Currently, account details and balances are persisted using file handling. Transaction history is stored in memory and is not preserved after restarting the application.

## How to Run the Project

### Prerequisites

- JDK 17 or later
- Git
- Any Java-supported IDE (IntelliJ IDEA, Eclipse, or VS Code)

### Step 1: Clone the Repository

```bash
git clone https://github.com/Shovan807/BANKING-APPLICATION-PROJECT.git
```

### Step 2: Navigate to the Project Directory

```bash
cd BANKING-APPLICATION-PROJECT
```

### Step 3: Compile the Java Files

```bash
javac *.java
```

### Step 4: Run the Application

```bash
java Main
```

## Concepts Practiced

This project helped me understand and implement the following Core Java concepts:

- Classes and Objects
- Encapsulation
- Constructors
- Instance and Static Methods
- Method Calling
- Enums
- ArrayList and List
- Enhanced For Loop
- Switch Statements
- Exception Handling
- File Reading and Writing
- Java Time API
- Basic Banking Business Logic

## Future Improvements

The following features can be added to make the project more advanced:

- **Database Integration:** Replace text file storage with MySQL.
- **Transaction Persistence:** Store transaction history permanently.
- **User Authentication:** Add login functionality and secure account access.
- **Spring Boot Integration:** Convert the console application into a REST API.
- **RESTful APIs:** Allow banking operations through HTTP requests.
- **Input Validation:** Improve handling of invalid user inputs.
- **Unit Testing:** Add JUnit tests to verify banking operations.

## Learning Outcome

Through this project, I gained practical experience in applying Core Java and Object-Oriented Programming concepts to build a real-world-inspired application.

I also learned how to organize Java classes, manage multiple objects, implement banking business logic, maintain transaction records, and persist application data using file handling.

---

**Project:** Banking Management System  
**Language:** Java  
**Category:** Core Java | Object-Oriented Programming | Console-Based Application

**GitHub Repository:** https://github.com/Shovan807/BANKING-APPLICATION-PROJECT
# Banking Management System

A simple console-based Banking Management System developed using Core Java. This project allows users to create bank accounts, deposit money, withdraw money, and view account details.

## Features

- Open a new bank account.
- Support two account types: SAVINGS and CURRENT.
- Generate a unique account number for each new account.
- Deposit money into an account.
- Withdraw money from an account.
- Display all bank accounts with their details.
- Validate deposit and withdrawal amounts.
- Maintain a minimum balance of ₹1,000 for SAVINGS accounts.
- CURRENT accounts do not have a minimum balance restriction.
- Prevent withdrawals when the balance is insufficient.

## Technologies Used

- Java
- Java Collections Framework (ArrayList)
- Object-Oriented Programming (OOP)
- Enum
- Scanner for console input

## Project Structure

```text
Banking-Management-System/
│
├── Account.java
├── AccountType.java
├── Bank.java
├── Main.java
└── README.md
```

## Requirements

- Java Development Kit (JDK 17 or later)
- Terminal or command prompt
- Any Java-supported IDE (IntelliJ IDEA, Eclipse, or VS Code)

## How to Compile and Run

### Step 1: Clone the repository

```bash
git clone https://github.com/Shovan807/BANKING-APPLICATION-PROJECT.git
```

### Step 2: Navigate to the project directory

```bash
cd BANKING-APPLICATION-PROJECT
```

### Step 3: Compile the Java files

```bash
javac *.java
```

### Step 4: Run the application

```bash
java Main
```

## Application Menu

```text
------ BANK MENU ------

1. Open account
2. Deposit
3. Withdraw
4. List accounts
5. Exit

Enter your choice:
```

## Sample Session

```text
------ BANK MENU ------

1. Open account
2. Deposit
3. Withdraw
4. List accounts
5. Exit

Enter your choice: 1

Enter the name: Shovan
Enter account type (SAVINGS/CURRENT): SAVINGS

Account created successfully!
Account Number: 1001
Account Type: SAVINGS

Enter your choice: 2

Enter account number: 1001
Enter how much money you want to deposit: 5000

Deposit successful!
Updated Balance: 5000.00

Enter your choice: 3

Enter account number: 1001
Enter how much money you want to withdraw: 4500

Withdrawal rejected!

Savings account must maintain minimum balance of 1000.

Enter your choice: 4

ACCOUNT LIST

Account Number: 1001
Holder Name: Shovan
Account Type: SAVINGS
Balance: 5000.00

Enter your choice: 5

Thank you for using our bank!
```

## Account Withdrawal Rules

| Account Type | Minimum Balance | Withdrawal Rule |
|---|---:|---|
| SAVINGS | ₹1,000 | Balance must remain at least ₹1,000 after withdrawal. |
| CURRENT | No minimum | Withdrawal is allowed as long as sufficient balance is available. |

## Concepts Implemented

- Classes and Objects
- Constructors
- Encapsulation
- Methods
- Java Enum
- ArrayList
- Loops and Switch Statements
- Conditional Statements
- Exception Handling

## Author

**Shovan Paria**

GitHub: https://github.com/Shovan807

## Future Improvements

- Convert the console application into a Spring Boot REST API.
- Integrate a MySQL database.
- Implement user authentication and authorization.
- Add transaction history.

# Banking Management System – Week 1

A console-based Banking Management System developed using Core Java. This project focuses on implementing basic banking operations and understanding Object-Oriented Programming (OOP) concepts through a simple banking application.

The application allows users to create bank accounts, manage account information, and perform basic banking operations.

## Features

- Create new bank accounts.
- Support for Savings and Current account types.
- Store account holder information.
- Deposit money into an account.
- Withdraw money from an account.
- View and manage bank account details.
- Perform basic banking operations through a console-based menu.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core programming language |
| OOP Concepts | Classes, objects, encapsulation, and constructors |
| Enum | Defining account types |
| Collections Framework | Managing account objects |
| Scanner | Reading user input |
| Switch Statement | Handling menu-driven operations |

## Project Structure

```text
Week-1/
│
├── src/
│   ├── Account.java
│   ├── AccountType.java
│   ├── Bank.java
│   └── Main.java
│
└── README.md
```

## Class Responsibilities

| Class | Responsibility |
|---|---|
| `Account.java` | Stores account information and handles basic account operations. |
| `AccountType.java` | Defines the supported account types: SAVINGS and CURRENT. |
| `Bank.java` | Manages bank accounts and banking-related operations. |
| `Main.java` | Provides the console menu and handles user interaction. |

## How to Run the Project

### Prerequisites

- Java Development Kit (JDK)
- VS Code, IntelliJ IDEA, Eclipse, or any Java-supported IDE.

### Step 1: Navigate to the Project Directory

```bash
cd Week-1
```

### Step 2: Compile the Java Files

```bash
javac -d out src/*.java
```

### Step 3: Run the Application

```bash
java -cp out Main
```

## Concepts Practiced

Through this project, I practised the following Core Java concepts:

- Classes and Objects
- Object-Oriented Programming
- Encapsulation
- Constructors
- Instance Methods
- Enums
- Collections Framework
- User Input using Scanner
- Switch Statements
- Basic Banking Business Logic

## Learning Outcome

This project helped me understand how to structure a Java application using multiple classes and objects.

I gained practical experience in implementing basic banking operations, managing account information, and applying fundamental Object-Oriented Programming concepts.

It also provided the foundation for extending the application with more advanced features in Week 2.

---

**Project:** Banking Management System  
**Week:** 1  
**Language:** Java  
**Category:** Core Java | Object-Oriented Programming | Console-Based Application
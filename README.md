# 🏦 Banking Management System

A console-based **Banking Management System** built with **Java, MySQL, and JDBC**. The application provides basic banking operations such as user registration, login, account creation, deposits, withdrawals, money transfers, and balance checking.

## 📌 Project Overview

The Banking Management System is a Java-based application that connects to a MySQL database using **JDBC (Java Database Connectivity)**.

The project demonstrates how Java can be used to build a database-driven application with user authentication, account management, and financial transaction operations.

## ✨ Features

* 👤 User registration
* 🔐 User login and authentication
* 🏦 Bank account creation
* 💰 Debit/withdraw money
* 💵 Credit/deposit money
* 🔄 Transfer money between accounts
* 💳 Check account balance
* 🚪 User logout
* 🗄️ MySQL database integration
* 🔌 JDBC-based database connectivity
* 🖥️ Console-based user interface

## 🛠️ Technologies Used

| Technology        | Purpose                                 |
| ----------------- | --------------------------------------- |
| **Java**          | Application development                 |
| **MySQL**         | Database management                     |
| **JDBC**          | Java–MySQL connectivity                 |
| **IntelliJ IDEA** | Development environment                 |

## 📂 Project Structure

```text
Banking-Management-System/
│
├── AccountManager.java
├── Accounts.java
├── BankingApp.java
├── User.java
├── .gitignore
└── README.md
```

### Main Classes

**`BankingApp.java`**

* Entry point of the application
* Establishes the MySQL database connection
* Provides the main banking menu
* Handles user registration, login, and banking operations

**`User.java`**

* Handles user registration
* Handles user login and authentication

**`Accounts.java`**

* Handles bank account creation
* Retrieves account information
* Checks whether an account exists
* Manages account-related operations

**`AccountManager.java`**

* Handles debit transactions
* Handles credit transactions
* Handles money transfers
* Checks account balance

## 🗄️ Database

This project uses **MySQL** as its database.

The application connects to a local MySQL database using JDBC.

The current database configuration uses:

```text
Database: banking_system
Host: localhost
Port: 3306
```

### Database Setup

1. Install **MySQL Server**.
2. Start the MySQL server.
3. Create the database:

```sql
CREATE DATABASE banking_system;
```

4. Create the required tables according to the SQL queries used in the Java classes.
5. Configure your local database credentials.

## 🔐 Database Configuration

For local development, configure your credentials using environment variables or another local configuration method that is excluded from Git.

Then configure the environment variables on your own computer.

## 🚀 How to Run

### 1. Clone the repository

```bash
git clone https://github.com/kartiktyagi28/Banking-Management-System.git
```

### 2. Open the project

Open the project in **IntelliJ IDEA** or another Java IDE.

### 3. Configure MySQL

Make sure:

* MySQL Server is running
* The `banking_system` database exists
* Required tables are created
* Your local database credentials are configured

### 4. Configure JDBC

Make sure the **MySQL Connector/J** JDBC driver is available in your project.

### 5. Run the application

Run:

```text
BankingApp.java
```

The application will start in the console.

## 💻 Application Flow

```text
Start Application
       │
       ▼
   Main Menu
   ┌───────────────┐
   │ 1. Register   │
   │ 2. Login      │
   │ 3. Exit       │
   └───────────────┘
       │
       ▼
     Login
       │
       ▼
 Account Management
   ┌─────────────────────┐
   │ 1. Debit Money      │
   │ 2. Credit Money     │
   │ 3. Transfer Money   │
   │ 4. Check Balance    │
   │ 5. Log out          │
   └─────────────────────┘
```

## 🎯 Learning Objectives

This project was developed to practice:

* Core Java programming
* Object-oriented programming
* JDBC database connectivity
* MySQL database operations
* SQL queries
* Exception handling
* User authentication
* CRUD-style database operations
* Git and GitHub version control

## 🔮 Future Improvements

Possible improvements for future versions include:

* Add a graphical user interface using JavaFX or Swing
* Improve password security using password hashing
* Add transaction history
* Add account deletion and update functionality
* Add stronger input validation
* Improve exception handling and error messages
* Use a dedicated database configuration file
* Introduce a layered architecture such as DAO/Service
* Add unit and integration testing
* Add Maven or Gradle for dependency management
* Add proper logging
* Improve database transaction handling

## ⚠️ Disclaimer

This project is created for **educational and demonstration purposes**. It is not intended for use as a production banking application.

## 👨‍💻 Author

**Kartik Tyagi**

GitHub: [@kartiktyagi28](https://github.com/kartiktyagi28)

## ⭐ Support

If you find this project useful for learning Java, JDBC, or MySQL, consider giving the repository a ⭐ on GitHub.

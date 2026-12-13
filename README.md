# PennyWise – Personal Finance and Expense Management System

## Project Description

PennyWise is a Java-based Personal Finance and Expense Management System designed to help users manage and monitor their personal finances.

The system allows users to record income and expenses, organize transactions by category, set monthly budgets, and generate financial reports.

## Technologies Used

- Java
- Java Swing (Graphical User Interface)
- MySQL
- JDBC
- BlueJ IDE

## Main Features

1. **Dashboard** – Displays total income, expenses, current balance, and recent transactions.
2. **Transaction Management** – Allows users to add, view, edit, and delete transactions.
3. **Category Management** – Organizes transactions into income and expense categories.
4. **Budget Management** – Allows users to create, update, view, and delete monthly budgets.
5. **Reports** – Generates financial summaries based on the selected month and year.

## Database Setup

1. Install MySQL Community Server and MySQL Workbench.
2. Open MySQL Workbench and connect to your MySQL server.
3. Open the `Pennywise.sql` file.
4. Execute the SQL script to create the PennyWise database and its tables.
5. Open `DatabaseConnection.java` in the project.
6. Configure your own MySQL username and password.

## How to Run

1. Install Java and BlueJ.
2. Download or clone this repository.
3. Open the `PennyWise-GitHub` project folder in BlueJ.
4. Make sure MySQL is running and the database is configured.
5. Compile the Java classes.
6. Run the `Main` class.

## Project Structure

- `Main.java` – Starts the application.
- `DatabaseConnection.java` – Connects Java to MySQL.
- `Transaction.java` – Represents transaction records.
- `Category.java` – Represents transaction categories.
- `Budget.java` – Represents monthly budgets.
- DAO classes – Handle database operations.
- Frame classes – Display the application's graphical interface.

## Academic Project

Developed as a course project for Object-Oriented Programming.

**Project Name:** PennyWise

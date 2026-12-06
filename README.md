# Expense Manager

A desktop-based personal finance management application developed using Java Swing. It helps users track their income and expenses, organize transactions by category, and understand their spending patterns.

## Features

- **Income Management:** Record income transactions.
- **Expense Tracking:** Add and categorize daily expenses.
- **Transaction Management:** View and delete transactions.
- **Monthly View:** View transactions for a selected month.
- **Insights Dashboard:** View useful financial summaries and spending insights.
- **Local Data Storage:** Store transaction data locally using text files.
- **Standalone Application:** Available as a Windows installer with a bundled Java runtime.

## Technologies Used

- Java 26
- Java Swing (GUI)
- Maven (Build Management)
- Java Collections Framework
- File Handling
- JCalendar (Date Selection)
- Maven Shade Plugin
- jpackage (Application Packaging)

## Project Structure

- `ExpenceMain.java` – Main application and GUI
- `Transaction.java` – Transaction data model
- `Storage.java` – Transaction data management
- `FileHandler.java` – File reading and writing

## Data Storage

Transaction data is stored locally in:

`%APPDATA%\ExpenseManager\Expense.txt`

Each Windows user maintains their own local transaction data.

## Installation

Download and run the Windows installer to install Expense Manager.

The installer bundles the Java runtime, so a separate Java installation is not required.

## Future Improvements

- Advanced financial reports
- Graphical spending analysis
- Export transactions to CSV or PDF
- Improved transaction filtering

## Author

Developed as a personal Java desktop application project.
This project was developed to practise Java desktop application development and version control using Git.
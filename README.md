# Smart Expense Tracker & Budget Analyzer

A console-based expense tracking application developed using Core Java.

## Features
- Add income and expense transactions
- View all transactions
- Calculate total income, expenses, and balance
- Search transactions by category
- Sort transactions by amount
- Generate category-wise expense reports
- Set a budget and receive 80% / exceeded-budget alerts
- Validate invalid numeric input

## Technologies and concepts
- Java
- Classes and objects
- Encapsulation
- Enum
- ArrayList and HashMap
- Methods, loops, and switch statements
- Exception handling
- Comparator and Collections

## Requirements
- Java JDK 8 or later

## How to run

Open a terminal in the folder containing `Main.java` and run:

```bash
javac Main.java
java Main
```

## Note
This is a learning project. Transactions are stored in memory using an ArrayList,
so records are cleared when the application closes. The budget is a simple
application-level budget and does not yet maintain calendar-month dates or
persistent storage.

# 💰 Expense Tracker 

## 📌 Description

This project is a **Java-based Expense Tracker** developed using **Object-Oriented Programming (OOP) principles**.
It helps users record and manage their daily expenses efficiently.

---

##  Features

* Add and manage expenses
* View all expenses
* Calculate total expenses
* Categorize expenses (Food, Travel, etc.)
* Track payment methods (Cash, Card)
* Date tracking for each expense
* Exception handling for invalid inputs

---

##  OOP Concepts Used

* **Encapsulation** → Private variables with getters
* **Inheritance** → FoodExpense and TravelExpense extend Expense
* **Polymorphism** → displayDetails() method overridden
* **Abstraction** → Abstract class Expense

---

##  Project Structure

```
OOPSTASK/
 └── ExpenseTracker/
      ├── src/
      │    ├── model/        (package model)
      │    │     ├── Expense.java
      │    │     ├── FoodExpense.java
      │    │     └── TravelExpense.java
      │    │
      │    ├── manager/      (package manager)
      │    │     └── ExpenseManager.java
      │    │
      │    ├── user/         (package user)
      │    │     └── User.java
      │    │
      │    ├── category/     (package category)
      │    │     └── Category.java
      │    │
      │    ├── payment/      (package payment)
      │    │     └── PaymentMethod.java
      │    │
      │    └── main/         (package main)
      │          └── ExpenseTrackerTest.java
      │
      └── README.md
```

---

## How to Run

1. Open project in VS Code
2. Compile all files
3. Run the main class:

```
java main.Main
```

---

## 📊 Sample Output

```
All Expenses:
Food: Lunch - 200.0 at Hotel | Date: ... | Payment: Cash
Travel: Bus - 100.0 to College | Date: ... | Payment: Card

Total: 300.0
```

---

## ⚠️ Validation & Error Handling

* Ensures amount is greater than zero
* Uses try-catch to handle invalid inputs

---

## ✨ Extra Features

* Category class for grouping expenses
* PaymentMethod class for tracking payments
* Date handling for real-world usage

---



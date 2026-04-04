package ExpenseTracker.src.model;

import java.util.Date;

import ExpenseTracker.src.category.Category;
import ExpenseTracker.src.payment.PaymentMethod;

public abstract class Expense {
    private String title;
    private double amount;
    private Date date;
    private Category category;
    private PaymentMethod paymentMethod;

    public Expense(String title, double amount, Date date, Category category, PaymentMethod paymentMethod) {
        if (amount <= 0) {
    throw new IllegalArgumentException("Amount must be greater than zero!");
}
        this.title = title;
        this.amount = amount;
        this.date = date;
        this.category = category;
        this.paymentMethod = paymentMethod;
    }

    public double getAmount() { return amount; }
    public String getTitle() { return title; }
    public Category getCategory() { return category; }
    public Date getDate() {
    return date;
}

public PaymentMethod getPaymentMethod() {
    return paymentMethod;
}

    public abstract void displayDetails();
}
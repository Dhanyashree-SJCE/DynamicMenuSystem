package ExpenseTracker.src.model;
import java.util.Date;

import ExpenseTracker.src.category.Category;
import ExpenseTracker.src.payment.PaymentMethod;

public class TravelExpense extends Expense {
    private String destination;

    public TravelExpense(String title, double amount, Date date, Category category, PaymentMethod paymentMethod, String destination) {
        super(title, amount, date, category, paymentMethod);
        this.destination = destination;
    }
    @Override
    public void displayDetails() {
    System.out.println(
        "Travel: " + getTitle() +
        " - " + getAmount() +
        " to " + destination +
        " | Date: " + getDate() +
        " | Payment: " + getPaymentMethod().getType()
    );
}
}
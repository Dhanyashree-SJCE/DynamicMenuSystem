package ExpenseTracker.src.model;

import java.util.Date;

import ExpenseTracker.src.category.Category;
import ExpenseTracker.src.payment.PaymentMethod;

public class FoodExpense extends Expense {
    private String restaurantName;

    public FoodExpense(String title, double amount, Date date, Category category, PaymentMethod paymentMethod, String restaurantName) {
        super(title, amount, date, category, paymentMethod);
        this.restaurantName = restaurantName;
    }
    @Override
   public void displayDetails() {
    System.out.println(
        "Food: " + getTitle() +
        " - " + getAmount() +
        " at " + restaurantName +
        " | Date: " + getDate() +
        " | Payment: " + getPaymentMethod().getType()
    );
}
}